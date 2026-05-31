package com.win11.desktop.components.settings

import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.win11.desktop.components.*
import com.win11.desktop.data.EmulatorSettings
import com.win11.desktop.data.SettingsDataStore
import com.win11.desktop.data.WallpaperType
import com.win11.desktop.ui.theme.DefaultWallpaperStart
import com.win11.desktop.ui.theme.DefaultWallpaperEnd
import com.win11.desktop.ui.theme.SolidDarkGreen
import com.win11.desktop.ui.theme.SolidDarkPurple
import com.win11.desktop.ui.theme.SolidDarkRed
import com.win11.desktop.ui.theme.SolidDeepBlue
import com.win11.desktop.ui.theme.SolidLightGray
import com.win11.desktop.wallpaper.WallpaperManager
import kotlinx.coroutines.launch

@Composable
fun SystemSettingsPanel(settings: EmulatorSettings) {
    val scope = rememberCoroutineScope()
    val emulatorName by settings.emulatorName.collectAsState(initial = "Android Emulator")
    val autoCheckUpdate by settings.autoCheckUpdate.collectAsState(initial = true)
    val allowBackgroundRun by settings.allowBackgroundRun.collectAsState(initial = false)
    val startFullscreen by settings.startFullscreen.collectAsState(initial = false)
    val systemLanguage by settings.systemLanguage.collectAsState(initial = 0)
    val logLevel by settings.logLevel.collectAsState(initial = 2)
    val autoSendCrashReport by settings.autoSendCrashReport.collectAsState(initial = false)

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(end = 24.dp)) {
        SettingSectionHeader("系统")
        SettingTextInputRow("模拟器名称", "影响adb devices显示的名称", emulatorName, { scope.launch { settings.setEmulatorName(it) } })
        SettingSwitchRow("启动时自动检查更新", "控制向更新服务器发起请求", autoCheckUpdate, { scope.launch { settings.setAutoCheckUpdate(it) } })
        SettingSwitchRow("允许后台运行", "关闭窗口时最小化到系统托盘而非退出", allowBackgroundRun, { scope.launch { settings.setAllowBackgroundRun(it) } })
        SettingSwitchRow("启动时直接进入全屏模式", "控制启动时是否最大化并隐藏标题栏", startFullscreen, { scope.launch { settings.setStartFullscreen(it) } })
        SettingDropdownRow("系统语言", "影响模拟器内部Localization", listOf("跟随Windows", "简体中文", "English"), systemLanguage, { scope.launch { settings.setSystemLanguage(it) } })
        SettingDropdownRow("日志级别", "控制logcat输出详细程度", listOf("错误", "警告", "信息", "调试"), logLevel, { scope.launch { settings.setLogLevel(it) } })
        SettingSwitchRow("崩溃报告自动发送", "开启后会将crash dump上传至开发者服务器", autoSendCrashReport, { scope.launch { settings.setAutoSendCrashReport(it) } })
    }
}

@Composable
fun DisplaySettingsPanel(settings: EmulatorSettings) {
    val scope = rememberCoroutineScope()
    val resolution by settings.resolution.collectAsState(initial = 2)
    val customWidth by settings.customWidth.collectAsState(initial = 1280)
    val customHeight by settings.customHeight.collectAsState(initial = 720)
    val dpi by settings.dpi.collectAsState(initial = 320)
    val renderEngine by settings.renderEngine.collectAsState(initial = 1)
    val frameRateLimit by settings.frameRateLimit.collectAsState(initial = 1)
    val windowMode by settings.windowMode.collectAsState(initial = 0)
    val autoScaleHighDpi by settings.autoScaleHighDpi.collectAsState(initial = true)
    val showTouchPosition by settings.showTouchPosition.collectAsState(initial = false)
    val screenCornerRadius by settings.screenCornerRadius.collectAsState(initial = 0)

    val dpiScale = if (autoScaleHighDpi) (dpi.toFloat() / 320f).coerceIn(0.5f, 2.0f) else 1f
    val resScale = 1920f / when (resolution) { 0 -> customWidth; 1 -> 1280; 2 -> 1920; 3 -> 2560; else -> 1920 }.toFloat()
    val totalScale = dpiScale * resScale
    val previewIconSize = (18f * totalScale).dp
    val previewCornerRadius = screenCornerRadius.dp
    val previewFontSize = (6f * totalScale).coerceIn(3f, 14f)
    val previewDensity = LocalDensity.current
    val previewPixelSize = with(previewDensity) { (2f * resScale).coerceIn(0f, 12f).dp.toPx() }

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(end = 24.dp)) {

        SettingSectionHeader("实时预览")
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
                .clip(RoundedCornerShape(previewCornerRadius))
                .background(
                    Brush.verticalGradient(
                        colors = listOf(DefaultWallpaperStart, DefaultWallpaperEnd)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy((4f * totalScale).dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy((1f * totalScale).dp)
                ) {
                    ComputerIcon(modifier = Modifier.size(previewIconSize))
                    Text("此电脑", color = Color.White, fontSize = previewFontSize.sp, fontWeight = FontWeight.Medium, textAlign = TextAlign.Center)
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy((1f * totalScale).dp)
                ) {
                    RecycleBinIcon(modifier = Modifier.size(previewIconSize))
                    Text("回收站", color = Color.White, fontSize = previewFontSize.sp, fontWeight = FontWeight.Medium, textAlign = TextAlign.Center)
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy((1f * totalScale).dp)
                ) {
                    XigeIcon(modifier = Modifier.size(previewIconSize))
                    Text("xige", color = Color.White, fontSize = previewFontSize.sp, fontWeight = FontWeight.Medium, textAlign = TextAlign.Center)
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy((1f * totalScale).dp)
                ) {
                    XiMusicIcon(modifier = Modifier.size(previewIconSize))
                    Text("xi音乐", color = Color.White, fontSize = previewFontSize.sp, fontWeight = FontWeight.Medium, textAlign = TextAlign.Center)
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy((1f * totalScale).dp)
                ) {
                    XiOfficeIcon(modifier = Modifier.size(previewIconSize))
                    Text("xi office", color = Color.White, fontSize = previewFontSize.sp, fontWeight = FontWeight.Medium, textAlign = TextAlign.Center)
                }
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy((1f * totalScale).dp)
                ) {
                    SettingsGearIcon(modifier = Modifier.size(previewIconSize))
                    Text("设置", color = Color.White, fontSize = previewFontSize.sp, fontWeight = FontWeight.Medium, textAlign = TextAlign.Center)
                }
            }

            if (previewPixelSize > 1f) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height
                    val step = previewPixelSize
                    val gapWidth = (step * 0.12f).coerceIn(0.5f, 2f)
                    val gridColor = Color.Black.copy(alpha = 0.18f)
                    var x = step
                    while (x < w) {
                        drawRect(gridColor, Offset(x - gapWidth / 2f, 0f), Size(gapWidth, h))
                        x += step
                    }
                    var y = step
                    while (y < h) {
                        drawRect(gridColor, Offset(0f, y - gapWidth / 2f), Size(w, gapWidth))
                        y += step
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        val resLabel = when (resolution) {
            0 -> "${customWidth}x${customHeight}"
            1 -> "1280x720"
            2 -> "1920x1080"
            3 -> "2560x1440"
            else -> "1920x1080"
        }
        val winLabel = when (windowMode) {
            0 -> "无边框"
            1 -> "标题栏"
            2 -> "独占全屏"
            else -> "无边框"
        }
        Text(
            "预览: ${resLabel} | ${dpi}dpi | 圆角${screenCornerRadius}px | ${winLabel} | 缩放${String.format("%.2f", totalScale)}x",
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
            modifier = Modifier.padding(bottom = 8.dp)
        )

        SettingSectionHeader("分辨率与渲染")
        SettingDropdownRow("分辨率", "调用图形后端调整帧缓冲尺寸", listOf("自定义", "1280x720", "1920x1080", "2560x1440"), resolution, { scope.launch { settings.setResolution(it) } })
        if (resolution == 0) {
            SettingTextInputRow("自定义宽度", "范围：320-3840", customWidth.toString(), { v -> v.toIntOrNull()?.let { if (it in 320..3840) scope.launch { settings.setCustomWidth(it) } } }, placeholder = "320-3840")
            SettingTextInputRow("自定义高度", "范围：320-3840", customHeight.toString(), { v -> v.toIntOrNull()?.let { if (it in 320..3840) scope.launch { settings.setCustomHeight(it) } } }, placeholder = "320-3840")
        }
        SettingSliderRow("DPI", "影响Android系统显示屏密度，拖动滑块可在上方预览区实时查看效果", dpi, { scope.launch { settings.setDpi(it) } }, 120..640, 10, " dpi")
        SettingDropdownRow("渲染引擎", "切换图形后端", listOf("DirectX 12", "Vulkan", "OpenGL ES 3.0"), renderEngine, { scope.launch { settings.setRenderEngine(it) } })
        SettingDropdownRow("帧率限制", "控制垂直同步或渲染循环上限", listOf("30 FPS", "60 FPS", "90 FPS", "120 FPS", "无限制"), frameRateLimit, { scope.launch { settings.setFrameRateLimit(it) } })

        SettingSectionHeader("窗口")
        SettingDropdownRow("窗口模式", "选择模拟器窗口显示方式", listOf("无边框窗口", "带标题栏窗口", "独占全屏"), windowMode, { scope.launch { settings.setWindowMode(it) } })
        SettingSwitchRow("高DPI时自动缩放", "让模拟器适应Windows缩放比例", autoScaleHighDpi, { scope.launch { settings.setAutoScaleHighDpi(it) } })
        SettingSwitchRow("显示触摸位置", "在画面上显示白点圆点，用于演示或调试", showTouchPosition, { scope.launch { settings.setShowTouchPosition(it) } })
        SettingSliderRow("屏幕圆角半径", "仅对无边框模式生效，可在上方预览区实时查看效果", screenCornerRadius, { scope.launch { settings.setScreenCornerRadius(it) } }, 0..50, 1, " px")
    }
}

@Composable
fun PersonalizationSettingsPanel(settings: EmulatorSettings) {
    val context = LocalContext.current
    val wallpaperSettings = remember { SettingsDataStore(context) }
    val wallpaperManager = remember { WallpaperManager(context) }
    val scope = rememberCoroutineScope()

    var wallpaperType by remember { mutableStateOf(WallpaperType.BING) }
    var solidColorIndex by remember { mutableIntStateOf(0) }

    val solidColors = remember {
        listOf(
            SolidDeepBlue to "深蓝",
            SolidLightGray to "浅灰",
            SolidDarkGreen to "墨绿",
            SolidDarkPurple to "暗紫",
            SolidDarkRed to "暗红"
        )
    }

    LaunchedEffect(Unit) { wallpaperSettings.wallpaperType.collect { wallpaperType = it } }
    LaunchedEffect(Unit) { wallpaperSettings.solidColorIndex.collect { solidColorIndex = it } }

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(end = 24.dp)) {
        SettingSectionHeader("壁纸")
        SettingDropdownRow(
            "壁纸来源",
            "选择桌面壁纸的来源",
            listOf("Bing每日壁纸", "本地图片", "纯色"),
            when (wallpaperType) {
                WallpaperType.BING -> 0
                WallpaperType.LOCAL -> 1
                WallpaperType.SOLID -> 2
            },
            { index ->
                val type = when (index) {
                    0 -> WallpaperType.BING
                    1 -> WallpaperType.LOCAL
                    2 -> WallpaperType.SOLID
                    else -> WallpaperType.BING
                }
                scope.launch { wallpaperSettings.setWallpaperType(type) }
            }
        )

        if (wallpaperType == WallpaperType.BING) {
            SettingButtonRow("更新Bing壁纸", "立即获取今日Bing每日壁纸", "更新", {
                scope.launch {
                    wallpaperManager.forceUpdateBing()
                    Toast.makeText(context, "壁纸已更新", Toast.LENGTH_SHORT).show()
                }
            })
        }

        if (wallpaperType == WallpaperType.SOLID) {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                Text(
                    "纯色选择",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    solidColors.forEachIndexed { index, (color, name) ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .background(color, RoundedCornerShape(6.dp))
                                    .clickable(
                                        interactionSource = remember { MutableInteractionSource() },
                                        indication = null,
                                        onClick = {
                                            scope.launch {
                                                wallpaperSettings.setSolidColorIndex(index)
                                            }
                                        }
                                    )
                                    .then(
                                        if (solidColorIndex == index)
                                            Modifier.clip(RoundedCornerShape(6.dp))
                                                .background(Color.White.copy(alpha = 0.3f))
                                        else
                                            Modifier
                                    )
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                name,
                                fontSize = 10.sp,
                                color = if (solidColorIndex == index) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                            )
                        }
                    }
                }
            }
        }

        SettingSectionHeader("主题")
        val themeMode by settings.themeMode.collectAsState(initial = 0)
        val accentColor by settings.accentColor.collectAsState(initial = 0)
        SettingDropdownRow(
            "主题模式",
            "选择应用主题外观",
            listOf("跟随系统", "浅色模式", "深色模式"),
            themeMode,
            { scope.launch { settings.setThemeMode(it) } }
        )
        SettingDropdownRow(
            "强调色",
            "选择界面强调色",
            listOf("默认蓝", "紫色", "绿色", "橙色", "红色"),
            accentColor,
            { scope.launch { settings.setAccentColor(it) } }
        )
    }
}

@Composable
fun StorageSettingsPanel(settings: EmulatorSettings) {
    val scope = rememberCoroutineScope()
    val sharedFolderReadOnly by settings.sharedFolderReadOnly.collectAsState(initial = false)
    val clipboardMode by settings.clipboardMode.collectAsState(initial = 2)
    val dragDropAction by settings.dragDropAction.collectAsState(initial = 2)
    val internalStorageUsed by settings.internalStorageUsed.collectAsState(initial = "2.4 GB / 8 GB")
    val sdCardEnabled by settings.sdCardEnabled.collectAsState(initial = false)
    val sdCardSize by settings.sdCardSize.collectAsState(initial = 2048)

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(end = 24.dp)) {
        SettingSectionHeader("共享文件夹")
        SettingButtonRow("共享文件夹管理", "支持宿主机文件夹挂载到 /mnt/shared", "添加文件夹", { })
        SettingSwitchRow("共享文件夹只读模式", "对当前选中共享项生效", sharedFolderReadOnly, { scope.launch { settings.setSharedFolderReadOnly(it) } })

        SettingSectionHeader("剪贴板与拖放")
        SettingDropdownRow("剪贴板共享模式", "控制宿主机与模拟器之间的剪贴板方向", listOf("仅宿主机到模拟器", "仅模拟器到宿主机", "双向", "禁用"), clipboardMode, { scope.launch { settings.setClipboardMode(it) } })
        SettingDropdownRow("拖放文件时默认操作", "从Windows拖入文件时的默认行为", listOf("复制文件", "打开", "询问"), dragDropAction, { scope.launch { settings.setDragDropAction(it) } })

        SettingSectionHeader("存储管理")
        SettingReadOnlyRow("模拟器内部存储", "data分区用量", internalStorageUsed)
        SettingButtonRow("重置内部存储", "重置会清空用户数据，此操作不可恢复", "重置", { }, isDestructive = true)
        SettingSwitchRow("SD卡支持", "启用后会创建虚拟SD卡镜像", sdCardEnabled, { scope.launch { settings.setSdCardEnabled(it) } })
        SettingSliderRow("SD卡容量", "仅SD卡开启时可用", sdCardSize, { scope.launch { settings.setSdCardSize(it) } }, 128..65536, 512, " MB", enabled = sdCardEnabled)

        SettingSectionHeader("备份")
        SettingButtonRow("导入模拟器数据包", "选择.zip或.7z文件进行还原", "导入", { })
        SettingButtonRow("导出模拟器数据包", "将完整数据打包为备份文件", "导出", { })
    }
}

@Composable
fun NetworkSettingsPanel(settings: EmulatorSettings) {
    val scope = rememberCoroutineScope()
    val networkMode by settings.networkMode.collectAsState(initial = 0)
    val dnsServer by settings.dnsServer.collectAsState(initial = "自动获取")
    val simulateNetwork by settings.simulateNetwork.collectAsState(initial = false)
    val networkLatency by settings.networkLatency.collectAsState(initial = 0)
    val packetLossRate by settings.packetLossRate.collectAsState(initial = 0)
    val simulateGps by settings.simulateGps.collectAsState(initial = false)
    val gpsLatitude by settings.gpsLatitude.collectAsState(initial = 39.9042)
    val gpsLongitude by settings.gpsLongitude.collectAsState(initial = 116.4074)
    val enableProxy by settings.enableProxy.collectAsState(initial = false)
    val proxyAddress by settings.proxyAddress.collectAsState(initial = "")
    val proxyPort by settings.proxyPort.collectAsState(initial = "8080")
    val randomizeMacOnBoot by settings.randomizeMacOnBoot.collectAsState(initial = false)
    val usbNetworkSharing by settings.usbNetworkSharing.collectAsState(initial = false)

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(end = 24.dp)) {
        SettingSectionHeader("网络")
        SettingDropdownRow("网络模式", "修改虚拟网络适配器类型", listOf("NAT", "桥接", "仅主机"), networkMode, { scope.launch { settings.setNetworkMode(it) } })
        SettingTextInputRow("DNS服务器", "默认自动获取，可填如 8.8.8.8,1.1.1.1", dnsServer, { scope.launch { settings.setDnsServer(it) } }, placeholder = "8.8.8.8")

        SettingSectionHeader("弱网模拟")
        SettingSwitchRow("模拟延迟与丢包", "用于弱网测试", simulateNetwork, { scope.launch { settings.setSimulateNetwork(it) } })
        SettingSliderRow("网络延迟", "模拟网络延迟", networkLatency, { scope.launch { settings.setNetworkLatency(it) } }, 0..500, 10, " ms", enabled = simulateNetwork)
        SettingSliderRow("丢包率", "模拟网络丢包", packetLossRate, { scope.launch { settings.setPacketLossRate(it) } }, 0..30, 1, " %", enabled = simulateNetwork)

        SettingSectionHeader("GPS定位")
        SettingSwitchRow("模拟GPS位置", "通过adb模拟位置提供者", simulateGps, { scope.launch { settings.setSimulateGps(it) } })
        SettingTextInputRow("纬度", "GPS纬度坐标", String.format("%.4f", gpsLatitude), { v -> v.toDoubleOrNull()?.let { scope.launch { settings.setGpsLatitude(it) } } }, enabled = simulateGps, placeholder = "39.9042")
        SettingTextInputRow("经度", "GPS经度坐标", String.format("%.4f", gpsLongitude), { v -> v.toDoubleOrNull()?.let { scope.launch { settings.setGpsLongitude(it) } } }, enabled = simulateGps, placeholder = "116.4074")

        SettingSectionHeader("代理")
        SettingSwitchRow("启用代理", "支持HTTP/SOCKS5，用于模拟器内所有网络流量", enableProxy, { scope.launch { settings.setEnableProxy(it) } })
        SettingTextInputRow("代理地址", "HTTP或SOCKS5代理服务器地址", proxyAddress, { scope.launch { settings.setProxyAddress(it) } }, enabled = enableProxy, placeholder = "192.168.1.1")
        SettingTextInputRow("代理端口", "代理服务器端口", proxyPort, { scope.launch { settings.setProxyPort(it) } }, enabled = enableProxy, placeholder = "8080")

        SettingSectionHeader("其他")
        SettingSwitchRow("每次启动时随机化MAC地址", "避免网络被封或冲突", randomizeMacOnBoot, { scope.launch { settings.setRandomizeMacOnBoot(it) } })
        SettingButtonRow("立即随机化MAC地址", "立即生成新的随机MAC地址", "随机化", { })
        SettingSwitchRow("USB网络共享支持", "让模拟器识别Windows的RNDIS虚拟网卡", usbNetworkSharing, { scope.launch { settings.setUsbNetworkSharing(it) } })
    }
}
