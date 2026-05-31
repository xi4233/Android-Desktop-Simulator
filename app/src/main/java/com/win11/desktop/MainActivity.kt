package com.win11.desktop

import android.content.Intent
import android.os.Bundle
import android.view.WindowInsetsController
import android.view.WindowInsets.Type as WIT
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.win11.desktop.components.*
import com.win11.desktop.data.EmulatorSettings
import com.win11.desktop.data.SettingsDataStore
import com.win11.desktop.data.WallpaperType
import com.win11.desktop.ui.theme.*
import com.win11.desktop.wallpaper.WallpaperManager
import com.win11.desktop.window.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent {
            val emulatorSettings = remember { EmulatorSettings(this) }
            val themeMode by emulatorSettings.themeMode.collectAsState(initial = 0)
            val accentColor by emulatorSettings.accentColor.collectAsState(initial = 0)
            val darkTheme = when (themeMode) {
                1 -> false
                2 -> true
                else -> isSystemInDarkTheme()
            }
            Win11DesktopTheme(darkTheme = darkTheme, accentColorIndex = accentColor) {
                DesktopScreen()
            }
        }
    }
}

data class DesktopApp(
    val name: String,
    val icon: @Composable () -> Unit,
    val windowFactory: () -> AppWindow?
)

@Composable
fun PixelGridOverlay(pixelSize: Float) {
    if (pixelSize <= 1f) return
    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val step = pixelSize
        val gapWidth = (step * 0.12f).coerceIn(0.5f, 2f)
        val gridColor = Color.Black.copy(alpha = 0.18f)
        var x = step
        while (x < w) {
            drawRect(color = gridColor, topLeft = Offset(x - gapWidth / 2f, 0f), size = Size(gapWidth, h))
            x += step
        }
        var y = step
        while (y < h) {
            drawRect(color = gridColor, topLeft = Offset(0f, y - gapWidth / 2f), size = Size(w, gapWidth))
            y += step
        }
    }
}

@Composable
fun DesktopScreen() {
    val context = LocalContext.current
    val activity = context as? ComponentActivity
    val wallpaperSettings = remember { SettingsDataStore(context) }
    val emulatorSettings = remember { EmulatorSettings(context) }
    val wallpaperManager = remember { WallpaperManager(context) }
    val scope = rememberCoroutineScope()
    val windowManager = remember { WindowManager() }

    var wallpaperBitmap by remember { mutableStateOf<android.graphics.Bitmap?>(null) }
    var wallpaperType by remember { mutableStateOf(WallpaperType.BING) }
    var solidColorIndex by remember { mutableIntStateOf(0) }

    val dpi by emulatorSettings.dpi.collectAsState(initial = 320)
    val windowMode by emulatorSettings.windowMode.collectAsState(initial = 0)
    val showTouchPosition by emulatorSettings.showTouchPosition.collectAsState(initial = false)
    val screenCornerRadius by emulatorSettings.screenCornerRadius.collectAsState(initial = 0)
    val autoScaleHighDpi by emulatorSettings.autoScaleHighDpi.collectAsState(initial = true)
    val resolution by emulatorSettings.resolution.collectAsState(initial = 2)
    val customWidth by emulatorSettings.customWidth.collectAsState(initial = 1280)
    val customHeight by emulatorSettings.customHeight.collectAsState(initial = 720)

    val touchPoints = remember { mutableStateListOf<Offset>() }

    LaunchedEffect(windowMode) {
        activity?.let { act ->
            val controller = act.window.insetsController
            when (windowMode) {
                0 -> {
                    controller?.systemBarsBehavior = WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
                    controller?.hide(WIT.systemBars())
                }
                1 -> controller?.show(WIT.systemBars())
                2 -> {
                    controller?.systemBarsBehavior = WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
                    controller?.hide(WIT.systemBars())
                }
            }
        }
    }

    val solidColors = remember {
        listOf(SolidDeepBlue, SolidLightGray, SolidDarkGreen, SolidDarkPurple, SolidDarkRed)
    }

    LaunchedEffect(Unit) { wallpaperSettings.wallpaperType.collect { wallpaperType = it } }
    LaunchedEffect(Unit) { wallpaperSettings.solidColorIndex.collect { solidColorIndex = it } }
    LaunchedEffect(wallpaperType) {
        if (wallpaperType != WallpaperType.SOLID) {
            scope.launch { wallpaperBitmap = wallpaperManager.getWallpaperBitmap() }
        }
    }

    val virtualWidth = when (resolution) {
        0 -> customWidth; 1 -> 1280; 2 -> 1920; 3 -> 2560; else -> 1920
    }

    val dpiScale = if (autoScaleHighDpi) (dpi.toFloat() / 320f).coerceIn(0.5f, 2.0f) else 1f
    val resScale = 1920f / virtualWidth.toFloat()
    val totalScale = dpiScale * resScale

    val cornerRadiusDp = screenCornerRadius.dp

    val density = LocalDensity.current
    val pixelSize = with(density) { (2f * resScale).coerceIn(0f, 12f).dp.toPx() }

    val apps = listOf(
        DesktopApp(
            context.getString(R.string.this_pc),
            { ComputerIcon(modifier = Modifier.size((56f * totalScale).dp)) },
            { AppWindow("this_pc", "此电脑", { ComputerIcon(modifier = Modifier.size(18.dp)) }, { ThisPcContent() }, initialX = 60.dp, initialY = 40.dp, initialWidth = 520.dp, initialHeight = 380.dp) }
        ),
        DesktopApp(
            context.getString(R.string.recycle_bin),
            { RecycleBinIcon(modifier = Modifier.size((56f * totalScale).dp)) },
            { AppWindow("recycle_bin", "回收站", { RecycleBinIcon(modifier = Modifier.size(18.dp)) }, { RecycleBinContent() }, initialX = 100.dp, initialY = 60.dp, initialWidth = 440.dp, initialHeight = 340.dp) }
        ),
        DesktopApp(
            context.getString(R.string.xige),
            { XigeIcon(modifier = Modifier.size((56f * totalScale).dp)) },
            { AppWindow("xige", "xige", { XigeIcon(modifier = Modifier.size(18.dp)) }, { XigeContent() }, initialX = 140.dp, initialY = 80.dp, initialWidth = 400.dp, initialHeight = 360.dp) }
        ),
        DesktopApp(
            context.getString(R.string.xi_music),
            { XiMusicIcon(modifier = Modifier.size((56f * totalScale).dp)) },
            { AppWindow("xi_music", "xi音乐", { XiMusicIcon(modifier = Modifier.size(18.dp)) }, { XiMusicContent() }, initialX = 120.dp, initialY = 50.dp, initialWidth = 480.dp, initialHeight = 400.dp) }
        ),
        DesktopApp(
            context.getString(R.string.xi_office),
            { XiOfficeIcon(modifier = Modifier.size((56f * totalScale).dp)) },
            { AppWindow("xi_office", "xi office", { XiOfficeIcon(modifier = Modifier.size(18.dp)) }, { XiOfficeContent() }, initialX = 80.dp, initialY = 70.dp, initialWidth = 500.dp, initialHeight = 380.dp) }
        ),
        DesktopApp(
            context.getString(R.string.settings),
            { SettingsGearIcon(modifier = Modifier.size((56f * totalScale).dp)) },
            { AppWindow("settings", "设置", { SettingsGearIcon(modifier = Modifier.size(18.dp)) }, { SettingsWindowContent(emulatorSettings) }, initialX = 80.dp, initialY = 30.dp, initialWidth = 720.dp, initialHeight = 480.dp) }
        )
    )

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val statusBarTop = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
        val taskBarHeight = (64f * totalScale).dp
        val availableHeight = (maxHeight - statusBarTop - taskBarHeight - (24f * totalScale).dp).coerceAtLeast(0.dp)
        val screenW = maxWidth
        val screenH = maxHeight - taskBarHeight

        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(
                    if (windowMode == 0 && cornerRadiusDp > 0.dp)
                        androidx.compose.foundation.shape.RoundedCornerShape(cornerRadiusDp)
                    else
                        androidx.compose.foundation.shape.RoundedCornerShape(0.dp)
                )
        ) {
            when (wallpaperType) {
                WallpaperType.SOLID -> {
                    val color = solidColors.getOrElse(solidColorIndex) { SolidDeepBlue }
                    Box(modifier = Modifier.fillMaxSize().background(color))
                }
                else -> {
                    if (wallpaperBitmap != null) {
                        Image(
                            bitmap = wallpaperBitmap!!.asImageBitmap(),
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Brush.verticalGradient(colors = listOf(DefaultWallpaperStart, DefaultWallpaperEnd)))
                        )
                    }
                }
            }

            if (pixelSize > 1f) {
                PixelGridOverlay(pixelSize = pixelSize)
            }

            FlowColumnLayout(
                items = apps.map { app ->
                    {
                        DesktopIcon(
                            icon = app.icon,
                            label = app.name,
                            onClick = {
                                val window = app.windowFactory()
                                if (window != null) {
                                    windowManager.openWindow(window)
                                }
                            },
                            fontSizeSp = 13f * totalScale,
                            widthDp = 100f * totalScale
                        )
                    }
                },
                itemHeight = (88f * totalScale).dp,
                itemSpacing = (20f * totalScale).dp,
                columnSpacing = (24f * totalScale).dp,
                availableHeight = availableHeight,
                modifier = Modifier
                    .statusBarsPadding()
                    .padding(start = (40f * totalScale).dp, top = (12f * totalScale).dp)
                    .align(Alignment.TopStart)
            )

            windowManager.windows.sortedBy { it.zIndex }.forEach { win ->
                AppWindowComposable(
                    window = win,
                    windowManager = windowManager,
                    screenMaxWidth = screenW,
                    screenMaxHeight = screenH,
                    taskBarY = screenH
                )
            }

            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = (6f * totalScale).dp)
                    .fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height((52f * totalScale).dp)
                        .background(
                            Color.Black.copy(alpha = 0.4f),
                            androidx.compose.foundation.shape.RoundedCornerShape(16.dp)
                        )
                        .padding(horizontal = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TaskBar(
                        onStartClick = { Toast.makeText(context, context.getString(R.string.start_menu_toast), Toast.LENGTH_SHORT).show() },
                        scaleFactor = totalScale,
                        middleContent = {
                            windowManager.windows.forEach { win ->
                                val accent = MaterialTheme.colorScheme.primary
                                Row(
                                    modifier = Modifier
                                        .height(36.dp)
                                        .background(
                                            if (win.isFocused) accent.copy(alpha = 0.2f) else Color.White.copy(alpha = 0.08f),
                                            androidx.compose.foundation.shape.RoundedCornerShape(6.dp)
                                        )
                                        .clickable(
                                            interactionSource = remember { MutableInteractionSource() },
                                            indication = null,
                                            onClick = {
                                        if (win.isFocused && win.state != WindowState.MINIMIZED) {
                                            windowManager.minimizeWindow(win.id)
                                        } else {
                                            windowManager.focusWindow(win.id)
                                        }
                                    }
                                        )
                                        .padding(horizontal = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(modifier = Modifier.size(16.dp)) { win.icon() }
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        win.title,
                                        fontSize = 11.sp,
                                        color = Color.White,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        fontWeight = if (win.isFocused) FontWeight.SemiBold else FontWeight.Normal,
                                        modifier = Modifier.widthIn(max = 80.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(4.dp))
                            }
                        }
                    )
                }
            }

            if (showTouchPosition) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(Unit) {
                            detectTapGestures { offset -> touchPoints.add(offset) }
                        }
                )
                touchPoints.forEachIndexed { _, offset ->
                    androidx.compose.foundation.Canvas(
                        modifier = Modifier.offset(
                            x = with(density) { offset.x.toDp() } - 20.dp,
                            y = with(density) { offset.y.toDp() } - 20.dp
                        )
                    ) {
                        drawCircle(Color.White.copy(alpha = 0.6f), radius = 20f)
                    }
                }
                LaunchedEffect(touchPoints.size) {
                    if (touchPoints.isNotEmpty()) {
                        delay(800L)
                        if (touchPoints.isNotEmpty()) touchPoints.removeAt(0)
                    }
                }
            }
        }
    }
}
