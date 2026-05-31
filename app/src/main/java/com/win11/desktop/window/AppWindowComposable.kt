package com.win11.desktop.window

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex

@Composable
fun AppWindowComposable(
    window: AppWindow,
    windowManager: WindowManager,
    screenMaxWidth: Dp,
    screenMaxHeight: Dp,
    taskBarY: Dp,
    modifier: Modifier = Modifier
) {
    val colorScheme = MaterialTheme.colorScheme
    val accent = colorScheme.primary
    val isMaximized = window.state == WindowState.MAXIMIZED
    val isMinimized = window.state == WindowState.MINIMIZED
    val density = LocalDensity.current

    val showAsFocused = window.isFocused || isMinimized
    val titleBarColor = if (showAsFocused) accent else colorScheme.surfaceVariant
    val borderColor = if (showAsFocused) accent.copy(alpha = 0.5f) else Color.Transparent
    val btnTint = if (showAsFocused) Color.White else colorScheme.onSurfaceVariant

    val posAnimSpec = if (window.isDragging) snap() else tween<Dp>(250)

    val targetX = when {
        isMaximized -> 0.dp
        isMinimized -> window.savedX + window.savedWidth / 2 - 40.dp
        else -> window.x
    }
    val targetY = when {
        isMaximized -> 0.dp
        isMinimized -> taskBarY
        else -> window.y
    }
    val targetW = when {
        isMaximized -> screenMaxWidth
        isMinimized -> 80.dp
        else -> window.width
    }
    val targetH = when {
        isMaximized -> screenMaxHeight
        isMinimized -> 32.dp
        else -> window.height
    }

    val animX by animateDpAsState(targetValue = targetX, animationSpec = posAnimSpec, label = "x")
    val animY by animateDpAsState(targetValue = targetY, animationSpec = posAnimSpec, label = "y")
    val animWidth by animateDpAsState(targetValue = targetW, animationSpec = posAnimSpec, label = "w")
    val animHeight by animateDpAsState(targetValue = targetH, animationSpec = posAnimSpec, label = "h")

    val targetAlpha = when {
        window.isClosing -> 0f
        isMinimized -> 0f
        window.visible -> 1f
        else -> 0f
    }
    val alpha by animateFloatAsState(
        targetValue = targetAlpha,
        animationSpec = tween(200),
        finishedListener = {
            if (it == 0f && window.isClosing) {
                windowManager.removeWindow(window.id)
            }
        }
    )

    if (window.isClosing && alpha <= 0f) return
    if (isMinimized && alpha <= 0f && animHeight <= 33.dp) return

    Box(
        modifier = modifier
            .offset(x = animX, y = animY)
            .width(animWidth)
            .height(animHeight)
            .zIndex(window.zIndex)
            .graphicsLayer { this.alpha = alpha }
            .shadow(if (isMaximized || isMinimized) 0.dp else 8.dp, RoundedCornerShape(if (isMaximized || isMinimized) 0.dp else 8.dp))
            .clip(RoundedCornerShape(if (isMaximized || isMinimized) 0.dp else 8.dp))
            .background(colorScheme.surface)
            .border(1.dp, borderColor, RoundedCornerShape(if (isMaximized || isMinimized) 0.dp else 8.dp))
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(32.dp)
                    .background(titleBarColor)
                    .pointerInput(window.id) {
                        detectDragGestures(
                            onDragStart = { window.isDragging = true },
                            onDragEnd = { window.isDragging = false },
                            onDragCancel = { window.isDragging = false }
                        ) { change, dragAmount ->
                            change.consume()
                            if (!isMaximized && !isMinimized) {
                                val dx = with(density) { dragAmount.x.toDp() }
                                val dy = with(density) { dragAmount.y.toDp() }
                                windowManager.updatePosition(
                                    window.id,
                                    (window.x + dx).coerceAtLeast(0.dp),
                                    (window.y + dy).coerceAtLeast(0.dp)
                                )
                            }
                        }
                    },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(modifier = Modifier.padding(start = 10.dp).size(18.dp)) {
                    window.icon()
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    window.title,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (window.isFocused) Color.White else colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )

                MinimizeButton(tint = btnTint, onClick = { windowManager.minimizeWindow(window.id) })
                MaximizeButton(tint = btnTint, onClick = { windowManager.maximizeWindow(window.id) })
                CloseButton(tint = btnTint, onClick = { windowManager.closeWindow(window.id) })
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colorScheme.background)
            ) {
                window.content()
            }
        }

        if (!isMaximized && !isMinimized) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .size(16.dp)
                    .pointerInput(window.id) {
                        detectDragGestures(
                            onDragStart = { window.isDragging = true },
                            onDragEnd = { window.isDragging = false },
                            onDragCancel = { window.isDragging = false }
                        ) { change, dragAmount ->
                            change.consume()
                            val dx = with(density) { dragAmount.x.toDp() }
                            val dy = with(density) { dragAmount.y.toDp() }
                            windowManager.updateSize(
                                window.id,
                                (window.width + dx).coerceIn(200.dp, 2000.dp),
                                (window.height + dy).coerceIn(150.dp, 1500.dp)
                            )
                        }
                    }
            )
        }
    }

    LaunchedEffect(window.id) {
        if (!window.visible && !window.isClosing && !isMinimized) {
            kotlinx.coroutines.delay(50L)
            window.visible = true
        }
    }
}

@Composable
private fun MinimizeButton(tint: Color, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(46.dp, 32.dp)
            .clickable(interactionSource = remember { MutableInteractionSource() }, indication = null, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(10.dp)) {
            val y = size.height / 2f
            drawLine(tint, Offset(0f, y), Offset(size.width, y), strokeWidth = 1.5f)
        }
    }
}

@Composable
private fun MaximizeButton(tint: Color, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(46.dp, 32.dp)
            .clickable(interactionSource = remember { MutableInteractionSource() }, indication = null, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(10.dp)) {
            drawRect(tint, topLeft = Offset.Zero, size = Size(size.width, size.height), style = Stroke(width = 1.5f))
        }
    }
}

@Composable
private fun CloseButton(tint: Color, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(46.dp, 32.dp)
            .clickable(interactionSource = remember { MutableInteractionSource() }, indication = null, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(10.dp)) {
            val stroke = 1.5f
            drawLine(tint, Offset(0f, 0f), Offset(size.width, size.height), strokeWidth = stroke)
            drawLine(tint, Offset(size.width, 0f), Offset(0f, size.height), strokeWidth = stroke)
        }
    }
}
