package com.win11.desktop.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun TaskBar(
    onStartClick: () -> Unit,
    modifier: Modifier = Modifier,
    scaleFactor: Float = 1f,
    middleContent: @Composable RowScope.() -> Unit = {}
) {
    var currentTime by remember { mutableStateOf(getCurrentTime()) }
    var currentDate by remember { mutableStateOf(getCurrentDate()) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(1000L)
            currentTime = getCurrentTime()
            currentDate = getCurrentDate()
        }
    }

    Row(
        modifier = modifier
            .height((52f * scaleFactor).dp)
            .padding(horizontal = (4f * scaleFactor).dp, vertical = (4f * scaleFactor).dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Spacer(modifier = Modifier.width((8f * scaleFactor).dp))

        Win11StartButton(
            onClick = onStartClick,
            modifier = Modifier.size((36f * scaleFactor).dp)
        )

        Spacer(modifier = Modifier.width((16f * scaleFactor).dp))

        SearchIcon(
            modifier = Modifier.size((28f * scaleFactor).dp)
        )

        Spacer(modifier = Modifier.width((16f * scaleFactor).dp))

        TaskViewIcon(
            modifier = Modifier.size((28f * scaleFactor).dp)
        )

        Spacer(modifier = Modifier.width((8f * scaleFactor).dp))

        middleContent()

        Spacer(modifier = Modifier.weight(1f))

        Column(
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = currentTime,
                color = Color.White,
                fontSize = (12f * scaleFactor).sp,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.End
            )
            Text(
                text = currentDate,
                color = Color.White.copy(alpha = 0.75f),
                fontSize = (9f * scaleFactor).sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.End
            )
        }

        Spacer(modifier = Modifier.width((8f * scaleFactor).dp))
    }
}

@Composable
fun Win11StartButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
    ) {
        val s = size.minDimension * 0.17f
        val gap = size.minDimension * 0.06f
        val cx = size.width / 2
        val cy = size.height / 2
        val totalW = s * 2 + gap
        val totalH = s * 2 + gap
        val startX = cx - totalW / 2
        val startY = cy - totalH / 2

        drawRect(Color(0xFFF25022), topLeft = Offset(startX, startY), size = Size(s, s))
        drawRect(Color(0xFF7FBA00), topLeft = Offset(startX + s + gap, startY), size = Size(s, s))
        drawRect(Color(0xFF00A4EF), topLeft = Offset(startX, startY + s + gap), size = Size(s, s))
        drawRect(Color(0xFFFFB900), topLeft = Offset(startX + s + gap, startY + s + gap), size = Size(s, s))
    }
}

@Composable
fun SearchIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val strokeW = 2f
        val cx = size.width * 0.42f
        val cy = size.height * 0.42f
        val r = size.minDimension * 0.28f

        drawCircle(
            Color.White.copy(alpha = 0.85f),
            center = Offset(cx, cy),
            radius = r,
            style = Stroke(width = strokeW)
        )

        val lineStartX = cx + r * 0.7f
        val lineStartY = cy + r * 0.7f
        val lineEndX = size.width * 0.82f
        val lineEndY = size.height * 0.82f
        drawLine(
            Color.White.copy(alpha = 0.85f),
            Offset(lineStartX, lineStartY),
            Offset(lineEndX, lineEndY),
            strokeWidth = strokeW
        )
    }
}

@Composable
fun TaskViewIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val strokeW = 1.8f
        val gap = size.minDimension * 0.1f
        val itemW = (size.width - gap * 3) / 2
        val itemH = (size.height - gap * 3) / 2
        val cornerR = size.minDimension * 0.06f

        for (row in 0..1) {
            for (col in 0..1) {
                val left = gap + col * (itemW + gap)
                val top = gap + row * (itemH + gap)
                drawRoundRect(
                    Color.White.copy(alpha = 0.85f),
                    topLeft = Offset(left, top),
                    size = Size(itemW, itemH),
                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(cornerR),
                    style = Stroke(width = strokeW)
                )
            }
        }
    }
}

private fun getCurrentTime(): String {
    val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
    return sdf.format(Date())
}

private fun getCurrentDate(): String {
    val sdf = SimpleDateFormat("MM月dd日 E", Locale.CHINESE)
    return sdf.format(Date())
}
