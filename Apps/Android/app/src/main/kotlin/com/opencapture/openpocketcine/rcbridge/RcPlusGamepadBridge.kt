package com.opencapture.openpocketcine.rcbridge

import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import com.opencapture.opencine.vocabulary.CamFov
import com.opencapture.opencine.vocabulary.GamepadOperatorAction
import com.opencapture.openpocketcine.AppModel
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
 *  val bridge = RcPlusGamepadBridge(model)
 *  // 读取层每出一帧：
 *  bridge.submitState(state)
 *  // 读取层检测到按键边沿：
 *  bridge.press(RcPlusButton.RECORD)
 *  ```
 *
 * 线程要求：所有回调应在主线程（会话的状态更新与命令下发都挂在 Main 调度器上）。
 */
class RcPlusGamepadBridge(private val model: AppModel) {

    /** 摇杆当前是否处于推杆状态，避免回中后重复下发 endGimbalStick。 */
    private var stickActive = false

    // ---- 连续变焦泵（复刻上游 GimbalGamepadDriver） -----------------------------

    private val handler = Handler(Looper.getMainLooper())
    private var zoomActive = false
    private var zoomAnchor = CamFov.MIN_FACTOR
    private var zoomCurrent = CamFov.MIN_FACTOR
    private var zoomY = 0f
    private var zoomRunnable: Runnable? = null
    private var lastZoomAt = 0L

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

        // 左摇杆 → 云台推杆。
        val stickCentered = state.isStickCentered ||
            (abs(state.pan) < DEADZONE_EPSILON && abs(state.tilt) < DEADZONE_EPSILON)
        if (stickCentered) {
            if (stickActive) {
                stickActive = false
                model.endGimbalStick()
            }
        } else {
            stickActive = true
            // AppModel 内部已带 sensitivity 与镜像补偿；这里只传归一化轴。
            model.updateGimbalPadStick(state.pan, state.tilt)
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
            // 拍照键：直接拍一张静态照片，不随当前拍照/录像模式分流。
            RcPlusButton.PHOTO -> model.session.takePhoto()
            // 返回键是纯 UI 导航，桥接层不处理。
            RcPlusButton.BACK -> Unit
            else -> actionMap[button]?.let { action -> model.handleGamepadAction(action) }
        }
    }

    /** 读取层停止/界面退到后台时调用，释放推杆与变焦状态。 */
    fun releaseStick() {
        if (stickActive) {
            stickActive = false
            model.endGimbalStick()
        }
        releaseZoom()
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
    }
}
