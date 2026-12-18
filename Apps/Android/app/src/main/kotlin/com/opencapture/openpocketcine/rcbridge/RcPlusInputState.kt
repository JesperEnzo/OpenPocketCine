package com.opencapture.openpocketcine.rcbridge

/**
 * RC Plus 物理输入的标准化快照（与 edgetx_apk 读取层解耦）。
 *
 * 读取层（USB HID `2CA3:1501` + DJI 协议流）把原始轴/位域换算成这里的 [-1,1] 浮点和按键枚举，
 * 再交给 [RcPlusGamepadBridge] 下发到 OpenPocketCine 会话。
 *
 * 摇杆分配（两轮独立）：
 *  - [leftX]  左摇杆水平  → Pan（横移/偏航），-1 左 / +1 右
 *  - [rightY] 右摇杆垂直  → Tilt（俯仰），-1 下 / +1 上（方向以 updateGimbalStick 为准）
 *  - [rightX] 右摇杆水平  → Roll（横滚），协议层第三轴尚未接通，本轮先读取预留
 *  - [leftY]  左摇杆垂直  本轮不映射云台轴，预留
 * 全部数值已做中心归零、满幅归一，死区/曲线由会话层 [CameraCommands] 处理。
 */
data class RcPlusInputState(
    val leftX: Float = 0f,
    val leftY: Float = 0f,
    val rightX: Float = 0f,
    val rightY: Float = 0f,
    val dialLeft: Float = 0f,
    val dialRight: Float = 0f,
) {
    /** 旧的硬编码居中判定（leftX/rightY），已被按配置轴的判定取代，保留仅作参考。 */
    val isGimbalCentered: Boolean
        get() = leftX == 0f && rightY == 0f

    /** 取某个摇杆物理轴的归一化取值。 */
    fun axisValue(axis: RcStickAxis): Float = when (axis) {
        RcStickAxis.LEFT_X -> leftX
        RcStickAxis.LEFT_Y -> leftY
        RcStickAxis.RIGHT_X -> rightX
        RcStickAxis.RIGHT_Y -> rightY
    }
}

/**
 * RC Plus 物理按键 → OpenPocketCine 动作的映射候选。
 *
 * 会话动作（[GamepadOperatorAction]）走桥接 [RcPlusGamepadBridge.press]；
 * [PHOTO] 在非照片模式先切到照片模式、等落地后再抓拍（录制中忽略）；[BACK] 是纯 UI 导航，
 * 不进会话，由 Coordinator 回调 Activity 的返回分发。
 * C1–C3、三段开关、ARM 起飞键不在 HID 报告里，留待协议流阶段接入。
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
    PHOTO,         // 拍照键（非照片模式先切照片模式再抓拍；录制中忽略）→ Bridge.handlePhoto()
    AF_HALF,       // 拍照键半按 → 中心触发一次 AF（照片/视频界面均生效，不切模式、不抓拍）
    BACK,          // 返回键（UI 导航，不进会话）→ Coordinator.onBack
    DISP,          // C2：清屏/还原切换（协议流 bit19）
    C1,            // 自定义键 C1（协议流 bit18）→ 按用户绑定执行
    C3,            // 自定义键 C3（协议流 bit20）→ 按用户绑定执行
    L1,            // 左肩键 L1（KEYCODE_F1）→ 按用户绑定执行
    L2,            // 左肩键 L2（KEYCODE_F2）→ 按用户绑定执行
    L3,            // 左肩键 L3（KEYCODE_F3）→ 按用户绑定执行
    R1,            // 右肩键 R1（KEYCODE_F4）→ 按用户绑定执行
    R2,            // 右肩键 R2（KEYCODE_F5）→ 按用户绑定执行
    R3,            // 右肩键 R3（KEYCODE_F6）→ 按用户绑定执行
}
