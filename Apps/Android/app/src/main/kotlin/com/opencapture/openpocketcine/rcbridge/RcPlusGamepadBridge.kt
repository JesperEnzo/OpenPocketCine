package com.opencapture.openpocketcine.rcbridge

import com.opencapture.opencine.vocabulary.GamepadOperatorAction
import com.opencapture.openpocketcine.AppModel
import kotlin.math.abs

/**
 * 切法 1 对接桥：把 RC Plus 读取层产出的标准输入，**直接调用 AppModel 已有的 GamepadHost / 会话方法**，
 * 不经过 Android `KeyEvent` / `MotionEvent`，也不依赖系统里存在真实手柄设备。
 *
 * 对接点（已核对源码）：
 *  - [AppModel.updateGimbalPadStick]  → session.updateGimbalStick(x, y, sensitivity, mirror)
 *  - [AppModel.endGimbalStick]        → session.endGimbalStick()
 *  - [AppModel.handleGamepadAction]    → session.handleGamepadAction(action)
 *  - [AppModel.canDriveGimbalPad]      → 是否处于可驱动状态（Live / 未锁 / 未浏览媒体 / 数据链在线）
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
        // 与驱动 onMotion 一致：不可驱动时只记录状态，不推杆。
        if (!model.canDriveGimbalPad()) {
            stickActive = false
            return
        }

        val centered = state.isStickCentered ||
            (abs(state.pan) < DEADZONE_EPSILON && abs(state.tilt) < DEADZONE_EPSILON)

        if (centered) {
            if (stickActive) {
                stickActive = false
                model.endGimbalStick()
            }
            return
        }

        stickActive = true
        // AppModel 内部已带 sensitivity 与镜像补偿；这里只传归一化轴。
        model.updateGimbalPadStick(state.pan, state.tilt)
    }

    /**
     * 按下一个物理按键（边沿触发，按下时调一次即可，不要连发）。
     * 映射不到 App 动作的按键会被忽略，可在读取层先按按键位域做白名单。
     */
    fun press(button: RcPlusButton) {
        if (!model.canDriveGimbalPad()) return
        actionMap[button]?.let { action ->
            model.handleGamepadAction(action)
        }
    }

    /** 读取层停止/界面退到后台时调用，释放推杆状态。 */
    fun releaseStick() {
        if (stickActive) {
            stickActive = false
            model.endGimbalStick()
        }
    }

    private companion object {
        /** 浮点零位容差，防止噪声抖动反复启停推杆。 */
        const val DEADZONE_EPSILON = 0.005f
    }
}
