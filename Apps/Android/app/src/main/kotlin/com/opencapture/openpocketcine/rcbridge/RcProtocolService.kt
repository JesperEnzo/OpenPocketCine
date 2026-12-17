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
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.lang.reflect.Modifier
import java.lang.reflect.Proxy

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
 * 代理的 `asBinder()` 返回 [listenerBinder]：协议 manager 把该 binder 包成 AIDL 代理并在上面
 * transact，包以 parceled `Pack` 到达 [listenerBinder.onTransact]——事务 1 = onSuccess(Pack)，
 * 2 = onFailure(ECode)。同进程直调 `onSuccess` 的情况也在代理调用里覆盖。
 *
 * ## 隐藏 API
 * 这些类不是公开 API，App 侧反射默认被过滤。先反射豁免 `Lcom/dji/protocol/`（嵌套反射绕过，
 * 直接查 `VMRuntime` 本身会被限制拒绝），不行再放宽 `L`。豁免失败时本类只记诊断日志——
 * dex/vdex 拷贝回退留作真机确认豁免不可行后再补。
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

    private var lastBits = 0
    private var bitsKnown = false

    /** 本进程名，随每条消息回传，便于主进程侧识别是哪个 DJI 进程在应答。 */
    private val processName: String
        get() {
            return try {
                Application.getProcessName() ?: packageName
            } catch (t: Throwable) {
                packageName
            }
        }

    private val listenerBinder = object : Binder() {
        override fun onTransact(code: Int, data: Parcel, reply: Parcel?, flags: Int): Boolean {
            if (code == TX_ON_SUCCESS) {
                data.enforceInterface(DESCRIPTOR)
                val present = data.readInt() != 0
                Log.i(TAG, "rc protocol: onSuccess transact, pack present=$present")
                if (present) readPack(data)
                return true
            }
            if (code == TX_ON_FAILURE) {
                data.enforceInterface(DESCRIPTOR)
                Log.w(TAG, "rc protocol: manager reported a failure in $processName")
                return true
            }
            return super.onTransact(code, data, reply, flags)
        }
    }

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
                arrayOf<Class<*>>(Int::class.javaPrimitiveType!!, Int::class.javaPrimitiveType!!),
                arrayOf(CMD_SET, CMD_ID))
            val rule = call(builderClass, prepared, "build")
            call(filterClass, filter, "addRule", arrayOf(ruleClass), arrayOf(rule))

            val loader = listenerClass.classLoader ?: javaClass.classLoader!!
            val listener = Proxy.newProxyInstance(loader, arrayOf(listenerClass)) { _, method, args ->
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

    /** 豁免 DJI 包的隐藏 API；先窄包，再放宽到整个运行时。 */
    private fun exemptHiddenApis() {
        if (tryExempt("Lcom/dji/protocol/")) return
        if (tryExempt("L")) {
            Log.i(TAG, "rc protocol: narrow exemption refused, whole-runtime worked")
        } else {
            Log.w(TAG, "rc protocol: hidden-API exemption refused; dex fallback not implemented yet")
        }
    }

    /** 一次豁免尝试；`VMRuntime` 经嵌套反射拿到，避免直接查隐藏方法被拒。 */
    private fun tryExempt(prefix: String): Boolean {
        return try {
            val forName = Class::class.java.getDeclaredMethod("forName", String::class.java)
            val getDeclaredMethod = Class::class.java.getDeclaredMethod(
                "getDeclaredMethod", String::class.java, Array<Class<*>>::class.java)

            val runtime = forName.invoke(null, "dalvik.system.VMRuntime") as Class<*>?
                ?: return false
            val getRuntimeMethod = getDeclaredMethod.invoke(
                runtime, "getRuntime", emptyArray<Class<*>>()) as Method
            val instance = getRuntimeMethod.invoke(null)
            val exemptMethod = getDeclaredMethod.invoke(
                runtime, "setHiddenApiExemptions",
                arrayOf<Class<*>>(Array<String>::class.java)) as Method
            exemptMethod.invoke(instance, arrayOf<Any?>(arrayOf(prefix)))
            Log.i(TAG, "rc protocol: hidden API exempted ($prefix)")
            true
        } catch (t: Throwable) {
            Log.w(TAG, "rc protocol: exempt '$prefix' failed - ${describe(t)}")
            false
        }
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

    private fun djiClass(name: String): Class<*> = Class.forName(name)

    // ----------------------------------------------------------------- 报文 --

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

        val hex = bytes.take(8).joinToString(" ") { "%02X".format(it) }
        val sink = sink ?: return
        if (bitsKnown && bits == lastBits) {
            Log.i(TAG, "rc protocol: packet unchanged bits=0x${bits.toString(16)} [$hex]")
            return
        }

        val bundle = Bundle().apply { putString(KEY_PROCESS, processName) }
        if (!bitsKnown) {
            bundle.putBoolean(KEY_INITIAL, true)
            bitsKnown = true
            Log.i(TAG, "rc protocol: first packet bits=0x${bits.toString(16)} [$hex]")
        } else {
            Log.i(TAG, "rc protocol: packet changed bits=0x${bits.toString(16)} [$hex]")
        }
        lastBits = bits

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

        private const val DESCRIPTOR = "com.dji.protocol.IPackListener"
        private const val TX_ON_SUCCESS = 1
        private const val TX_ON_FAILURE = 2

        /** C2 自定义键位（bit19）；C1=18、C3=20。 */
        const val BIT_C2 = 1 shl 19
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
