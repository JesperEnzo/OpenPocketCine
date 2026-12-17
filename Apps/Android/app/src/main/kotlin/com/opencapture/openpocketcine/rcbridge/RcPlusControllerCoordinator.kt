package com.opencapture.openpocketcine.rcbridge

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import com.opencapture.openpocketcine.AppModel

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
    private val bridge = RcPlusGamepadBridge(model)

    private var hidReader: RcPlusReader? = null
    private var protocolReader: RcProtocolClient? = null
    private var lastButtonAt = mutableMapOf<RcPlusButton, Long>()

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
        val last = lastButtonAt[button] ?: 0L
        if (now - last < BUTTON_DEBOUNCE_MS) return
        lastButtonAt[button] = now
        bridge.press(button)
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
