package com.opencapture.openpocketcine

import com.opencapture.opencine.appkit.MonitorTeleprompterModel
import com.opencapture.opencine.cameracontrols.MonitorTeleprompterImport

import com.opencapture.openpocketcine.diagnostics.AppDiagnostics
import com.opencapture.openpocketcine.rcbridge.RcBindableKey
import com.opencapture.openpocketcine.rcbridge.RcBindingAction
import com.opencapture.openpocketcine.rcbridge.RcStickAxis
import android.content.Context
import androidx.core.content.edit
import com.opencapture.opencine.cameracontrols.OperatorPreferenceStore
import com.opencapture.opencine.runtime.MonitorGlesUpscaler
import com.opencapture.monitorui.settings.MonitorSettingsTab
import com.opencapture.opencine.appkit.CameraSettingsPresetStore
import com.opencapture.opencine.appkit.MonitorDisplaySection
import com.opencapture.opencine.appkit.MonitorDisplayChrome
import com.opencapture.opencine.appkit.MonitorDisplayMode



/** The operator's choices in this app's existing preferences file and keys. */
object OperatorPrefs : OperatorPreferenceStore(
    file = "openpocketcine.operator", keyPrefix = "OpenPocketCine.", remoteShutterDefault = false,
) {
    private val FEED_UPSCALER = key("feedUpscaler")

    fun feedUpscaler(context: Context): MonitorGlesUpscaler =
        MonitorGlesUpscaler.fromStored(prefs(context).getString(FEED_UPSCALER, null))

    fun setFeedUpscaler(context: Context, value: MonitorGlesUpscaler) {
        prefs(context).edit { putString(FEED_UPSCALER, value.label) }
        AppDiagnostics.reporting.noteFeedUpscaler(value.label)
    }

    internal fun teleprompter(context: Context) =
        MonitorTeleprompterModel(prefs(context), "OpenPocketCine.teleprompter.", context.filesDir.resolve("teleprompter/script.properties")) { link ->
            MonitorTeleprompterImport.remoteOnInternet(context, link)
        }

    /** Saved exposure and white balance presets, in this preferences file. */
    fun cameraPresets(context: Context) = CameraSettingsPresetStore(prefs(context))

    // ------------------------------------------------- RC Plus 自定义 / 肩键绑定 --

    private val RC_BINDING_PREFIX = key("RcBinding.")

    /** 读取某物理键的绑定动作；未自定义时返回出厂默认。 */
    fun rcBinding(context: Context, key: RcBindableKey): RcBindingAction {
        val raw = prefs(context).getString(RC_BINDING_PREFIX + key.name, null)
        val stored = RcBindingAction.fromRaw(raw)
        return if (raw == null) RcBindableKey.defaults[key] ?: RcBindingAction.NONE else stored
    }

    fun setRcBinding(context: Context, key: RcBindableKey, action: RcBindingAction) {
        prefs(context).edit { putString(RC_BINDING_PREFIX + key.name, action.name) }
    }

    /** 恢复全部自定义 / 肩键为出厂默认绑定。 */
    fun resetRcBindings(context: Context) {
        prefs(context).edit {
            RcBindableKey.entries.forEach { remove(RC_BINDING_PREFIX + it.name) }
        }
    }

    // --------------------------------- 摇杆轴 → 云台通道映射（Pan / Tilt）--

    private val STICK_PAN_AXIS = key("stickPanAxis")
    private val STICK_TILT_AXIS = key("stickTiltAxis")
    private val STICK_PAN_INVERT = key("stickPanInvert")
    private val STICK_TILT_INVERT = key("stickTiltInvert")

    /** 出厂默认：Pan=左摇杆左右，Tilt=右摇杆上下。 */
    val defaultPanAxis: RcStickAxis = RcStickAxis.LEFT_X
    val defaultTiltAxis: RcStickAxis = RcStickAxis.RIGHT_Y

    fun stickPanAxis(context: Context): RcStickAxis =
        RcStickAxis.fromRaw(prefs(context).getString(STICK_PAN_AXIS, null), defaultPanAxis)

    fun stickTiltAxis(context: Context): RcStickAxis =
        RcStickAxis.fromRaw(prefs(context).getString(STICK_TILT_AXIS, null), defaultTiltAxis)

    fun setStickPanAxis(context: Context, axis: RcStickAxis) {
        prefs(context).edit { putString(STICK_PAN_AXIS, axis.name) }
    }

    fun setStickTiltAxis(context: Context, axis: RcStickAxis) {
        prefs(context).edit { putString(STICK_TILT_AXIS, axis.name) }
    }

    fun stickPanInverted(context: Context): Boolean =
        prefs(context).getBoolean(STICK_PAN_INVERT, false)

    fun stickTiltInverted(context: Context): Boolean =
        prefs(context).getBoolean(STICK_TILT_INVERT, false)

    fun setStickPanInverted(context: Context, inverted: Boolean) {
        prefs(context).edit { putBoolean(STICK_PAN_INVERT, inverted) }
    }

    fun setStickTiltInverted(context: Context, inverted: Boolean) {
        prefs(context).edit { putBoolean(STICK_TILT_INVERT, inverted) }
    }

    /** 摇杆轴映射恢复出厂默认（轴归属 + 反转）。 */
    fun resetStickMapping(context: Context) {
        prefs(context).edit {
            remove(STICK_PAN_AXIS); remove(STICK_TILT_AXIS)
            remove(STICK_PAN_INVERT); remove(STICK_TILT_INVERT)
        }
    }

    // --------------------------------- 出厂关闭右下虚拟云台摇杆（RC Plus 用物理摇杆）--

    private val VIRTUAL_STICK_HIDDEN = key("virtualStickHidden")

    /** 一次性迁移：把 live / clean 布局里的虚拟摇杆关掉；之后尊重用户在 HUD 编辑里的选择。 */
    fun hideVirtualStickOnce(context: Context) {
        if (prefs(context).getBoolean(VIRTUAL_STICK_HIDDEN, false)) return
        setDispLive(context, dispLive(context).copy(gimbalStick = false))
        setDispClean(context, dispClean(context).copy(gimbalStick = false))
        prefs(context).edit { putBoolean(VIRTUAL_STICK_HIDDEN, true) }
    }

    // ------------------------- 清屏态默认隐藏右上设置 / 媒体按钮 -------------------------

    private val CLEAN_RAIL_HIDDEN = key("cleanRailHidden")

    /** 一次性迁移：清屏布局里关掉媒体与设置按钮；之后尊重用户在 HUD 编辑里的选择。 */
    fun hideCleanRailOnce(context: Context) {
        if (prefs(context).getBoolean(CLEAN_RAIL_HIDDEN, false)) return
        setDispClean(
            context,
            dispClean(context).copy(railMedia = false, railSettings = false),
        )
        prefs(context).edit { putBoolean(CLEAN_RAIL_HIDDEN, true) }
    }
}
