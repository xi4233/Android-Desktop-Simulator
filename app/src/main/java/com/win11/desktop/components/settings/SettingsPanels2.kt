package com.win11.desktop.components.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.win11.desktop.data.EmulatorSettings
import kotlinx.coroutines.launch

@Composable
fun AudioSettingsPanel(settings: EmulatorSettings) {
    val scope = rememberCoroutineScope()
    val enableAudio by settings.enableAudio.collectAsState(initial = true)
    val outputDevice by settings.outputDevice.collectAsState(initial = 0)
    val volume by settings.volume.collectAsState(initial = 80)
    val enableMicrophone by settings.enableMicrophone.collectAsState(initial = false)
    val micDevice by settings.micDevice.collectAsState(initial = 0)
    val micGain by settings.micGain.collectAsState(initial = 0)
    val audioLatencyMode by settings.audioLatencyMode.collectAsState(initial = 0)

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(end = 24.dp)) {
        SettingSectionHeader("音频输出")
        SettingSwitchRow("启用音频", "总控虚拟声卡设备", enableAudio, { scope.launch { settings.setEnableAudio(it) } })
        SettingDropdownRow("输出设备", "调用Windows音频会话", listOf("默认扬声器", "指定设备"), outputDevice, { scope.launch { settings.setOutputDevice(it) } }, enabled = enableAudio)
        SettingSliderRow("音量", "控制模拟器主音量混音器", volume, { scope.launch { settings.setVolume(it) } }, 0..100, 5, " %", enabled = enableAudio)

        SettingSectionHeader("麦克风")
        SettingSwitchRow("启用麦克风", "允许模拟器访问宿主麦克风或虚拟音频线", enableMicrophone, { scope.launch { settings.setEnableMicrophone(it) } })
        SettingDropdownRow("麦克风设备", "选择音频输入源", listOf("默认麦克风", "立体声混音", "虚拟音频设备"), micDevice, { scope.launch { settings.setMicDevice(it) } }, enabled = enableMicrophone)
        SettingSliderRow("麦克风增益", "调整麦克风输入增益", micGain, { scope.launch { settings.setMicGain(it) } }, 0..20, 1, " dB", enabled = enableMicrophone)

        SettingSectionHeader("高级")
        SettingDropdownRow("音频延迟模式", "影响音频缓冲区大小", listOf("低延迟", "兼容性优先"), audioLatencyMode, { scope.launch { settings.setAudioLatencyMode(it) } }, enabled = enableAudio)
    }
}

@Composable
fun AboutSettingsPanel(settings: EmulatorSettings) {
    val scope = rememberCoroutineScope()
    val updateChannel by settings.updateChannel.collectAsState(initial = 0)
    val autoDownloadUpdate by settings.autoDownloadUpdate.collectAsState(initial = false)
    var showResetDialog by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(end = 24.dp)) {
        SettingSectionHeader("版本信息")
        SettingReadOnlyRow("版本号", "当前安装版本", "1.0.0.1")
        SettingReadOnlyRow("模拟器内核版本", "Android系统内核", "Android 12.0.0_r1")

        SettingSectionHeader("更新")
        SettingButtonRow("检测更新", "立即向更新服务器发起请求", "检查", { })
        SettingDropdownRow("更新通道", "选择接收更新的版本类型", listOf("稳定版", "Beta版", "开发版"), updateChannel, { scope.launch { settings.setUpdateChannel(it) } })
        SettingSwitchRow("自动下载更新", "后台静默下载增量包", autoDownloadUpdate, { scope.launch { settings.setAutoDownloadUpdate(it) } })

        SettingSectionHeader("诊断")
        SettingButtonRow("模拟器日志导出", "将logcat和模拟器日志打包保存", "导出日志", { })

        SettingSectionHeader("其他")
        SettingButtonRow("官网", "访问官方网站", "打开", { })
        SettingButtonRow("开源许可", "展示第三方依赖库许可证", "查看", { })
        SettingButtonRow("恢复默认设置", "重置所有设置项为出厂值", "恢复", { showResetDialog = true }, isDestructive = true)
    }

    if (showResetDialog) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { androidx.compose.material3.Text("确认恢复默认设置") },
            text = { androidx.compose.material3.Text("此操作将重置所有设置项为出厂值，不可恢复。确定继续吗？") },
            confirmButton = {
                androidx.compose.material3.TextButton(
                    onClick = {
                        scope.launch { settings.resetAll() }
                        showResetDialog = false
                    }
                ) { androidx.compose.material3.Text("确定", color = androidx.compose.ui.graphics.Color(0xFFC42B1C)) }
            },
            dismissButton = {
                androidx.compose.material3.TextButton(onClick = { showResetDialog = false }) { androidx.compose.material3.Text("取消") }
            }
        )
    }
}
