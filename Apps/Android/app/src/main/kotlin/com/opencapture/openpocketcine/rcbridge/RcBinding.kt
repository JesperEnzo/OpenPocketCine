package com.opencapture.openpocketcine.rcbridge

import android.view.KeyEvent
import com.opencapture.monitorui.MonitorAssistTool

/**
 * 可被用户在设置里自由绑定到 RC Plus 自定义 / 肩键的动作全集。
 *
 * 执行统一走 [RcPlusGamepadBridge.dispatchAction]；会话类动作复用既有
 * [GamepadOperatorAction] 通路，UI / 辅助工具类动作直接调 [AppModel] 已暴露的方法。
 *
 * 固定映射（摇杆、变焦波轮、五维、拍照 / 录像、半按 AF、返回）不开放重绑；
 * 自定义键 C1 / C2 / C3 与肩键 L1…R3 均可自由绑定。
 */
enum class RcBindingAction(val label: String, val assistTool: MonitorAssistTool? = null) {
    NONE("不绑定"),
    RECORD("录制 / 停止"),
    PHOTO("抓拍"),
    RECENTER("云台回中"),
    FLIP("云台翻转"),
    CANCEL_TRACK("取消追踪"),
    ZOOM_IN("变焦拉近"),
    ZOOM_OUT("变焦拉远"),
    ISO_UP("ISO 加"),
    ISO_DOWN("ISO 减"),
    SHUTTER_OPEN("快门 +1"),
    SHUTTER_CLOSE("快门 -1"),
    DISP("清屏 / 还原"),
    AF_TAP("中心对焦"),
    ASSIST_CYCLE("辅助工具循环"),
    LUT("LUT 开关"),
    ASSIST_PEAK(MonitorAssistTool.PEAK.title, MonitorAssistTool.PEAK),
    ASSIST_FALSE(MonitorAssistTool.FALSE.title, MonitorAssistTool.FALSE),
    ASSIST_ZEBRA(MonitorAssistTool.ZEBRA.title, MonitorAssistTool.ZEBRA),
    ASSIST_WAVE(MonitorAssistTool.WAVE.title, MonitorAssistTool.WAVE),
    ASSIST_PARADE(MonitorAssistTool.PARADE.title, MonitorAssistTool.PARADE),
    ASSIST_HISTO(MonitorAssistTool.HISTO.title, MonitorAssistTool.HISTO),
    ASSIST_VECTOR(MonitorAssistTool.VECTOR.title, MonitorAssistTool.VECTOR),
    ASSIST_LIGHTS(MonitorAssistTool.LIGHTS.title, MonitorAssistTool.LIGHTS),
    ASSIST_ND(MonitorAssistTool.ND.title, MonitorAssistTool.ND),
    ASSIST_EV(MonitorAssistTool.EV.title, MonitorAssistTool.EV),
    ASSIST_AUDIO(MonitorAssistTool.AUDIO.title, MonitorAssistTool.AUDIO),
    ASSIST_GUIDES(MonitorAssistTool.GUIDES.title, MonitorAssistTool.GUIDES),
    ASSIST_GRID(MonitorAssistTool.GRID.title, MonitorAssistTool.GRID),
    ASSIST_CROSS(MonitorAssistTool.CROSS.title, MonitorAssistTool.CROSS),
    ASSIST_LEVEL(MonitorAssistTool.LEVEL.title, MonitorAssistTool.LEVEL),
    ASSIST_DESQ(MonitorAssistTool.DESQ.title, MonitorAssistTool.DESQ),
    ASSIST_MIRROR(MonitorAssistTool.MIRROR.title, MonitorAssistTool.MIRROR),
    ;

    companion object {
        fun fromRaw(raw: String?): RcBindingAction =
            entries.firstOrNull { it.name == raw } ?: NONE
    }
}

/**
 * 可自由绑定到 Pan / Tilt 云台通道的摇杆物理轴。
 *
 * 四个轴均已在 [RcPlusInputState] 归一化到 [-1,1]；Roll（横滚）协议第三轴未接通，
 * 不在此列。
 */
enum class RcStickAxis(val label: String) {
    LEFT_X("左摇杆 · 左右"),
    LEFT_Y("左摇杆 · 上下"),
    RIGHT_X("右摇杆 · 左右"),
    RIGHT_Y("右摇杆 · 上下"),
    ;

    companion object {
        fun fromRaw(raw: String?, default: RcStickAxis): RcStickAxis =
            entries.firstOrNull { it.name == raw } ?: default
    }
}

/** 可自由绑定的物理键。
 *
 *  - [C1] / [C3]：DJI 私有协议流按键（C1=bit18、C3=bit20），由 [RcProtocolClient] 上送；
 *  - [L1]…[R3]：六个肩键走标准 Android `KeyEvent`（F1…F6），由 MainActivity 派发。
 *
 * [keyCode] 仅肩键有值，用于把 [KeyEvent.keyCode] 映射回本枚举；自定义键为 null。
 */
enum class RcBindableKey(val label: String, val keyCode: Int?) {
    C1("C1 键", null),
    C2("C2 键", null),
    C3("C3 键", null),
    L1("L1 左肩键", KeyEvent.KEYCODE_F1),
    L2("L2 左肩键", KeyEvent.KEYCODE_F2),
    L3("L3 左肩键", KeyEvent.KEYCODE_F3),
    R1("R1 右肩键", KeyEvent.KEYCODE_F4),
    R2("R2 右肩键", KeyEvent.KEYCODE_F5),
    R3("R3 右肩键", KeyEvent.KEYCODE_F6),
    ;

    companion object {
        /** KeyEvent keycode → 肩键；协议流自定义键不在此表。 */
        val byKeyCode: Map<Int, RcBindableKey> =
            entries.mapNotNull { key -> key.keyCode?.let { it to key } }.toMap()

        /** 出厂默认绑定；用户未自定义时按此表执行。 */
        val defaults: Map<RcBindableKey, RcBindingAction> = mapOf(
            C1 to RcBindingAction.ASSIST_CYCLE,
            C2 to RcBindingAction.DISP,
            C3 to RcBindingAction.LUT,
            L1 to RcBindingAction.ZOOM_OUT,
            L2 to RcBindingAction.ISO_DOWN,
            L3 to RcBindingAction.PHOTO,
            R1 to RcBindingAction.ZOOM_IN,
            R2 to RcBindingAction.ISO_UP,
            R3 to RcBindingAction.AF_TAP,
        )
    }
}

/** 可绑定物理键对应的标准按键枚举；其余固定映射键返回 null。 */
val RcPlusButton.bindableKey: RcBindableKey?
    get() = when (this) {
        RcPlusButton.C1 -> RcBindableKey.C1
        RcPlusButton.DISP -> RcBindableKey.C2
        RcPlusButton.C3 -> RcBindableKey.C3
        RcPlusButton.L1 -> RcBindableKey.L1
        RcPlusButton.L2 -> RcBindableKey.L2
        RcPlusButton.L3 -> RcBindableKey.L3
        RcPlusButton.R1 -> RcBindableKey.R1
        RcPlusButton.R2 -> RcBindableKey.R2
        RcPlusButton.R3 -> RcBindableKey.R3
        else -> null
    }
