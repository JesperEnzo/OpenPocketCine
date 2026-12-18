package com.opencapture.openpocketcine.rcbridge

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.content.pm.ApplicationInfo
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.Message
import android.os.Messenger
import android.util.Log
import java.util.Locale

/**
 * 主进程侧协议流按键客户端：绑定 [RcProtocolService] 的四个 DJI 命名进程，接收位域报文并解码
 * 出按键边沿，实现 [RcPlusControllerCoordinator.RcPlusReader]。
 *
 * 本轮只接 **C2（bit19）→ DISP 清屏**；协议摇杆/波轮不上送，轴仍由 HID 读取。
 *
 * ## 进程仲裁
 * 协议库只在一个 DJI 命名进程上应答，哪个无文档说明。先按预装情况选首选进程（照搬参考 reader
 * 规则），6 秒无包再绑其余三个；按键字段取"发生过变化"的进程，首个出包者先占位。
 *
 * ## 位域边沿
 * 首包为基线不算按下；只在上边沿触发动作。C2 = bit19（[RcProtocolService.BIT_C2]）。
 */
class RcProtocolClient(private val context: Context) :
    RcPlusControllerCoordinator.RcPlusReader {

    override var onInput: ((RcPlusInputState) -> Unit)? = null
    override var onButton: ((RcPlusButton) -> Unit)? = null

    private val appContext = context.applicationContext ?: context
    private val mainHandler = Handler(Looper.getMainLooper())
    private var bound = false
    private val connections = mutableSetOf<ServiceConnection>()
    private val startedServices = mutableSetOf<String>()

    private var preferred: String? = null
    private var buttonWinner: String? = null
    private var preferredFieldAlive = false
    private var lastBits = 0
    private var bitsKnown = false
    private var sawPacket = false
    private var fallbackPosted = false

    override fun start() {
        if (bound) return
        preferred = processOf(installedService())
        bind(serviceFor(preferred))
        if (!fallbackPosted) {
            fallbackPosted = true
            mainHandler.postDelayed({
                if (sawPacket) return@postDelayed
                for (service in SERVICES) {
                    if (service.simpleName != serviceFor(preferred)?.simpleName) bind(service)
                }
            }, FALLBACK_MS)
        }
    }

    override fun stop() {
        mainHandler.removeCallbacksAndMessages(null)
        fallbackPosted = false
        sawPacket = false
        buttonWinner = null
        preferredFieldAlive = false
        bitsKnown = false
        lastBits = 0
        for (connection in connections) {
            try {
                appContext.unbindService(connection)
            } catch (_: Throwable) {
                // 已解绑
            }
        }
        connections.clear()
        startedServices.clear()
        bound = false
        onButton = null
        onInput = null
    }

    // ------------------------------------------------------------ 绑定与仲裁 --

    private fun bind(service: Class<*>) {
        val name = service.simpleName
        if (startedServices.contains(name)) return
        val intent = Intent(appContext, service)
        intent.putExtra(RcProtocolService.EXTRA_SINK, sink)
        val connection = object : ServiceConnection {
            override fun onServiceConnected(component: ComponentName, binder: IBinder) {
                Log.i(TAG, "rc protocol: connected to ${component.flattenToShortString()}")
            }
            override fun onServiceDisconnected(component: ComponentName) {
                Log.i(TAG, "rc protocol: lost ${component.flattenToShortString()}")
                bound = false
            }
        }
        try {
            val ok = try {
                appContext.bindService(intent, connection,
                    Context.BIND_AUTO_CREATE or Context.BIND_IMPORTANT)
            } catch (_: SecurityException) {
                appContext.bindService(intent, connection, Context.BIND_AUTO_CREATE)
            }
            if (ok) {
                bound = true
                connections.add(connection)
                startedServices.add(name)
                Log.i(TAG, "rc protocol: attached $name")
            } else {
                Log.w(TAG, "rc protocol: $name refused binding")
            }
        } catch (t: Throwable) {
            Log.w(TAG, "rc protocol: could not bind $name - ${describe(t)}")
        }
    }

    private val messageHandler = object : Handler(Looper.getMainLooper()) {
        override fun handleMessage(message: Message) {
            if (message.what != RcProtocolService.MSG_BUTTONS) return
            val data: Bundle? = message.data
            val process = data?.getString(RcProtocolService.KEY_PROCESS)
            val initial = data?.getBoolean(RcProtocolService.KEY_INITIAL, false) ?: false
            val bits = message.arg1
            if (!acceptButtonSource(process, initial)) return
            sawPacket = true

            if (!bitsKnown) {
                bitsKnown = true
                lastBits = bits
                Log.i(TAG, "rc protocol: client baseline bits=0x${bits.toString(16)} process=$process")
                return
            }
            val pressed = bits and lastBits.inv()
            lastBits = bits
            val c1Hit = (pressed and RcProtocolService.BIT_C1) != 0
            val c2Hit = (pressed and RcProtocolService.BIT_C2) != 0
            val c3Hit = (pressed and RcProtocolService.BIT_C3) != 0
            val fullPress = (pressed and RcProtocolService.BIT_FULL_PRESS) != 0
            // 半按边沿：新出现 bit7 且此刻不在全按段（直按到底跳过中间态时不误触发 AF）。
            val halfHit = (pressed and RcProtocolService.BIT_HALF_PRESS) != 0 &&
                (bits and RcProtocolService.BIT_FULL_PRESS) == 0
            Log.i(TAG, "rc protocol: client bits=0x${bits.toString(16)} pressed=0x${pressed.toString(16)} c1Hit=$c1Hit c2Hit=$c2Hit c3Hit=$c3Hit fullPress=$fullPress halfHit=$halfHit")
            if (c1Hit) {
                onButton?.invoke(RcPlusButton.C1)
            }
            if (c2Hit) {
                onButton?.invoke(RcPlusButton.DISP)
            }
            if (c3Hit) {
                onButton?.invoke(RcPlusButton.C3)
            }
            if (halfHit) {
                onButton?.invoke(RcPlusButton.AF_HALF)
            }
        }
    }

    /** 回传给主进程的 Messenger，绑定到上面的接收 Handler。 */
    private val sink = Messenger(messageHandler)

    /**
     * 按键字段赢家：首选进程字段一旦移动就归它；否则字段发生过移动的另一进程接管。
     * 首包（initial）只是占位，不算移动。
     */
    private fun acceptButtonSource(process: String?, initial: Boolean): Boolean {
        if (process == null) return false
        if (process == preferred && !initial) preferredFieldAlive = true

        val winner = buttonWinner
        val next: String? = when {
            process == preferred -> {
                if (preferredFieldAlive || winner == null) process else winner
            }
            preferredFieldAlive -> winner
            !initial && (winner == null || winner == preferred) -> process
            else -> winner
        }
        if (process != next) return false
        if (process != winner) {
            buttonWinner = process
            bitsKnown = false // 新来源首包作为基线
            Log.i(TAG, "rc protocol: button field from $process")
        }
        return true
    }

    // ------------------------------------------------------------ 进程选择 --

    private fun installedService(): Class<*> {
        val industry = isPreinstalled("com.dji.industry.pilot")
        val agrasX = isPreinstalled("com.dji.agrasx")
        val consumer = isPreinstalled("dji.go.v5")
        val agras = isPreinstalled("com.dji.agras")
        val device = Build.DEVICE?.lowercase(Locale.ROOT).orEmpty()

        val choice = when {
            industry -> RcProtocolServiceIndustryPilot::class.java
            agrasX -> RcProtocolServiceAgrasX::class.java
            !device.contains("rm510") && (!consumer || agras) -> RcProtocolServiceAgras::class.java
            else -> RcProtocolServiceFly::class.java
        }
        Log.i(TAG, "rc protocol: consumer=$consumer agras=$agras agrasx=$agrasX industry=$industry" +
            "; preferred=${processOf(choice)}")
        return choice
    }

    private fun isPreinstalled(pkg: String): Boolean {
        return try {
            val flags = appContext.packageManager.getApplicationInfo(pkg, 0).flags
            (flags and (ApplicationInfo.FLAG_SYSTEM or ApplicationInfo.FLAG_UPDATED_SYSTEM_APP)) != 0
        } catch (_: Throwable) {
            false
        }
    }

    private fun serviceFor(process: String?): Class<*> = when (process) {
        "com.dji.agras" -> RcProtocolServiceAgras::class.java
        "com.dji.agrasx" -> RcProtocolServiceAgrasX::class.java
        "com.dji.industry.pilot" -> RcProtocolServiceIndustryPilot::class.java
        else -> RcProtocolServiceFly::class.java
    }

    private fun processOf(service: Class<*>): String = when (service) {
        RcProtocolServiceAgras::class.java -> "com.dji.agras"
        RcProtocolServiceAgrasX::class.java -> "com.dji.agrasx"
        RcProtocolServiceIndustryPilot::class.java -> "com.dji.industry.pilot"
        else -> "dji.go.v5"
    }

    private val SERVICES = arrayOf(
        RcProtocolServiceFly::class.java,
        RcProtocolServiceAgras::class.java,
        RcProtocolServiceAgrasX::class.java,
        RcProtocolServiceIndustryPilot::class.java,
    )

    private fun describe(t: Throwable): String =
        t.javaClass.simpleName + (t.message?.let { ": $it" } ?: "")

    private companion object {
        const val TAG = "OpenPocketCine"
        const val FALLBACK_MS = 6000L
    }
}
