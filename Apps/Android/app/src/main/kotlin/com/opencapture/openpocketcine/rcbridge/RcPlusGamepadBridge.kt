package com.opencapture.openpocketcine.rcbridge

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.util.Log
import com.opencapture.opencine.vocabulary.CamFov
import com.opencapture.opencine.vocabulary.CameraCommands
import com.opencapture.opencine.vocabulary.GamepadOperatorAction
import com.opencapture.opencine.appkit.MonitorDisplayMode
import com.opencapture.monitorui.MonitorAssistTool
import com.opencapture.openpocketcine.AppModel
import com.opencapture.openpocketcine.OperatorPrefs
import kotlin.math.abs
import kotlin.math.max

/**
 * 切法 1 对接桥：把 RC Plus 读取层产出的标准输入，**直接调用 AppModel 已有的 GamepadHost / 会话方法**，
 * 不经过 Android `KeyEvent` / `MotionEvent`，也不依赖系统里存在真实手柄设备。
 *
 * 对接点（已核对源码）：
 *  - [AppModel.updateGimbalPadStick]  → session.updateGimbalStick(x, y, sensitivity, mirror)
 *  - [AppModel.endGimbalStick]        → session.endGimbalStick()
 *  - [AppModel.handleGamepadAction]    → session.handleGamepadAction(action)
 *  - [AppModel.canDriveGimbalPad]      → 是否处于可驱动状态（Live / 未锁 / 未浏览媒体 / 数据链在线）
 *  - 变焦泵：[AppModel.zoomReadout] / [AppModel.zoomMax] / [AppModel.zoomColorHopPending] /
 *    [AppModel.updateZoomPinch] / [AppModel.endZoomPinch]，复刻上游 `GimbalGamepadDriver` 的 50ms 泵。
 *
 * 用法（在 App 进程内，与 AppModel 同生命周期）：
 *  ```
 *  val bridge = RcPlusGamepadBridge(model, context)
 *  // 读取层每出一帧：
 *  bridge.submitState(state)
 *  // 读取层检测到按键边沿：
 *  bridge.press(RcPlusButton.RECORD)
 *  ```
 *
 * 线程要求：所有回调应在主线程（会话的状态更新与命令下发都挂在 Main 调度器上）。
 */
class RcPlusGamepadBridge(private val model: AppModel, private val context: Context) {

    /** 摇杆当前是否处于推杆状态，避免回中后重复下发 endGimbalStick。 */
    private var stickActive = false

    /** 诊断日志限频时间戳。 */
    private var lastDiagAt = 0L

    // ---- 连续变焦泵（复刻上游 GimbalGamepadDriver） -----------------------------

    private val handler = Handler(Looper.getMainLooper())
    private var zoomActive = false
    private var zoomAnchor = CamFov.MIN_FACTOR
    private var zoomCurrent = CamFov.MIN_FACTOR
    private var zoomY = 0f
    private var zoomRunnable: Runnable? = null
    private var lastZoomAt = 0L

    // ---- 拍照模式切换等待 -----------------------------------------------

    /** 是否已发起“先切照片模式再抓拍”，等待期间忽略重复拍照键。 */
    private var photoArmed = false
    private var photoArmedAt = 0L
    private var photoWaiter: Runnable? = null

    /** 是否已发起“照片模式切回视频待机”，等待期间忽略重复录像键。 */
    private var recordArmed = false
    private var recordArmedAt = 0L
    private var recordWaiter: Runnable? = null

    /** 切回视频已重发次数与上一次发送时间（被相机 0xE4 拒绝后自动补发）。 */
    private var recordRetries = 0
    private var recordLastSendAt = 0L

    /** 动作映射表：与 OpenCine `GamepadOperatorMap` 保持一致。 */
    private val actionMap: Map<RcPlusButton, GamepadOperatorAction> = mapOf(
        RcPlusButton.RECORD to GamepadOperatorAction.RECORD,
        RcPlusButton.RECENTER to GamepadOperatorAction.RECENTER,
        RcPlusButton.FLIP to GamepadOperatorAction.FLIP,
        RcPlusButton.TRACK to GamepadOperatorAction.TRACK,
        RcPlusButton.ZOOM_CHIP_OUT to GamepadOperatorAction.ZOOM_CHIP_OUT,
        RcPlusButton.ZOOM_CHIP_IN to GamepadOperatorAction.ZOOM_CHIP_IN,
        RcPlusButton.ISO_UP to GamepadOperatorAction.ISO_UP,
        RcPlusButton.ISO_DOWN to GamepadOperatorAction.ISO_DOWN,
        RcPlusButton.SHUTTER_OPEN to GamepadOperatorAction.SHUTTER_OPEN,
        RcPlusButton.SHUTTER_CLOSE to GamepadOperatorAction.SHUTTER_CLOSE,
    )

    /**
     * 提交一帧摇杆/波轮状态。
     *
     * 读取层按固定频率（建议与 HID 报告一致，约 400Hz）调用；会话层内部有斜坡滤波和死区，
     * 不必在桥内再做平滑。
     */
    fun submitState(state: RcPlusInputState) {
        // 与驱动 onMotion 一致：不可驱动时只记录状态，不推杆、不变焦。
        if (!model.canDriveGimbalPad()) {
            releaseStick()
            releaseZoom()
            return
        }

        // 按设置里的摇杆轴映射取 Pan / Tilt 来源轴；反转作用在物理取值进通道前。
        val panAxis = OperatorPrefs.stickPanAxis(context)
        val tiltAxis = OperatorPrefs.stickTiltAxis(context)
        var panRaw = state.axisValue(panAxis)
        var tiltRaw = state.axisValue(tiltAxis)
        val panInv = OperatorPrefs.stickPanInverted(context)
        val tiltInv = OperatorPrefs.stickTiltInverted(context)
        if (panInv) panRaw = -panRaw
        if (tiltInv) tiltRaw = -tiltRaw

        // 居中判定只按当前配置的两个来源轴；不引用旧的 leftX/rightY 硬编码，
        // 否则改轴后未参与的旧轴回中会把推杆误判成回中。
        val stickCentered =
            abs(state.axisValue(panAxis)) < DEADZONE_EPSILON &&
                abs(state.axisValue(tiltAxis)) < DEADZONE_EPSILON

        val nowDiag = SystemClock.elapsedRealtime()
        if (nowDiag - lastDiagAt > 300) {
            lastDiagAt = nowDiag
            Log.i("RcStickMap", "pan=${panAxis.name} raw=$panRaw inv=$panInv | tilt=${tiltAxis.name} raw=$tiltRaw inv=$tiltInv centered=$stickCentered")
        }
        if (stickCentered) {
            if (stickActive) {
                stickActive = false
                model.endGimbalStick()
            }
        } else {
            stickActive = true
            // 桥内加速倍率：先对归一化轴提速并夹到 ±1；死区/expo/增益在 AppModel 逐轴完成（独立通道，不共享模长）。
            val pan = (panRaw * STICK_SPEED_SCALE).coerceIn(-1f, 1f)
            val tilt = (tiltRaw * STICK_SPEED_SCALE).coerceIn(-1f, 1f)
            model.updateGimbalPadStickIndependent(pan, tilt)
        }

        // 右波轮 → 连续变焦轴（正 = 推近；若真机方向相反，把下一行取反即可）。
        val zoomAxis = state.dialRight
        if (abs(zoomAxis) < ZOOM_DEADZONE) {
            if (zoomActive) releaseZoom()
        } else {
            // 幅度减半：满速变焦速率降到上游手柄的一半，避免轮度过快。
            zoomY = zoomAxis * ZOOM_SPEED_SCALE
            if (!zoomActive) {
                zoomAnchor = model.zoomReadout
                zoomCurrent = zoomAnchor
                zoomActive = true
                lastZoomAt = SystemClock.elapsedRealtime()
                startZoomPump()
            }
        }
    }

    /**
     * 按下一个物理按键（边沿触发，按下时调一次即可，不要连发）。
     * 映射不到 App 动作的按键会被忽略；[RcPlusButton.BACK] 由 Coordinator 拦截，不走这里。
     */
    fun press(button: RcPlusButton) {
        if (!model.canDriveGimbalPad()) return
        when (button) {
            // 拍照键：录制中忽略；非照片模式先切到照片模式，等落地后再抓拍。拍完留在照片模式。
            RcPlusButton.PHOTO -> handlePhoto()
            // 半按：在当前已选对焦点重新触发一次 AF（照片/视频界面均生效，不切模式、不抓拍、不回中心）。
            RcPlusButton.AF_HALF -> model.refocus()
            // 录像键：照片模式先切回视频待机（不自动开录）；其余模式走现有录制启停。
            RcPlusButton.RECORD -> handleRecord()
            // DISP（C2）：清屏/还原切换 LIVE ↔ CLEAN，来自协议流 bit19。
            RcPlusButton.DISP -> model.setDisplayMode(
                model.currentDispMode == MonitorDisplayMode.LIVE
            )
            // 返回键是纯 UI 导航，桥接层不处理。
            RcPlusButton.BACK -> Unit
            else -> actionMap[button]?.let { action -> model.handleGamepadAction(action) }
        }
    }

    /**
     * 执行一个用户绑定到自定义键（C1/C3）或肩键（L1…R3）的动作。
     *
     * 会话类动作复用既有拍照 / 录像通路与 [GamepadOperatorAction]；UI / 辅助工具类直接调模型层。
     * 会话类在不可驱动（未连接 / 锁 / 浏览媒体 / 链路离线）时忽略；清屏、辅助工具、LUT 属监看 UI，
     * 只要界面在前台即可执行。
     */
    fun dispatchAction(action: RcBindingAction) {
        when (action) {
            RcBindingAction.NONE -> Unit
            RcBindingAction.DISP -> model.setDisplayMode(
                model.currentDispMode == MonitorDisplayMode.LIVE
            )
            RcBindingAction.ASSIST_CYCLE -> cycleAssist()
            RcBindingAction.LUT -> model.setBorrowedLut(!model.borrowedLutEnabled())
            else -> {
                if (!model.canDriveGimbalPad()) return
                when (action) {
                    RcBindingAction.RECORD -> handleRecord()
                    RcBindingAction.PHOTO -> handlePhoto()
                    RcBindingAction.RECENTER -> model.handleGamepadAction(GamepadOperatorAction.RECENTER)
                    RcBindingAction.FLIP -> model.handleGamepadAction(GamepadOperatorAction.FLIP)
                    RcBindingAction.CANCEL_TRACK -> model.cancelTracking()
                    RcBindingAction.ZOOM_IN -> model.handleGamepadAction(GamepadOperatorAction.ZOOM_CHIP_IN)
                    RcBindingAction.ZOOM_OUT -> model.handleGamepadAction(GamepadOperatorAction.ZOOM_CHIP_OUT)
                    RcBindingAction.ISO_UP -> model.handleGamepadAction(GamepadOperatorAction.ISO_UP)
                    RcBindingAction.ISO_DOWN -> model.handleGamepadAction(GamepadOperatorAction.ISO_DOWN)
                    RcBindingAction.SHUTTER_OPEN -> model.handleGamepadAction(GamepadOperatorAction.SHUTTER_OPEN)
                    RcBindingAction.SHUTTER_CLOSE -> model.handleGamepadAction(GamepadOperatorAction.SHUTTER_CLOSE)
                    RcBindingAction.AF_TAP -> model.tapFocus(0.5f, 0.5f)
                    else -> Unit
                }
            }
        }
    }

    /**
     * 辅助工具循环：在常用监看工具里按顺序切换——关掉当前开启的，打开下一个；全关则打开首个。
     * 顺序参照监看最常用的几项，示波器 / 参考线类按需在后续扩充。
     */
    private fun cycleAssist() {
        val cycleTools = listOf(
            MonitorAssistTool.PEAK,
            MonitorAssistTool.FALSE,
            MonitorAssistTool.ZEBRA,
            MonitorAssistTool.WAVE,
            MonitorAssistTool.HISTO,
            MonitorAssistTool.GRID,
            MonitorAssistTool.GUIDES,
            MonitorAssistTool.LEVEL,
            MonitorAssistTool.MIRROR,
        )
        val onIndex = cycleTools.indexOfLast { model.assist.isOn(it) }
        val next = cycleTools[(onIndex + 1) % cycleTools.size]
        cycleTools.forEach { tool ->
            if (tool != next && model.assist.isOn(tool)) model.assist.toggle(tool)
        }
        if (!model.assist.isOn(next)) model.assist.toggle(next)
    }

    /**
     * 拍照键通路：
     *  - 正在录制 → 忽略，避免切模式中断录像；
     *  - 已在照片模式 → 直接拍一张；
     *  - 其他模式 → 先切到本机对应的照片模式 raw，轮询等相机状态落地为照片模式后再抓拍，
     *    超时兜底放弃；拍完不切回视频（留在照片模式）。
     */
    private fun handlePhoto() {
        val status = model.session.status.value
        if (status.isRecording) return
        if (CameraCommands.isPhotoMode(status.shootingMode)) {
            model.session.takePhoto()
            return
        }
        if (photoArmed) return
        photoArmed = true
        model.setShootingMode(photoModeRaw(model.session.connectedCamera?.model?.name))
        val waiter = object : Runnable {
            override fun run() {
                if (!photoArmed) return
                val current = model.session.status.value
                if (CameraCommands.isPhotoMode(current.shootingMode)) {
                    photoArmed = false
                    photoWaiter = null
                    if (!current.isRecording) model.session.takePhoto()
                    return
                }
                if (SystemClock.elapsedRealtime() - photoArmedAt >= PHOTO_MODE_TIMEOUT_MS) {
                    photoArmed = false
                    photoWaiter = null
                    return
                }
                handler.postDelayed(this, PHOTO_MODE_POLL_MS)
            }
        }
        photoWaiter = waiter
        photoArmedAt = SystemClock.elapsedRealtime()
        handler.postDelayed(waiter, PHOTO_MODE_POLL_MS)
    }

    /**
     * 录像键通路：
     *  - 正在录制 → 走现有录制启停（停止录制）；
     *  - 照片模式 → 先切回普通视频模式，轮询等落地为非照片模式后停在视频待机（不自动开录）；
     *  - 其他视频类模式 → 走现有录制启停（开始录制）。
     *
     * 照片刚拍完/刚切到照片后的短暂窗口内，相机可能对“离开照片模式”的第一发 SET 回 0xE4
     * （状态回滚仍留在照片）。这里不抢发：相机 busy 时先等待；被拒后在等待窗口内按间隔自动补发，
     * 对齐上游 UI 在 busy 时不提交切模式命令的做法，避免必须再手动按一次。
     */
    private fun handleRecord() {
        val status = model.session.status.value
        if (status.isRecording || !CameraCommands.isPhotoMode(status.shootingMode)) {
            actionMap[RcPlusButton.RECORD]?.let { model.handleGamepadAction(it) }
            return
        }
        if (recordArmed) return
        recordArmed = true
        recordRetries = 0
        recordLastSendAt = 0L
        val waiter = object : Runnable {
            override fun run() {
                if (!recordArmed) return
                val current = model.session.status.value
                if (!CameraCommands.isPhotoMode(current.shootingMode)) {
                    finishRecordArmed()
                    return
                }
                val now = SystemClock.elapsedRealtime()
                if (now - recordArmedAt >= RECORD_MODE_TIMEOUT_MS) {
                    finishRecordArmed()
                    return
                }
                // 相机忙（刚拍完照/写卡）时先等，不抢发切模式命令。
                if (model.session.controlBusy.value) {
                    handler.postDelayed(this, RECORD_MODE_POLL_MS)
                    return
                }
                val due = recordLastSendAt == 0L || now - recordLastSendAt >= RECORD_MODE_RETRY_INTERVAL_MS
                if (recordRetries < RECORD_MODE_MAX_RETRY && due) {
                    model.setShootingMode(CameraCommands.SHOOT_VIDEO)
                    recordLastSendAt = now
                    recordRetries++
                }
                handler.postDelayed(this, RECORD_MODE_POLL_MS)
            }
        }
        recordWaiter = waiter
        recordArmedAt = SystemClock.elapsedRealtime()
        handler.postDelayed(waiter, RECORD_MODE_POLL_MS)
    }

    private fun finishRecordArmed() {
        recordArmed = false
        recordWaiter = null
        recordRetries = 0
        recordLastSendAt = 0L
    }

    /** Pocket 4 / 4 Pro 照片模式 `0x17`，其余机型 `0x05`；与上游 `photoModeRaw` 一致。 */
    private fun photoModeRaw(cameraName: String?): Int {
        val n = cameraName.orEmpty().lowercase().replace(" ", "")
        return if (n.contains("pocket4")) CameraCommands.SHOOT_PHOTO_POCKET4 else CameraCommands.SHOOT_PHOTO
    }

    private fun cancelPhotoPending() {
        photoWaiter?.let { handler.removeCallbacks(it) }
        photoWaiter = null
        photoArmed = false
    }

    private fun cancelRecordPending() {
        recordWaiter?.let { handler.removeCallbacks(it) }
        recordWaiter = null
        recordArmed = false
        recordRetries = 0
        recordLastSendAt = 0L
    }

    /** 读取层停止/界面退到后台时调用，释放推杆、变焦与待发拍照/切模式状态。 */
    fun releaseStick() {
        if (stickActive) {
            stickActive = false
            model.endGimbalStick()
        }
        releaseZoom()
        cancelPhotoPending()
        cancelRecordPending()
    }

    // ---- 变焦泵实现 -----------------------------------------------------------

    private fun startZoomPump() {
        if (zoomRunnable != null) return
        lastZoomAt = SystemClock.elapsedRealtime()
        val runnable = object : Runnable {
            override fun run() {
                if (!zoomActive || !model.canDriveGimbalPad()) {
                    releaseZoom()
                    return
                }
                val now = SystemClock.elapsedRealtime()
                val dt = (now - lastZoomAt) / 1000.0
                lastZoomAt = now
                applyZoom(dt)
                handler.postDelayed(this, CamFov.ZOOM_STEP_INTERVAL_MS)
            }
        }
        zoomRunnable = runnable
        handler.postDelayed(runnable, CamFov.ZOOM_STEP_INTERVAL_MS)
    }

    private fun applyZoom(dt: Double) {
        if (model.zoomColorHopPending) {
            // D-Log2 拒绝变焦 SET 期间，按锚点倍率汇报，等色阶 hop 落地。
            val mag = zoomCurrent / max(zoomAnchor, CamFov.MIN_FACTOR)
            model.updateZoomPinch(mag)
            return
        }
        zoomCurrent = CamFov.zoomStep(zoomCurrent, zoomY.toDouble(), dt, model.zoomMax())
        val mag = zoomCurrent / max(zoomAnchor, CamFov.MIN_FACTOR)
        model.updateZoomPinch(mag)
    }

    private fun releaseZoom() {
        zoomRunnable?.let { handler.removeCallbacks(it) }
        zoomRunnable = null
        if (zoomActive) {
            zoomActive = false
            model.endZoomPinch()
        }
    }

    private companion object {
        /** 浮点零位容差，防止噪声抖动反复启停推杆。 */
        const val DEADZONE_EPSILON = 0.005f

        /** 波轮变焦死区，低于该幅度视为回中。 */
        const val ZOOM_DEADZONE = 0.06f

        /** 变焦速度系数：1.0 = 上游手柄满速；0.5 = 减半。 */
        const val ZOOM_SPEED_SCALE = 0.5f

        /** 摇杆桥内加速倍率：1.0 = 原速；叠加 App 设置灵敏度/曲线，夹到 ±1。 */
        const val STICK_SPEED_SCALE = 1.25f

        /** 切照片模式后轮询间隔。 */
        const val PHOTO_MODE_POLL_MS = 100L

        /** 等待相机切到照片模式的超时；超时放弃本次抓拍。 */
        const val PHOTO_MODE_TIMEOUT_MS = 1500L

        /** 切回视频模式后轮询间隔。 */
        const val RECORD_MODE_POLL_MS = 100L

        /** 切回视频模式总等待超时；超时放弃本次切回。 */
        const val RECORD_MODE_TIMEOUT_MS = 2500L

        /** 第一发被 0xE4 拒绝后，最多自动补发次数。 */
        const val RECORD_MODE_MAX_RETRY = 2

        /** 两次切视频 SET 之间的最小间隔，给相机写卡/退出照片模式留就绪窗口。 */
        const val RECORD_MODE_RETRY_INTERVAL_MS = 400L
    }
}
