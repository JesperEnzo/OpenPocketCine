package com.opencapture.openpocketcine.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.opencapture.monitorui.MonitorDesign
import com.opencapture.openpocketcine.AppModel
import com.opencapture.openpocketcine.LiveType
import com.opencapture.openpocketcine.OperatorPrefs
import com.opencapture.openpocketcine.panelGlass
import com.opencapture.openpocketcine.rcbridge.RcBindableKey
import com.opencapture.openpocketcine.rcbridge.RcBindingAction
import com.opencapture.openpocketcine.rcbridge.RcStickAxis

/**
 * RC Plus 自定义键（C1/C3）与六个肩键（L1…R3）的自由绑定面板。
 *
 * 绑定持久化在 [OperatorPrefs]；选择动作后由桥接层 [com.opencapture.openpocketcine.rcbridge.RcPlusGamepadBridge]
 * 按绑定执行。固定映射（摇杆、变焦波轮、五维、拍照 / 录像、半按 AF、C2 清屏、返回）不在此列。
 */
@Composable
fun RcBindingPanel(model: AppModel, onClose: () -> Unit) {
    val context = LocalContext.current
    var refreshTick by remember { mutableIntStateOf(0) }
    var selectedKey by remember { mutableStateOf<RcBindableKey?>(null) }
    var stickTarget by remember { mutableStateOf<StickTarget?>(null) }

    Box(
        Modifier
            .fillMaxSize()
            .background(MonitorDesign.background.copy(alpha = 0.72f)),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            Modifier
                .fillMaxWidth(0.92f)
                .fillMaxHeight(0.86f)
                .panelGlass(RoundedCornerShape(MonitorDesign.CORNER_RADIUS_DP.dp))
                .padding(16.dp),
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(
                    "遥控器按键绑定",
                    style = LiveType.display(18f),
                    color = MonitorDesign.text,
                )
                PanelCloseButton(onClick = onClose)
            }
            Spacer(Modifier.height(6.dp))
            Text(
                "上方把两个摇杆轴分配给云台横移 / 俯仰并可反转方向；下方为 C1、C2、C3 与 L1…R3 选择按下功能。",
                style = LiveType.text(13f),
                color = MonitorDesign.muted,
            )
            Spacer(Modifier.height(12.dp))

            Column(
                Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                // ---- 云台摇杆映射（Pan / Tilt）----
                Text(
                    "云台摇杆映射",
                    style = LiveType.text(13f),
                    color = MonitorDesign.muted,
                )
                StickTarget.entries.forEach { target ->
                    @Suppress("UNUSED_EXPRESSION") refreshTick
                    StickMappingRow(
                        target = target,
                        axis = if (target == StickTarget.PAN)
                            OperatorPrefs.stickPanAxis(context) else OperatorPrefs.stickTiltAxis(context),
                        inverted = if (target == StickTarget.PAN)
                            OperatorPrefs.stickPanInverted(context) else OperatorPrefs.stickTiltInverted(context),
                        onPickAxis = { stickTarget = target },
                        onToggleInvert = {
                            if (target == StickTarget.PAN) {
                                OperatorPrefs.setStickPanInverted(context, !OperatorPrefs.stickPanInverted(context))
                            } else {
                                OperatorPrefs.setStickTiltInverted(context, !OperatorPrefs.stickTiltInverted(context))
                            }
                            refreshTick++
                        },
                    )
                }

                Spacer(Modifier.height(4.dp))
                Text(
                    "按键绑定",
                    style = LiveType.text(13f),
                    color = MonitorDesign.muted,
                )
                RcBindableKey.entries.forEach { key ->
                    @Suppress("UNUSED_EXPRESSION") refreshTick
                    val action = OperatorPrefs.rcBinding(context, key)
                    BindingRow(
                        key = key,
                        action = action,
                        onClick = { selectedKey = key },
                    )
                }
            }

            Spacer(Modifier.height(8.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                Text(
                    "恢复出厂默认",
                    style = LiveType.text(14f),
                    color = MonitorDesign.accent,
                    modifier = Modifier
                        .settingsClickable(Role.Button) {
                            OperatorPrefs.resetRcBindings(context)
                            OperatorPrefs.resetStickMapping(context)
                            refreshTick++
                        }
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                )
            }
        }
    }

    selectedKey?.let { key ->
        ActionChooser(
            key = key,
            onPick = { action ->
                OperatorPrefs.setRcBinding(context, key, action)
                selectedKey = null
                refreshTick++
            },
            onDismiss = { selectedKey = null },
        )
    }

    stickTarget?.let { target ->
        val current = if (target == StickTarget.PAN)
            OperatorPrefs.stickPanAxis(context) else OperatorPrefs.stickTiltAxis(context)
        val reserved = if (target == StickTarget.PAN)
            OperatorPrefs.stickTiltAxis(context) else OperatorPrefs.stickPanAxis(context)
        StickAxisChooser(
            target = target,
            current = current,
            reserved = reserved,
            onPick = { axis ->
                if (target == StickTarget.PAN) OperatorPrefs.setStickPanAxis(context, axis)
                else OperatorPrefs.setStickTiltAxis(context, axis)
                stickTarget = null
                refreshTick++
            },
            onDismiss = { stickTarget = null },
        )
    }
}

@Composable
private fun BindingRow(key: RcBindableKey, action: RcBindingAction, onClick: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .panelGlass(RoundedCornerShape(MonitorDesign.CORNER_RADIUS_DP.dp))
            .settingsClickable(Role.Button, onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            Text(key.label, style = LiveType.display(15f), color = MonitorDesign.text)
            Text(
                key.channelLabel(),
                style = LiveType.text(12f),
                color = MonitorDesign.muted,
            )
        }
        Text(action.label, style = LiveType.text(15f), color = MonitorDesign.accent)
    }
}

@Composable
private fun ActionChooser(
    key: RcBindableKey,
    onPick: (RcBindingAction) -> Unit,
    onDismiss: () -> Unit,
) {
    Box(
        Modifier
            .fillMaxSize()
            .background(MonitorDesign.background.copy(alpha = 0.5f))
            .settingsClickable(Role.Button, onClick = onDismiss),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            Modifier
                .width(300.dp)
                .fillMaxHeight(0.7f)
                .panelGlass(RoundedCornerShape(MonitorDesign.CORNER_RADIUS_DP.dp))
                .padding(16.dp),
        ) {
            Text(key.label, style = LiveType.display(16f), color = MonitorDesign.text)
            Spacer(Modifier.height(12.dp))
            Column(
                Modifier
                    .fillMaxHeight()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                RcBindingAction.entries.forEach { action ->
                    Text(
                        action.label,
                        style = LiveType.text(15f),
                        color = if (action == RcBindingAction.NONE) MonitorDesign.muted else MonitorDesign.text,
                        modifier = Modifier
                            .fillMaxWidth()
                            .settingsClickable(Role.Button) { onPick(action) }
                            .padding(horizontal = 8.dp, vertical = 10.dp),
                    )
                }
            }
        }
    }
}

private fun RcBindableKey.channelLabel(): String = when (this) {
    RcBindableKey.C1, RcBindableKey.C2, RcBindableKey.C3 -> "DJI 协议流自定义键"
    else -> "肩键（标准按键）"
}

/** 可自由绑定摇杆轴的云台目标通道（Roll 第三轴未接通，不在此列）。 */
private enum class StickTarget(val title: String) {
    PAN("横移 Pan"),
    TILT("俯仰 Tilt"),
}

@Composable
private fun StickMappingRow(
    target: StickTarget,
    axis: RcStickAxis,
    inverted: Boolean,
    onPickAxis: () -> Unit,
    onToggleInvert: () -> Unit,
) {
    Row(
        Modifier
            .fillMaxWidth()
            .panelGlass(RoundedCornerShape(MonitorDesign.CORNER_RADIUS_DP.dp))
            .settingsClickable(Role.Button, onClick = onPickAxis)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            Text(target.title, style = LiveType.display(15f), color = MonitorDesign.text)
            Text(axis.label, style = LiveType.text(12f), color = MonitorDesign.muted)
        }
        Text(
            if (inverted) "反转：开" else "反转：关",
            style = LiveType.text(13f),
            color = if (inverted) MonitorDesign.accent else MonitorDesign.muted,
            modifier = Modifier
                .settingsClickable(Role.Button, onClick = onToggleInvert)
                .padding(horizontal = 8.dp, vertical = 6.dp),
        )
    }
}

@Composable
private fun StickAxisChooser(
    target: StickTarget,
    current: RcStickAxis,
    reserved: RcStickAxis,
    onPick: (RcStickAxis) -> Unit,
    onDismiss: () -> Unit,
) {
    Box(
        Modifier
            .fillMaxSize()
            .background(MonitorDesign.background.copy(alpha = 0.5f))
            .settingsClickable(Role.Button, onClick = onDismiss),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            Modifier
                .width(300.dp)
                .fillMaxHeight(0.7f)
                .panelGlass(RoundedCornerShape(MonitorDesign.CORNER_RADIUS_DP.dp))
                .padding(16.dp),
        ) {
            Text(target.title, style = LiveType.display(16f), color = MonitorDesign.text)
            Spacer(Modifier.height(12.dp))
            Column(
                Modifier
                    .fillMaxHeight()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                RcStickAxis.entries.forEach { axis ->
                    val locked = axis == reserved
                    Text(
                        axis.label,
                        style = LiveType.text(15f),
                        color = when {
                            locked -> MonitorDesign.muted
                            axis == current -> MonitorDesign.accent
                            else -> MonitorDesign.text
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .settingsClickable(Role.Button, enabled = !locked) { onPick(axis) }
                            .padding(horizontal = 8.dp, vertical = 10.dp),
                    )
                }
            }
        }
    }
}
