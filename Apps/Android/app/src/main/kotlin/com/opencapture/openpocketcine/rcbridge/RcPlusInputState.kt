package com.opencapture.openpocketcine.rcbridge

/**
 * RC Plus 物理输入的标准化快照（与 edgetx_apk 读取层解耦）。
 *
 * 读取层（USB HID `2CA3:1501` + DJI 协议流）把原始轴/位域换算成这里的 [-1,1] 浮点和按键枚举，
 * 再交给 [RcPlusGamepadBridge] 下发到 OpenPocketCine 会话。
 *
 * 约定：
 *  - [pan]   水平（偏航），-1 左 / +1 右
 *  - [tilt]  垂直（俯仰），-1 下 / +1 上（App 侧 Y 方向以 updateGimbalStick 为准）
 *  - 全部数值已做中心归零、满幅归一，死区/曲线由会话层 [CameraCommands] 处理。
 */
data class RcPlusInputState(
    val pan: Float = 0f,
    val tilt: Float = 0f,
    val dialLeft: Float = 0f,
    val dialRight: Float = 0f,
) {
    /** 摇杆是否回到中位（用于判定结束推杆）。 */
    val isStickCentered: Boolean
        get() = pan == 0f && tilt == 0f
}

/**
 * RC Plus 物理按键 → OpenPocketCine 动作枚举的映射候选。
 *
 * 只保留 App 已实现的 10 个动作；未实现的功能（拍照、C1–C3、三段开关）在读取层先挂起，
 * 等会话层扩展对应动作后再接。
 */
enum class RcPlusButton {
    RECORD,        // 录制开关            → GamepadOperatorAction.RECORD
    RECENTER,      // 云台回中（双击等效）→ GamepadOperatorAction.RECENTER
    FLIP,          // 翻转云台            → GamepadOperatorAction.FLIP
    TRACK,         // 追踪开关            → GamepadOperatorAction.TRACK
    ZOOM_CHIP_OUT, // 变焦拉远一档        → GamepadOperatorAction.ZOOM_CHIP_OUT
    ZOOM_CHIP_IN,  // 变焦推近一档        → GamepadOperatorAction.ZOOM_CHIP_IN
    ISO_UP,        // ISO +1              → GamepadOperatorAction.ISO_UP
    ISO_DOWN,      // ISO -1              → GamepadOperatorAction.ISO_DOWN
    SHUTTER_OPEN,  // 快门开 +1           → GamepadOperatorAction.SHUTTER_OPEN
    SHUTTER_CLOSE, // 快门关 -1          → GamepadOperatorAction.SHUTTER_CLOSE
}
