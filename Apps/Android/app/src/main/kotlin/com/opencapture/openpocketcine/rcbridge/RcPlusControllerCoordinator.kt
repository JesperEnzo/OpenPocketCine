package com.opencapture.openpocketcine.rcbridge

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import com.opencapture.openpocketcine.AppModel
import com.opencapture.openpocketcine.OperatorPrefs

/**
 * RC Plus 读取层 → 桥接器的装配点（切法 1，最小闭环）。
 *
 * 两路读取：
 *  - **HID**（USB `2CA3:1501`，约 400Hz）：摇杆/波轮/五维/录制；
 *  - **协议流**（DJI 私有 `com.dji.protocol`，cmd 6/174）：本轮取 C2 → DISP 清屏；
 *    协议轴、ARM、三段开关、返航、暂停留待后续补。
 *
 * 线程：读取层回调统一 post 到主线程，会话层状态/命令都挂 Main 调度器。
 */
class RcPlusControllerCoordinator(
    private val context: Context,
    private val model: AppModel,
) {
    private val main = Handler(Looper.getMainLooper())
    private val bridge = RcPlusGamepadBridge(model, context)

    private var hidReader: RcPlusReader? = null
    private var protocolReader: RcProtocolClient? = null
    private var lastButtonAt = mutableMapOf<String, Long>()

    /** 返回键回调：由 Activity 注入返回分发；不进相机会话。 */
    var onBack: (() -> Unit)? = null

    fun start() {
        if (hidReader == null) {
            hidReader = RcPlusHidReader(context).apply {
                onInput = { state -> main.post { bridge.submitState(state) } }
                onButton = { button -> main.post { dispatchButton(button) } }
                start()
            }
        }
        if (protocolReader == null) {
            protocolReader = RcProtocolClient(context).apply {
                onButton = { button -> main.post { dispatchButton(button) } }
                start()
            }
        }
    }

    fun stop() {
        hidReader?.stop()
        hidReader = null
        protocolReader?.stop()
        protocolReader = null
        lastButtonAt.clear()
        onBack = null
        main.post { bridge.releaseStick() }
    }

    /** 按键去重：同一动作在去重窗口内只发一次。 */
    private fun dispatchButton(button: RcPlusButton) {
        // 返回键是纯 UI 导航，直接回调 Activity，不走会话动作。
        if (button == RcPlusButton.BACK) {
            onBack?.invoke()
            return
        }
        val now = SystemClock.uptimeMillis()
        val last = lastButtonAt[button.name] ?: 0L
        if (now - last < BUTTON_DEBOUNCE_MS) return
        lastButtonAt[button.name] = now
        // 可绑定的自定义 / 肩键：按用户在设置里的绑定执行；其余固定映射键走桥接默认通路。
        button.bindableKey?.let { key ->
            bridge.dispatchAction(OperatorPrefs.rcBinding(context, key))
            return
        }
        bridge.press(button)
    }

    /**
     * 肩键（L1…R3 = F1…F6）由 Activity 的 `KeyEvent` 直接派发，不走 HID / 协议流。
     * 只在按下边沿（非重复）响应；识别到对应肩键即消费，返回 true。
     */
    fun dispatchKey(keyCode: Int, repeat: Boolean): Boolean {
        val key = RcBindableKey.byKeyCode[keyCode] ?: return false
        if (repeat) return true
        val now = SystemClock.uptimeMillis()
        val last = lastButtonAt[key.name] ?: 0L
        if (now - last < BUTTON_DEBOUNCE_MS) return true
        lastButtonAt[key.name] = now
        bridge.dispatchAction(OperatorPrefs.rcBinding(context, key))
        return true
    }

    /**
     * 读取层接口：真实实现从 edgetx_apk 移植。
     *
     *  - [onInput]  每帧摇杆/波轮归一化状态（建议 400Hz）
     *  - [onButton] 按键按下边沿（非连发）
     */
    interface RcPlusReader {
        var onInput: ((RcPlusInputState) -> Unit)?
        var onButton: ((RcPlusButton) -> Unit)?
        fun start()
        fun stop()
    }

    private companion object {
        const val BUTTON_DEBOUNCE_MS = 120L
    }
}
