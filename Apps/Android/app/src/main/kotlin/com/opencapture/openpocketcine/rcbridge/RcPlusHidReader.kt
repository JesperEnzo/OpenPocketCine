package com.opencapture.openpocketcine.rcbridge

import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.hardware.usb.UsbConstants
import android.hardware.usb.UsbDevice
import android.hardware.usb.UsbDeviceConnection
import android.hardware.usb.UsbEndpoint
import android.hardware.usb.UsbInterface
import android.hardware.usb.UsbManager
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.util.Log
import kotlin.math.max
import kotlin.math.min

/**
 * HID 路径读取实现：直接打开 RC Plus 内置 "DJI Virtual Joystick"（VID:PID `2CA3:1501`），
 * 抢占内核 HID 驱动后自行读取 18 字节报告，归一化后回调 [onInput] / [onButton]。
 *
 * 移植自 edgetx_apk `RcRawJoystick`，去掉了 EdgeTX 固件/SDK 回调，只保留：
 *  - 设备枚举与 USB 权限申请；
 *  - 接口抢占 + IN 端点 bulkTransfer 轮询；
 *  - 18 字节报告校验（至少 4/6 轴在行程内）；
 *  - 轴中心归零、满幅归一到 [-1,1]；
 *  - 按键位域边沿检测；
 *  - 静默看门狗 + 退避重启。
 *
 * 报告布局（18 字节，实测）：
 *  0     报告类型 0x02
 *  1     标记 0x0E
 *  2-3   滚动计数器（忽略）
 *  4-5   左水平 LH      6-7  左垂直 LV
 *  8-9   右水平 RH      10-11 右垂直 RV
 *  12-13 左波轮 dialL   14-15 右波轮 dialR
 *  16    按键位：0x01 圆键 / 0x02 返回 / 0x04 录制 / 0x08 拍照
 *  17    五维：0x01 上 0x02 下 0x04 左 0x08 右 0x10 中
 *
 * 轴：16-bit 小端，中心 1024，满幅 ±660（容错到 ±900）。
 *
 * 注意：本读取层只覆盖 HID 报告携带的输入；ARM 起飞键、C1–C3、三段开关、返航、暂停
 * 不在 HID 包里，需后续补协议流读取器（见参考文档路径 B）。
 */
class RcPlusHidReader(
    private val context: Context,
) : RcPlusControllerCoordinator.RcPlusReader {

    override var onInput: ((RcPlusInputState) -> Unit)? = null
    override var onButton: ((RcPlusButton) -> Unit)? = null

    private val appContext = context.applicationContext
    private var manager: UsbManager? = null
    private var readerThread: Thread? = null
    @Volatile private var wanted = false
    private var restartDelayMs = RESTART_MIN_MS
    private val mainHandler = Handler(Looper.getMainLooper())
    private var restartRunnable: Runnable? = null

    private var receiverRegistered = false

    // 上一帧轴原始值（保留上次位置，跳过越界字段）
    private val lastRaw = IntArray(AXIS_COUNT) { AXIS_CENTRE }
    private val rawSeen = BooleanArray(AXIS_COUNT)
    private var lastFirstByte = -1
    private var lastSecondByte = -1
    private var buttonsKnown = false
    private var lastFrameHex = ""

    override fun start() {
        if (wanted) return
        wanted = true
        val usb = appContext.getSystemService(Context.USB_SERVICE) as? UsbManager ?: return
        manager = usb
        registerPermissionReceiverIfNeeded()
        bootReader(usb)
    }

    override fun stop() {
        wanted = false
        mainHandler.removeCallbacks(restartRunnable ?: return)
        restartRunnable = null
        readerThread?.interrupt()
        readerThread = null
        lastFirstByte = -1
        lastSecondByte = -1
        buttonsKnown = false
    }

    // ---- 设备与权限 ---------------------------------------------------------

    private fun bootReader(usb: UsbManager) {
        if (readerThread != null || !wanted) return
        val device = findJoystick(usb)
        if (device == null) {
            scheduleRestart(0)
            return
        }
        if (!usb.hasPermission(device)) {
            requestPermission(usb, device)
            scheduleRestart(0)
            return
        }
        val thread = Thread({
            var reports = 0
            try {
                reports = readLoop(device)
            } catch (t: Throwable) {
                Log.w(TAG, "HID reader stopped", t)
            } finally {
                readerThread = null
                scheduleRestart(reports)
            }
        }, "rc-plus-hid")
        thread.isDaemon = true
        readerThread = thread
        thread.start()
    }

    private fun findJoystick(usb: UsbManager): UsbDevice? =
        usb.deviceList.values.firstOrNull {
            it.vendorId == VENDOR_ID && it.productId == PRODUCT_ID
        }

    private fun requestPermission(usb: UsbManager, device: UsbDevice) {
        if (receiverRegistered.not()) return
        val intent = Intent(ACTION_PERMISSION).apply { setPackage(appContext.packageName) }
        var flags = PendingIntent.FLAG_UPDATE_CURRENT
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) flags = flags or PendingIntent.FLAG_MUTABLE
        runCatching {
            usb.requestPermission(device, PendingIntent.getBroadcast(appContext, 0, intent, flags))
        }
    }

    private fun registerPermissionReceiverIfNeeded() {
        if (receiverRegistered) return
        receiverRegistered = true
        val filter = IntentFilter(ACTION_PERMISSION)
        appContext.registerReceiver(object : BroadcastReceiver() {
            override fun onReceive(received: Context?, intent: Intent?) {
                if (intent == null || ACTION_PERMISSION != intent.action) return
                val granted = intent.getBooleanExtra(UsbManager.EXTRA_PERMISSION_GRANTED, false)
                if (granted) {
                    val usb = manager ?: return
                    bootReader(usb)
                }
            }
        }, filter)
    }

    // ---- 读取循环 -----------------------------------------------------------

    private fun readLoop(device: UsbDevice): Int {
        val connection: UsbDeviceConnection = manager?.openDevice(device)
            ?: run { Log.w(TAG, "openDevice null（未授权?）"); return 0 }
        val iface: UsbInterface = device.getInterface(0)
        // force=true 挤掉内核 HID 驱动；连接关闭后驱动回挂。
        if (!connection.claimInterface(iface, true)) {
            Log.w(TAG, "claimInterface 失败，接口被占用")
            connection.close()
            return 0
        }
        var reports = 0
        try {
            val endpoint = findInEndpoint(iface) ?: run {
                Log.w(TAG, "接口上无 IN 端点"); return 0
            }
            val size = max(endpoint.maxPacketSize, REPORT_SIZE)
            val fallback = ByteArray(size)
            val frame = ByteArray(size)
            var lastReportMs = System.currentTimeMillis()
            var lastUsableMs = lastReportMs
            var ignored = 0

            while (wanted) {
                // bulkTransfer 带超时轮询；标准 SDK 的 requestWait() 为无参阻塞调用，
                // 无超时重载，故这里不走异步 UsbRequest。
                val length = connection.bulkTransfer(endpoint, fallback, fallback.size, REQUEST_WAIT_TIMEOUT_MS)
                if (length > 0) System.arraycopy(fallback, 0, frame, 0, min(length, frame.size))

                if (length <= 0) {
                    if (System.currentTimeMillis() - lastReportMs > SILENT_LIMIT) break
                    continue
                }
                lastReportMs = System.currentTimeMillis()

                if (!isStickReport(frame, length)) {
                    ignored++
                    val limit = if (reports == 0) STARTUP_GRACE_MS else SILENT_LIMIT
                    if (System.currentTimeMillis() - lastUsableMs > limit) break
                    continue
                }
                lastUsableMs = System.currentTimeMillis()
                reports++
                dispatchFrame(frame, length)
            }
            if (ignored > 0) Log.i(TAG, "停止：$reports 帧有效，$ignored 帧被忽略")
            return reports
        } finally {
            connection.releaseInterface(iface)
            connection.close()
        }
    }

    private fun findInEndpoint(iface: UsbInterface): UsbEndpoint? {
        var bulk: UsbEndpoint? = null
        for (i in 0 until iface.endpointCount) {
            val ep = iface.getEndpoint(i)
            if (ep.direction != UsbConstants.USB_DIR_IN) continue
            if (ep.type == UsbConstants.USB_ENDPOINT_XFER_INT) return ep
            if (ep.type == UsbConstants.USB_ENDPOINT_XFER_BULK && bulk == null) bulk = ep
        }
        return bulk
    }

    // ---- 报告解析 -----------------------------------------------------------

    /** 至少 4/6 轴在行程内才认为是摇杆报告，避免状态帧被解成全零。 */
    private fun isStickReport(data: ByteArray, length: Int): Boolean {
        if (length < BUTTON_LAST + 1) return false
        var inside = 0
        for (i in 0 until AXIS_COUNT) {
            if (insideTravel(le16(data, AXIS_FIRST + i * 2))) inside++
        }
        return inside >= AXIS_MIN_INSIDE
    }

    private fun dispatchFrame(data: ByteArray, length: Int) {
        // 采集调试：整帧原始 hex 变化时全量打出，定位肩键/滚轮等未解析输入。
        val frameHex = data.take(min(length, REPORT_SIZE)).joinToString(" ") { "%02X".format(it) }
        if (frameHex != lastFrameHex) {
            lastFrameHex = frameHex
            Log.i(TAG, "hid frame: $frameHex")
        }
        val axes = FloatArray(AXIS_COUNT)
        for (i in 0 until AXIS_COUNT) {
            val raw = le16(data, AXIS_FIRST + i * 2)
            axes[i] = if (insideTravel(raw)) {
                rawSeen[i] = true
                lastRaw[i] = raw
                // 中心归零，满幅 ±660 归一到 [-1,1]；夹到 [-1,1]。
                ((raw - AXIS_CENTRE).toFloat() / STICK_FULL).coerceIn(-1f, 1f)
            } else {
                // 越界字段保留上次位置，防止把通道钉到行程端。
                if (rawSeen[i]) (lastRaw[i] - AXIS_CENTRE).toFloat() / STICK_FULL else 0f
            }
        }

        // axes[0]=LH 左水平、[1]=LV 左垂直、[2]=RH 右水平、[3]=RV 右垂直；波轮 axes[4]/axes[5]。
        onInput?.invoke(
            RcPlusInputState(
                leftX = axes[0],
                leftY = axes[1],
                rightX = axes[2],
                rightY = axes[3],
                dialLeft = axes[4],
                dialRight = axes[5],
            )
        )
        dispatchButtons(data, length)
    }

    private fun dispatchButtons(data: ByteArray, length: Int) {
        if (length <= BUTTON_LAST) return
        val first = data[BUTTON_FIRST].toInt() and 0xFF
        val second = data[BUTTON_LAST].toInt() and 0xFF
        if (buttonsKnown && first == lastFirstByte && second == lastSecondByte) return

        val wasFirst = lastFirstByte
        val wasSecond = lastSecondByte
        buttonsKnown = true
        lastFirstByte = first
        lastSecondByte = second

        // 采集调试：按键字节每次变化即打全量两字节（含已解码位），供逐键建表。
        Log.i(TAG, "hid keys: byte16=0x%02X byte17=0x%02X".format(first, second))

        // 录制：byte16 0x04，按下边沿。
        if (wasFirst >= 0 && ((wasFirst xor first) and RECORD_BIT) != 0) {
            if ((first and RECORD_BIT) != 0) onButton?.invoke(RcPlusButton.RECORD)
        }
        // 圆键 0x01 → 云台回中；返回 0x02 → UI 返回；拍照 0x08 → 快门（按模式分流）。
        if (wasFirst >= 0) {
            if (((wasFirst xor first) and ROUND_BIT) != 0 && (first and ROUND_BIT) != 0)
                onButton?.invoke(RcPlusButton.RECENTER)
            if (((wasFirst xor first) and BACK_BIT) != 0 && (first and BACK_BIT) != 0)
                onButton?.invoke(RcPlusButton.BACK)
            if (((wasFirst xor first) and PHOTO_BIT) != 0 && (first and PHOTO_BIT) != 0)
                onButton?.invoke(RcPlusButton.PHOTO)
            // 半按对焦（0x40）：按下边沿触发一次中心 AF，与全按抓拍互不干扰。
            if (((wasFirst xor first) and HALF_PRESS_BIT) != 0 && (first and HALF_PRESS_BIT) != 0)
                onButton?.invoke(RcPlusButton.AF_HALF)
        }

        // 五维方向 → 映射到已有动作（上下=ISO，左右=快门；中心=回中）。
        val fiveWay = intArrayOf(
            FIVE_UP, FIVE_DOWN, FIVE_LEFT, FIVE_RIGHT, FIVE_CENTRE
        )
        val actions = arrayOf(
            RcPlusButton.ISO_UP, RcPlusButton.ISO_DOWN,
            RcPlusButton.SHUTTER_OPEN, RcPlusButton.SHUTTER_CLOSE,
            RcPlusButton.RECENTER,
        )
        for (i in fiveWay.indices) {
            val was = wasSecond >= 0 && (wasSecond and fiveWay[i]) != 0
            val now = (second and fiveWay[i]) != 0
            if (now && !was) onButton?.invoke(actions[i])
        }
        // 未解码位诊断：byte16 高 4 位、byte17 高 3 位不在已解码按键内。C1–C3、三段开关等
        // 按压时若这些位发生翻转，边沿输出 hex 到 logcat，供复核一代 rm700 是否走 HID 报告。
        val unknownFirst = first and UNDECODED_FIRST
        val unknownSecond = second and UNDECODED_SECOND
        val wasUnknownFirst = if (wasFirst >= 0) wasFirst and UNDECODED_FIRST else -1
        val wasUnknownSecond = if (wasSecond >= 0) wasSecond and UNDECODED_SECOND else -1
        if (unknownFirst != wasUnknownFirst || unknownSecond != wasUnknownSecond) {
            Log.w(TAG, "未解码按键位变化 byte16=0x%02X byte17=0x%02X".format(first, second))
        }
        // 拍照(0x08)、返回(0x02)、圆键(0x01) 已接入：拍照复用快门通路，返回走 UI 回调，圆键回中。
    }

    // ---- 看门狗与重启 -------------------------------------------------------

    private fun scheduleRestart(reports: Int) {
        if (!wanted) return
        val handler = mainHandler
        if (reports > 0) restartDelayMs = RESTART_MIN_MS
        val delay = restartDelayMs
        restartDelayMs = min(restartDelayMs * 2, RESTART_MAX_MS)
        val runnable = Runnable {
            if (!wanted) return@Runnable
            val usb = manager ?: return@Runnable
            bootReader(usb)
        }
        restartRunnable = runnable
        handler.postDelayed(runnable, delay.toLong())
    }

    private fun le16(data: ByteArray, offset: Int): Int =
        (data[offset].toInt() and 0xFF) or ((data[offset + 1].toInt() and 0xFF) shl 8)

    private fun insideTravel(value: Int): Boolean =
        value in AXIS_CENTRE - AXIS_TRAVEL_MAX..AXIS_CENTRE + AXIS_TRAVEL_MAX

    private companion object {
        const val TAG = "RcPlusHidReader"
        const val VENDOR_ID = 0x2CA3
        const val PRODUCT_ID = 0x1501

        const val AXIS_COUNT = 6
        const val AXIS_FIRST = 4
        const val AXIS_CENTRE = 1024
        const val STICK_FULL = 660f
        const val AXIS_TRAVEL_MAX = 900
        const val AXIS_MIN_INSIDE = AXIS_COUNT - 2
        const val REPORT_SIZE = 18

        const val BUTTON_FIRST = AXIS_FIRST + AXIS_COUNT * 2   // 16
        const val BUTTON_LAST = BUTTON_FIRST + 1              // 17

        const val RECORD_BIT = 0x04
        const val ROUND_BIT = 0x01
        const val BACK_BIT = 0x02
        const val PHOTO_BIT = 0x08
        const val HALF_PRESS_BIT = 0x40
        const val FIVE_UP = 0x01
        const val FIVE_DOWN = 0x02
        const val FIVE_LEFT = 0x04
        const val FIVE_RIGHT = 0x08
        const val FIVE_CENTRE = 0x10

        /** 未解码按键位掩码：byte16 高 4 位去掉已解码的半按位 0x40、byte17 高 3 位（C1–C3/三段开关等诊断位）。 */
        const val UNDECODED_FIRST = 0xB0
        const val UNDECODED_SECOND = 0x60

        const val SILENT_LIMIT = 4000L
        const val STARTUP_GRACE_MS = 1000L
        const val REQUEST_WAIT_TIMEOUT_MS = 500
        const val RESTART_MIN_MS = 1000
        const val RESTART_MAX_MS = 15000

        const val ACTION_PERMISSION = "com.opencapture.openpocketcine.RC_PLUS_HID_PERMISSION"
    }
}
