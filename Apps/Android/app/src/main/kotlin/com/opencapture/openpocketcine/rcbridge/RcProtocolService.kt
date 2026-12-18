package com.opencapture.openpocketcine.rcbridge

import android.app.Application
import android.app.Service
import android.content.Intent
import android.os.Binder
import android.os.Bundle
import android.os.IBinder
import android.os.Message
import android.os.Messenger
import android.os.Parcel
import android.os.Parcelable
import android.util.Log
import dalvik.system.DexClassLoader
import java.io.File
import java.io.FileOutputStream
import java.io.RandomAccessFile
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.lang.reflect.Modifier
import java.lang.reflect.Proxy
import java.util.zip.ZipEntry
import java.util.zip.ZipFile

/**
 * DJI 私有协议流（`com.dji.protocol`，`/system/framework/protocol.jar`）按键通道读取 Service。
 *
 * 移植自 edgetx_apk `RcProtocolService`，与已验收的 HID 一路互补：HID 报告里没有的 C1–C3、
 * ARM、三段开关、返航、暂停都在这条 17 字节固件控制包里。本轮**只取按键位域**（C2 = bit19），
 * 摇杆/波轮仍由 HID 读取，协议轴作为后续兜底。
 *
 * ## 为什么要跑在 DJI 命名进程
 * 协议库只把 `cmd(6,174)` 的包发给以 DJI 自家 App 命名的进程；哪个进程应答无文档说明，因此
 * 四个进程名各声明一个 Service（见 Manifest 与 [PROCESSES]），主进程侧绑定时先按预装
 * 情况选首选，6 秒无包再绑其余。
 *
 * ## 订阅（全部反射，编译期不依赖 DJI 类）
 * ```
 * ProtocolManager.<getDefault|getInstance|instance|create|getManager|静态字段>
 * PackFilter.obtain().addRule(new PackRule.Builder().cmd(6,174).build())
 * manager.addPackListener(filter, IPackListener 动态代理)
 * ```
 * 代理拦截 `onSuccess(Pack)` 直调（同进程）；`asBinder()` 回传 [listenerBinder]。Service 跑在
 * 独立 DJI 命名进程、与主进程跨进程，协议 manager 把该 binder 包成 AIDL 代理并在上面 transact，
 * 包以 parceled `Pack` 到达 [ProtocolBinder.onTransact]——事务 1 = onSuccess(Pack)，2 = onFailure。
 *
 * ## 隐藏 API
 * 这些类不是公开 API，App 侧反射默认被过滤。先反射豁免 `Lcom/dji/protocol/`，不行再放宽 `L`。
 * 豁免要走"反射的二次反射"：先在公开的 [Class] 上取到 `forName`/`getDeclaredMethod` 句柄，
 * 再用句柄 invoke 隐藏类，避免直接在隐藏类上 `getDeclaredMethod` 被拦。豁免后若成员仍不可见，
 * 第二路由把固件 dex 拷到本进程 cache，用隔离父加载器的 [DexClassLoader] 从应用域加载（应用域不过滤）。
 */
abstract class RcProtocolService : Service() {

    private var sink: Messenger? = null
    private var packClass: Class<*>? = null
    private var dataField: Field? = null
    private var dataGetter: Method? = null
    private var creator: Parcelable.Creator<*>? = null
    private var payloadLooked = false

    /** 持有协议对象，避免 manager 注册的 listener 被回收。 */
    private var keep: Any? = null

    /** 协议类的应用域加载器：第二路由（dex 拷贝）生效后非空，所有 dji 类都从它取。 */
    private var loader: ClassLoader? = null

    /** 拷贝 dex 来自哪个固件 jar/vdex，只用于日志。 */
    private var sourceFrom: String? = null

    private var lastBits = 0
    private var bitsKnown = false
    private var lastHex = ""

    /** 本进程名，随每条消息回传，便于主进程侧识别是哪个 DJI 进程在应答。 */
    private val processName: String
        get() {
            return try {
                Application.getProcessName() ?: packageName
            } catch (t: Throwable) {
                packageName
            }
        }

    /**
     * 代理 asBinder 回传的 binder（Java 子类 [ProtocolBinder] 承载 onTransact）。协议 manager
     * 跨进程在它上面 transact，包在 [ProtocolBinder.onTransact] 解 parcel 后回调到这里；
     * 同进程直调 `onSuccess` 由代理覆盖。
     */
    private val listenerBinder: Binder = ProtocolBinder(object : ProtocolBinder.OnTransact {
        override fun onSuccess(data: Parcel, present: Boolean) {
            Log.i(TAG, "rc protocol: onSuccess transact, pack present=$present")
            if (present) readPack(data)
        }
        override fun onFailure() {
            Log.w(TAG, "rc protocol: the manager reported a failure")
        }
    })

    override fun onCreate() {
        super.onCreate()
        subscribe()
    }

    override fun onBind(intent: Intent?): IBinder? {
        intent?.getParcelableExtra<Parcelable>(EXTRA_SINK)?.let { extra ->
            if (extra is Messenger) sink = extra
        }
        return Binder()
    }

    override fun onDestroy() {
        sink = null
        Log.i(TAG, "rc protocol: listener in $processName is gone")
        super.onDestroy()
    }

    // ------------------------------------------------------------ 订阅反射 --

    private fun subscribe() {
        try {
            exemptHiddenApis()
            // 豁免后成员仍被清空（hidden API 拦截）时，走 dex 拷贝第二路由。
            if (!membersVisible(CLASS_MANAGER)) openDjiClasses()

            val managerClass = djiClass(CLASS_MANAGER)
            Log.i(TAG, "rc protocol: ${managerClass.simpleName} exposes " +
                "${managerClass.declaredMethods.size} methods / " +
                "${managerClass.declaredFields.size} fields in $processName")

            val filterClass = djiClass(CLASS_FILTER)
            val ruleClass = djiClass(CLASS_RULE)
            val builderClass = djiClass(CLASS_RULE_BUILDER)
            val listenerClass = djiClass(CLASS_LISTENER)
            packClass = djiClass(CLASS_PACK)

            packClass?.let { pc ->
                try {
                    val creatorField = pc.getDeclaredField("CREATOR")
                    creatorField.isAccessible = true
                    creator = creatorField.get(null) as? Parcelable.Creator<*>
                } catch (t: Throwable) {
                    Log.w(TAG, "rc protocol: Pack.CREATOR not usable - ${describe(t)}")
                }
            }

            val manager = managerInstance(managerClass)
            val filter = call(filterClass, null, "obtain")

            val constructor = builderClass.getDeclaredConstructor()
            constructor.isAccessible = true
            val builder = constructor.newInstance()
            val prepared = call(builderClass, builder, "cmd",
                arrayOf<Class<*>>(Int::class.java, Int::class.java),
                arrayOf(CMD_SET, CMD_ID))
            val rule = call(builderClass, prepared, "build")
            call(filterClass, filter, "addRule", arrayOf(ruleClass), arrayOf(rule))

            val proxyLoader = listenerClass.classLoader ?: javaClass.classLoader!!
            val listener = Proxy.newProxyInstance(proxyLoader, arrayOf(listenerClass)) { _, method, args ->
                if (method.name == "onSuccess" && args != null && args.size == 1) {
                    onPackObject(args[0])
                    return@newProxyInstance null
                }
                if (method.name == "asBinder") listenerBinder else null
            }

            call(managerClass, manager, "addPackListener",
                arrayOf(filterClass, listenerClass), arrayOf(filter, listener))
            keep = arrayOf(manager, filter, listener, creator)
            Log.i(TAG, "rc protocol: listening in $processName (cmd $CMD_SET/$CMD_ID)")
        } catch (t: Throwable) {
            Log.w(TAG, "rc protocol: protocol library not usable in $processName - ${describe(t)}")
        }
    }

    /** 豁免 DJI 包的隐藏 API；先窄包，再放宽到整个运行时。返回是否任一豁免成功。 */
    private fun exemptHiddenApis(): Boolean {
        if (tryExempt(PROTOCOL_PACKAGE)) return true
        if (tryExempt("L")) {
            Log.i(TAG, "rc protocol: narrow exemption refused, whole-runtime worked")
            return true
        }
        Log.w(TAG, "rc protocol: hidden-API exemption refused; falling back to copied dex")
        return false
    }

    /**
     * 一次豁免尝试。关键是"二次反射"：`Class.forName`/`Class.getDeclaredMethod` 本身是公开 API，
     * 先在 [Class] 上把这两个方法句柄取出来，再用句柄去 invoke 隐藏类 `VMRuntime`；直接在隐藏类上
     * `.getDeclaredMethod(...)` 正是被过滤的 lookup，会被拦成 NoSuchMethodException。
     */
    private fun tryExempt(prefix: String): Boolean {
        return try {
            val classArrayType = arrayOf<Class<*>>().javaClass
            val stringArrayType = arrayOf<String>().javaClass
            val forName = Class::class.java.getDeclaredMethod("forName", String::class.java)
            val getDeclaredMethod = Class::class.java.getDeclaredMethod(
                "getDeclaredMethod", String::class.java, classArrayType)

            val runtime = forName.invoke(null, "dalvik.system.VMRuntime") as Class<*>
                ?: return false
            val getRuntime = getDeclaredMethod.invoke(runtime, "getRuntime", arrayOf<Class<*>>()) as Method
            val instance = getRuntime.invoke(null)
            val exempt = getDeclaredMethod.invoke(runtime,
                "setHiddenApiExemptions", arrayOf<Class<*>>(stringArrayType)) as Method
            exempt.isAccessible = true
            exempt.invoke(instance, arrayOf(prefix))
            Log.i(TAG, "rc protocol: hidden API exempted ($prefix)")
            true
        } catch (t: Throwable) {
            Log.w(TAG, "rc protocol: exempt '$prefix' failed - ${describe(t)}")
            false
        }
    }

    /** 类是否还能反射出任意成员——豁免真的放开了，还是成员仍被清空。 */
    private fun membersVisible(name: String): Boolean = try {
        val type = Class.forName(name)
        type.declaredMethods.isNotEmpty() || type.declaredFields.isNotEmpty()
    } catch (_: Throwable) {
        false
    }

    /** ProtocolManager 实例：兼容该库在不同固件上的多种获取方式。 */
    private fun managerInstance(managerClass: Class<*>): Any {
        for (name in arrayOf("getDefault", "getInstance", "instance", "create", "getManager")) {
            try {
                val accessor = method(managerClass, name)
                accessor.invoke(null)?.let { return it }
            } catch (_: NoSuchMethodException) {
                // 下一个名字
            }
        }
        // 任意返回 manager 类型的静态无参方法。
        for (accessor in managerClass.declaredMethods) {
            if (!Modifier.isStatic(accessor.modifiers) || accessor.parameterCount != 0 ||
                !managerClass.isAssignableFrom(accessor.returnType)) continue
            try {
                accessor.isAccessible = true
                accessor.invoke(null)?.let { return it }
            } catch (_: Throwable) {
                // 下一个
            }
        }
        // 任意类型为 manager 的静态字段。
        for (field in managerClass.declaredFields) {
            if (field.type == managerClass && Modifier.isStatic(field.modifiers)) {
                field.isAccessible = true
                field.get(null)?.let { return it }
            }
        }
        throw NoSuchMethodException("${managerClass.name} has no instance accessor")
    }

    private fun method(owner: Class<*>, name: String, vararg types: Class<*>): Method {
        val m = try { owner.getMethod(name, *types) }
            catch (_: NoSuchMethodException) { owner.getDeclaredMethod(name, *types) }
        m.isAccessible = true
        return m
    }

    private fun call(owner: Class<*>, target: Any?, name: String,
                     types: Array<Class<*>> = emptyArray(), args: Array<Any?> = emptyArray()): Any? {
        return method(owner, name, *types).invoke(target, *args)
    }

    private fun djiClass(name: String): Class<*> {
        val cl = loader ?: return Class.forName(name)
        return try {
            Class.forName(name, false, cl)
        } catch (e: ClassNotFoundException) {
            throw ClassNotFoundException("$name is missing from the copy")
        }
    }

    // ------------------------------------------------- 第二路由：固件 dex 拷贝 --

    /** 从 framework jar / vdex 取出协议类 dex，拷到 cache 并用应用域加载器加载。 */
    private fun openDjiClasses() {
        val dexes = mutableListOf<File>()
        var from: String? = null
        for (jar in protocolJars()) {
            val found = mutableListOf<File>()
            var zip: ZipFile? = null
            try {
                zip = ZipFile(jar)
                val entries = zip.entries()
                while (entries.hasMoreElements()) {
                    val entry = entries.nextElement() as ZipEntry
                    if (!entry.name.startsWith("classes") || !entry.name.endsWith(".dex")) continue
                    if (!holdsZip(zip, entry, PROTOCOL_CLASS)) continue
                    val dex = copyDex(zip, entry, jar.name + "." + entry.name)
                    if (dex != null) found.add(dex)
                }
            } catch (t: Throwable) {
                Log.w(TAG, "rc protocol: cannot open ${jar.name} - ${describe(t)}")
            } finally {
                zip?.close()
            }
            if (found.isNotEmpty()) {
                dexes.addAll(found)
                from = jar.toString()
                break
            }
        }
        if (dexes.isEmpty()) {
            dexes.addAll(dexesFromVdexs())
            from = sourceFrom
        }
        if (dexes.isEmpty()) {
            Log.w(TAG, "rc protocol: no dex copy available; using framework classes")
            return
        }
        Log.i(TAG, "rc protocol: protocol dex comes from $from")

        val path = dexes.joinToString(File.pathSeparator) { it.absolutePath }
        try {
            val cl = copied(path)
            Class.forName(CLASS_MANAGER, false, cl)
            loader = cl
            Log.i(TAG, "rc protocol: DJI's classes come from $path")
        } catch (t: Throwable) {
            Log.w(TAG, "rc protocol: the copy would not load - ${describe(t)}")
        }
    }

    /** 可能含协议库的 boot jar：framework.jar 优先，dji/protocol 命名 jar 次之，其余兜底。 */
    private fun protocolJars(): List<File> {
        val named = mutableListOf<File>()
        for (dir in FRAMEWORK_DIRS) {
            val listed = File(dir).listFiles() ?: continue
            for (file in listed) {
                if (!file.isFile) continue
                val n = file.name.lowercase()
                if (n.endsWith(".jar") && (n.contains("dji") || n.contains("protocol")) && !named.contains(file)) {
                    named.add(file)
                }
            }
        }
        val jars = mutableListOf(File("/system/framework/framework.jar"))
        jars.addAll(named)
        for (dir in FRAMEWORK_DIRS) {
            val listed = File(dir).listFiles() ?: continue
            for (file in listed) {
                if (file.isFile && file.name.lowercase().endsWith(".jar") && !jars.contains(file)) {
                    jars.add(file)
                }
            }
        }
        return jars
    }

    /** jar 内某个 dex 条目是否含指定类型描述符（流式，64KB 缓冲，跨块保留尾字节）。 */
    private fun holdsZip(zip: ZipFile, entry: ZipEntry, text: String): Boolean {
        val needle = text.toByteArray(Charsets.US_ASCII)
        val buffer = ByteArray(64 * 1024)
        var input: java.io.InputStream? = null
        return try {
            input = zip.getInputStream(entry)
            var filled = 0
            while (true) {
                val read = input.read(buffer, filled, buffer.size - filled)
                if (read <= 0) break
                filled += read
                if (filled < needle.size) continue
                var at = 0
                while (at <= filled - needle.size) {
                    var j = 0
                    while (j < needle.size && buffer[at + j] == needle[j]) j++
                    if (j == needle.size) return true
                    at++
                }
                System.arraycopy(buffer, filled - needle.size + 1, buffer, 0, needle.size - 1)
                filled = needle.size - 1
            }
            false
        } catch (t: Throwable) {
            Log.w(TAG, "rc protocol: cannot search ${entry.name} - ${describe(t)}")
            false
        } finally {
            input?.close()
        }
    }

    /** 把 jar 内 dex 拷到 cache；先写 .part 再 rename，设只读（可写目录加载新版本会被拒）。 */
    private fun copyDex(zip: ZipFile, entry: ZipEntry, name: String): File? {
        val target = File(cacheDir, name)
        return try {
            if (target.isFile && target.length() == entry.size) return target
            val partial = File(cacheDir, "$name.${android.os.Process.myPid()}.part")
            val input = zip.getInputStream(entry)
            val out = FileOutputStream(partial)
            try {
                val buffer = ByteArray(64 * 1024)
                while (true) {
                    val read = input.read(buffer)
                    if (read <= 0) break
                    out.write(buffer, 0, read)
                }
            } finally {
                out.close()
                input.close()
            }
            if (!partial.renameTo(target)) {
                if (target.isFile && target.length() == entry.size) {
                    partial.delete()
                    target.setReadOnly()
                    return target
                }
                partial.setReadOnly()
                return partial
            }
            target.setReadOnly()
            target
        } catch (t: Throwable) {
            Log.w(TAG, "rc protocol: cannot copy ${entry.name} - ${describe(t)}")
            null
        }
    }

    /** boot jar 的 dex 可能不在 jar 内而在 oat 旁的 vdex；遍历各架构 vdex 切片。 */
    private fun dexesFromVdexs(): List<File> {
        val dexes = mutableListOf<File>()
        for (dir in FRAMEWORK_DIRS) {
            for (abi in arrayOf("arm64", "arm")) {
                val listed = File("$dir/oat/$abi").listFiles() ?: continue
                for (file in listed) {
                    if (!file.isFile || !file.name.lowercase().endsWith(".vdex")) continue
                    val dex = dexFromVdex(file)
                    if (dex != null) {
                        dexes.add(dex)
                        sourceFrom = file.toString()
                    }
                    if (dexes.isNotEmpty()) return dexes
                }
            }
        }
        return dexes
    }

    /** 从单个 vdex 头后的 dex 段里切出含协议类的 dex。 */
    private fun dexFromVdex(vdex: File): File? {
        var input: RandomAccessFile? = null
        return try {
            input = RandomAccessFile(vdex, "r")
            val header = ByteArray(VDEX_HEADER_SIZE)
            input.readFully(header)
            if (header[0] != 'v'.code.toByte() || header[1] != 'd'.code.toByte() ||
                header[2] != 'e'.code.toByte() || header[3] != 'x'.code.toByte()) return null
            val dexCount = le32(header, 12)
            val dexSize = le32(header, 16)
            if (dexCount <= 0 || dexSize <= 0 || dexSize > 512 * 1024 * 1024) return null
            input.seek(VDEX_HEADER_SIZE.toLong())
            val section = ByteArray(dexSize)
            input.readFully(section)
            var at = 0
            while (at + 36 <= section.size) {
                if (section[at] != 'd'.code.toByte() || section[at + 1] != 'e'.code.toByte() ||
                    section[at + 2] != 'x'.code.toByte()) break
                val length = le32(section, at + 32)
                if (length <= 0 || at + length > section.size) break
                if (holdsBytes(section, at, length, PROTOCOL_CLASS)) {
                    return writeDex(section, at, length, vdex.name)
                }
                at += length
            }
            null
        } catch (t: Throwable) {
            Log.w(TAG, "rc protocol: cannot read ${vdex.name} - ${describe(t)}")
            null
        } finally {
            input?.close()
        }
    }

    /** 一段 vdex 内 dex 切片写入 cache。 */
    private fun writeDex(section: ByteArray, at: Int, length: Int, name: String): File? {
        var out: FileOutputStream? = null
        return try {
            val dex = File(cacheDir, "$name.$at.dex")
            if (dex.isFile && dex.length() == length.toLong()) return dex
            out = FileOutputStream(dex)
            out.write(section, at, length)
            out.close()
            out = null
            dex.setReadOnly()
            Log.i(TAG, "rc protocol: took a dex out of $name ($length bytes)")
            dex
        } catch (t: Throwable) {
            Log.w(TAG, "rc protocol: cannot write dex from $name - ${describe(t)}")
            null
        } finally {
            out?.close()
        }
    }

    /** 字节区间是否含指定类型描述符（dex 字符串为 ASCII）。 */
    private fun holdsBytes(data: ByteArray, from: Int, length: Int, text: String): Boolean {
        val needle = text.toByteArray(Charsets.US_ASCII)
        val last = from + length - needle.size
        var i = from
        while (i <= last) {
            var j = 0
            while (j < needle.size && data[i + j] == needle[j]) j++
            if (j == needle.size) return true
            i++
        }
        return false
    }

    private fun le32(data: ByteArray, at: Int): Int =
        (data[at].toInt() and 0xFF) or ((data[at + 1].toInt() and 0xFF) shl 8) or
            ((data[at + 2].toInt() and 0xFF) shl 16) or ((data[at + 3].toInt() and 0xFF) shl 24)

    /**
     * 加载拷贝 dex 的加载器。父加载器先拒绝 `com.dji.protocol.`，否则父（boot classpath）会
     * 先返回被过滤的那份；其余类仍走框架。
     */
    private fun copied(path: String): ClassLoader {
        val boot = ClassLoader.getSystemClassLoader().parent
        val refused = object : ClassLoader(boot) {
            override fun loadClass(name: String, resolve: Boolean): Class<*> {
                if (name.startsWith("com.dji.protocol.")) {
                    throw ClassNotFoundException(name)
                }
                return super.loadClass(name, resolve)
            }
        }
        return DexClassLoader(path, cacheDir.absolutePath, null, refused)
    }

    // ----------------------------------------------------------------- 报文 --

    /** 跨进程事务里解 parcel 出 Pack，再交给 [onPackObject]。 */
    private fun readPack(data: Parcel) {
        try {
            onPackObject(creator?.createFromParcel(data))
        } catch (t: Throwable) {
            Log.w(TAG, "rc protocol: could not read a packet - ${describe(t)}")
        }
    }

    private fun onPackObject(pack: Any?) {
        try {
            if (!payloadLooked && pack != null) {
                payloadLooked = true
                findPayloadAccessor(pack.javaClass)
            }
            val bytes = when {
                dataField != null -> dataField!!.get(pack) as? ByteArray
                dataGetter != null -> dataGetter!!.invoke(pack) as? ByteArray
                else -> null
            }
            onPacket(bytes)
        } catch (t: Throwable) {
            Log.w(TAG, "rc protocol: could not read a packet - ${describe(t)}")
        }
    }

    /** 找 Pack 上的载荷字节：先按已知字段名，再任意 byte[] 字段，最后返回 byte[] 的无参 getter。 */
    private fun findPayloadAccessor(type: Class<*>) {
        for (name in arrayOf("data", "mData", "payload", "mPayload", "bytes", "buffer", "content", "mContent")) {
            var c: Class<*>? = type
            while (c != null && c != Any::class.java) {
                try {
                    val field = c.getDeclaredField(name)
                    if (field.type == ByteArray::class.java) {
                        field.isAccessible = true
                        dataField = field
                        Log.i(TAG, "rc protocol: payload is ${c.simpleName}.$name")
                        return
                    }
                } catch (_: NoSuchFieldException) {
                    // 向上找父类
                } catch (t: Throwable) {
                    Log.w(TAG, "rc protocol: ${c.simpleName}.$name not usable - ${describe(t)}")
                }
                c = c.superclass
            }
        }
        var c: Class<*>? = type
        while (c != null && c != Any::class.java) {
            for (field in c.declaredFields) {
                if (field.type == ByteArray::class.java) {
                    field.isAccessible = true
                    dataField = field
                    Log.i(TAG, "rc protocol: payload is ${c.simpleName}.${field.name}")
                    return
                }
            }
            c = c.superclass
        }
        c = type
        while (c != null && c != Any::class.java) {
            for (m in c.declaredMethods) {
                if (m.parameterCount == 0 && m.returnType == ByteArray::class.java) {
                    m.isAccessible = true
                    dataGetter = m
                    Log.i(TAG, "rc protocol: payload from ${c.simpleName}.${m.name}()")
                    return
                }
            }
            c = c.superclass
        }
        Log.w(TAG, "rc protocol: no payload accessor on ${type.name}")
    }

    /** 0–3 字节按键/开关位域，小端拼成 int；变化时把原始 bits 回传主进程。 */
    private fun onPacket(bytes: ByteArray?) {
        if (bytes == null || bytes.size < PACKET_LEN) {
            Log.w(TAG, "rc protocol: packet too short len=${bytes?.size ?: -1}")
            return
        }
        val bits = (bytes[0].toInt() and 0xFF) or
            ((bytes[1].toInt() and 0xFF) shl 8) or
            ((bytes[2].toInt() and 0xFF) shl 16) or
            ((bytes[3].toInt() and 0xFF) shl 24)

        val hex = bytes.take(PACKET_LEN).joinToString(" ") { "%02X".format(it) }
        val sink = sink ?: return
        val bitsChanged = !bitsKnown || bits != lastBits
        // 全量 17 字节判变化：后半段（轴/滚轮通道）变化也打日志，但不回传按键消息。
        if (bitsKnown && !bitsChanged && hex == lastHex) return

        val bundle = Bundle().apply { putString(KEY_PROCESS, processName) }
        if (!bitsKnown) {
            bundle.putBoolean(KEY_INITIAL, true)
            bitsKnown = true
            Log.i(TAG, "rc protocol: first packet bits=0x${bits.toString(16)} [$hex]")
        } else if (bitsChanged) {
            Log.i(TAG, "rc protocol: packet changed bits=0x${bits.toString(16)} [$hex]")
        } else {
            Log.i(TAG, "rc protocol: packet tail bits=0x${bits.toString(16)} [$hex]")
        }
        lastBits = bits
        lastHex = hex

        if (!bitsChanged) return
        val message = Message.obtain(null, MSG_BUTTONS, bits, 0)
        message.data = bundle
        try {
            sink.send(message)
        } catch (_: Throwable) {
            // 主进程已退出，等下次绑定重建。
        }
    }

    private fun describe(t: Throwable): String =
        t.javaClass.simpleName + (t.message?.let { ": $it" } ?: "")

    companion object {
        private const val TAG = "OpenPocketCine"

        /** 协议库只把包发给以 DJI 自家 App 命名的进程。 */
        val PROCESSES = arrayOf("dji.go.v5", "com.dji.agras", "com.dji.agrasx", "com.dji.industry.pilot")

        const val EXTRA_SINK = "sink"
        const val KEY_PROCESS = "process"
        const val KEY_INITIAL = "initial"

        /** 主进程侧接收：32 位按键/开关位域在 [Message.arg1]。 */
        const val MSG_BUTTONS = 2

        private const val CMD_SET = 6
        private const val CMD_ID = 174
        private const val PACKET_LEN = 17

        private const val CLASS_MANAGER = "com.dji.protocol.ProtocolManager"
        private const val CLASS_FILTER = "com.dji.protocol.PackFilter"
        private const val CLASS_RULE = "com.dji.protocol.PackRule"
        private const val CLASS_RULE_BUILDER = "com.dji.protocol.PackRule\$Builder"
        private const val CLASS_LISTENER = "com.dji.protocol.IPackListener"
        private const val CLASS_PACK = "com.dji.protocol.Pack"

        /** 第二路由扫描的 boot classpath 目录（含 vendor / product 变体）。 */
        private val FRAMEWORK_DIRS = arrayOf(
            "/system/framework", "/system_ext/framework", "/product/framework",
            "/vendor/framework", "/system/vendor/framework", "/odm/framework",
        )

        /** 豁免前缀与必须命中的类型描述符。 */
        private const val PROTOCOL_PACKAGE = "Lcom/dji/protocol/"
        private const val PROTOCOL_CLASS = "Lcom/dji/protocol/ProtocolManager;"

        /** vdex 头：magic + 版本字，其后 dexCount / dexSize 两个 u32。 */
        private const val VDEX_HEADER_SIZE = 28

        /** C1 自定义键位（bit18）；C2=19、C3=20。 */
        const val BIT_C1 = 1 shl 18

        /** C2 自定义键位（bit19）；C1=18、C3=20。 */
        const val BIT_C2 = 1 shl 19

        /** C3 自定义键位（bit20）；C1=18、C2=19。 */
        const val BIT_C3 = 1 shl 20

        /** 拍照键半按第一行程（bit7）：半按段上报 0x80；全按段在此之上叠加 [BIT_FULL_PRESS]。 */
        const val BIT_HALF_PRESS = 1 shl 7

        /** 拍照键全按叠加位（bit6）：压到底时与 0x80 叠加成 0xc0；抓拍由 HID 0x08 通路负责。 */
        const val BIT_FULL_PRESS = 1 shl 6
    }
}

/** DJI Fly 进程。 */
class RcProtocolServiceFly : RcProtocolService()

/** 农业版进程。 */
class RcProtocolServiceAgras : RcProtocolService()

/** 农业 X 进程。 */
class RcProtocolServiceAgrasX : RcProtocolService()

/** 行业版进程。 */
class RcProtocolServiceIndustryPilot : RcProtocolService()
