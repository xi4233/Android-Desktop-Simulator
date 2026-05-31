package com.win11.desktop.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun ComputerIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val strokeW = 2.5.dp.toPx()
        val w = size.width
        val h = size.height

        val monitorLeft = w * 0.08f
        val monitorTop = h * 0.05f
        val monitorRight = w * 0.68f
        val monitorBottom = h * 0.58f
        drawRect(
            color = Color.White,
            topLeft = Offset(monitorLeft, monitorTop),
            size = Size(monitorRight - monitorLeft, monitorBottom - monitorTop),
            style = Stroke(width = strokeW)
        )

        val screenPad = w * 0.06f
        drawRect(
            color = Color.White.copy(alpha = 0.15f),
            topLeft = Offset(monitorLeft + screenPad, monitorTop + screenPad),
            size = Size(monitorRight - monitorLeft - screenPad * 2, monitorBottom - monitorTop - screenPad * 2),
        )

        val standCenterX = (monitorLeft + monitorRight) / 2
        drawLine(
            color = Color.White,
            start = Offset(standCenterX, monitorBottom),
            end = Offset(standCenterX, h * 0.7f),
            strokeWidth = strokeW
        )

        val baseW = w * 0.15f
        drawLine(
            color = Color.White,
            start = Offset(standCenterX - baseW, h * 0.7f),
            end = Offset(standCenterX + baseW, h * 0.7f),
            strokeWidth = strokeW
        )

        val towerLeft = w * 0.72f
        val towerTop = h * 0.08f
        val towerRight = w * 0.94f
        val towerBottom = h * 0.7f
        drawRect(
            color = Color.White,
            topLeft = Offset(towerLeft, towerTop),
            size = Size(towerRight - towerLeft, towerBottom - towerTop),
            style = Stroke(width = strokeW)
        )

        val detailX1 = towerLeft + (towerRight - towerLeft) * 0.25f
        val detailX2 = towerLeft + (towerRight - towerLeft) * 0.75f
        drawLine(Color.White, Offset(detailX1, towerTop + (towerBottom - towerTop) * 0.2f), Offset(detailX2, towerTop + (towerBottom - towerTop) * 0.2f), strokeW * 0.6f)
        drawLine(Color.White, Offset(detailX1, towerTop + (towerBottom - towerTop) * 0.32f), Offset(detailX2, towerTop + (towerBottom - towerTop) * 0.32f), strokeW * 0.6f)

        drawCircle(
            color = Color.White,
            radius = w * 0.025f,
            center = Offset((towerLeft + towerRight) / 2, towerTop + (towerBottom - towerTop) * 0.5f)
        )
    }
}

@Composable
fun RecycleBinIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val strokeW = 2.5.dp.toPx()
        val w = size.width
        val h = size.height

        val lidLeft = w * 0.2f
        val lidRight = w * 0.8f
        val lidY = h * 0.2f
        drawLine(Color.White, Offset(lidLeft, lidY), Offset(lidRight, lidY), strokeW)

        val handleLeft = w * 0.38f
        val handleRight = w * 0.62f
        val handleTop = h * 0.08f
        drawLine(Color.White, Offset(handleLeft, lidY), Offset(handleLeft, handleTop), strokeW)
        drawLine(Color.White, Offset(handleLeft, handleTop), Offset(handleRight, handleTop), strokeW)
        drawLine(Color.White, Offset(handleRight, handleTop), Offset(handleRight, lidY), strokeW)

        val bodyTopLeft = Offset(w * 0.22f, h * 0.2f)
        val bodyTopRight = Offset(w * 0.78f, h * 0.2f)
        val bodyBottomLeft = Offset(w * 0.28f, h * 0.85f)
        val bodyBottomRight = Offset(w * 0.72f, h * 0.85f)

        val bodyPath = Path().apply {
            moveTo(bodyTopLeft.x, bodyTopLeft.y)
            lineTo(bodyTopRight.x, bodyTopRight.y)
            lineTo(bodyBottomRight.x, bodyBottomRight.y)
            lineTo(bodyBottomLeft.x, bodyBottomLeft.y)
            close()
        }
        drawPath(bodyPath, Color.White, style = Stroke(width = strokeW))

        val paperY1 = h * 0.35f
        val paperY2 = h * 0.55f
        val paperY3 = h * 0.45f
        drawLine(Color.White, Offset(w * 0.35f, paperY1), Offset(w * 0.5f, paperY2), strokeW * 0.7f)
        drawLine(Color.White, Offset(w * 0.5f, paperY2), Offset(w * 0.65f, paperY3), strokeW * 0.7f)

        val lineY1 = h * 0.65f
        val lineY2 = h * 0.75f
        drawLine(Color.White, Offset(w * 0.38f, lineY1), Offset(w * 0.38f, lineY2), strokeW * 0.5f)
        drawLine(Color.White, Offset(w * 0.5f, lineY1), Offset(w * 0.5f, lineY2), strokeW * 0.5f)
        drawLine(Color.White, Offset(w * 0.62f, lineY1), Offset(w * 0.62f, lineY2), strokeW * 0.5f)
    }
}

@Composable
fun XigeIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val strokeW = 2.5.dp.toPx()
        val w = size.width
        val h = size.height
        val cx = w / 2
        val cy = h / 2

        val outerR = w * 0.38f
        val innerR = w * 0.28f
        val toothW = w * 0.06f
        val toothCount = 8
        val gearPath = Path()
        for (i in 0 until toothCount) {
            val angle1 = (i * 360f / toothCount - 5) * Math.PI.toFloat() / 180f
            val angle2 = (i * 360f / toothCount + 5) * Math.PI.toFloat() / 180f
            val angle3 = (i * 360f / toothCount + 12) * Math.PI.toFloat() / 180f
            val angle4 = (i * 360f / toothCount + 33) * Math.PI.toFloat() / 180f
            val angle5 = (i * 360f / toothCount + 40) * Math.PI.toFloat() / 180f

            if (i == 0) {
                gearPath.moveTo(cx + innerR * kotlin.math.cos(angle1), cy + innerR * kotlin.math.sin(angle1))
            }
            gearPath.lineTo(cx + outerR * kotlin.math.cos(angle2), cy + outerR * kotlin.math.sin(angle2))
            gearPath.lineTo(cx + outerR * kotlin.math.cos(angle3), cy + outerR * kotlin.math.sin(angle3))
            gearPath.lineTo(cx + innerR * kotlin.math.cos(angle4), cy + innerR * kotlin.math.sin(angle4))
            gearPath.lineTo(cx + innerR * kotlin.math.cos(angle5), cy + innerR * kotlin.math.sin(angle5))
        }
        gearPath.close()
        drawPath(gearPath, Color.White, style = Stroke(width = strokeW))

        val xPad = w * 0.18f
        drawLine(Color.White, Offset(cx - xPad, cy - xPad), Offset(cx + xPad, cy + xPad), strokeW * 1.5f)
        drawLine(Color.White, Offset(cx + xPad, cy - xPad), Offset(cx - xPad, cy + xPad), strokeW * 1.5f)
    }
}

@Composable
fun XiMusicIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val strokeW = 2.5.dp.toPx()
        val w = size.width
        val h = size.height

        val noteX = w * 0.32f
        val noteTopY = h * 0.15f
        val noteBottomY = h * 0.6f
        val noteR = w * 0.1f

        drawLine(Color.White, Offset(noteX + noteR, noteTopY), Offset(noteX + noteR, noteBottomY), strokeW)
        drawCircle(Color.White, center = Offset(noteX, noteBottomY), radius = noteR, style = Stroke(width = strokeW))

        val flagTop = h * 0.15f
        val flagEnd = h * 0.3f
        drawLine(Color.White, Offset(noteX + noteR, flagTop), Offset(noteX + w * 0.22f, flagEnd), strokeW)

        val hpLeft = w * 0.55f
        val hpRight = w * 0.85f
        val hpTop = h * 0.2f
        val hpBottom = h * 0.65f
        val hpCx = (hpLeft + hpRight) / 2

        val arcPath = Path().apply {
            moveTo(hpLeft, hpBottom)
            quadraticBezierTo(hpLeft, hpTop, hpCx, hpTop)
            quadraticBezierTo(hpRight, hpTop, hpRight, hpBottom)
        }
        drawPath(arcPath, Color.White, style = Stroke(width = strokeW))

        val earR = w * 0.06f
        drawRect(Color.White, topLeft = Offset(hpLeft - earR, hpBottom - earR * 3), size = Size(earR * 1.5f, earR * 3), style = Stroke(width = strokeW * 0.7f))
        drawRect(Color.White, topLeft = Offset(hpRight - earR * 0.5f, hpBottom - earR * 3), size = Size(earR * 1.5f, earR * 3), style = Stroke(width = strokeW * 0.7f))
    }
}

@Composable
fun XiOfficeIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val strokeW = 2.5.dp.toPx()
        val w = size.width
        val h = size.height

        val docLeft = w * 0.12f
        val docTop = h * 0.08f
        val docRight = w * 0.65f
        val docBottom = h * 0.88f
        val foldSize = w * 0.12f

        val docPath = Path().apply {
            moveTo(docLeft, docTop)
            lineTo(docRight - foldSize, docTop)
            lineTo(docRight, docTop + foldSize)
            lineTo(docRight, docBottom)
            lineTo(docLeft, docBottom)
            close()
        }
        drawPath(docPath, Color.White, style = Stroke(width = strokeW))

        val foldPath = Path().apply {
            moveTo(docRight - foldSize, docTop)
            lineTo(docRight - foldSize, docTop + foldSize)
            lineTo(docRight, docTop + foldSize)
        }
        drawPath(foldPath, Color.White, style = Stroke(width = strokeW * 0.7f))

        val lineStartX = docLeft + w * 0.08f
        val lineEndX = docRight - w * 0.08f
        drawLine(Color.White, Offset(lineStartX, h * 0.35f), Offset(lineEndX, h * 0.35f), strokeW * 0.5f)
        drawLine(Color.White, Offset(lineStartX, h * 0.48f), Offset(lineEndX, h * 0.48f), strokeW * 0.5f)
        drawLine(Color.White, Offset(lineStartX, h * 0.61f), Offset(lineEndX * 0.8f, h * 0.61f), strokeW * 0.5f)

        val penTipX = w * 0.78f
        val penTipY = h * 0.88f
        val penTopX = w * 0.88f
        val penTopY = h * 0.25f
        drawLine(Color.White, Offset(penTopX, penTopY), Offset(penTipX, penTipY), strokeW)
        drawLine(Color.White, Offset(penTipX - w * 0.04f, penTipY - h * 0.05f), Offset(penTipX, penTipY), strokeW)
        drawLine(Color.White, Offset(penTipX + w * 0.04f, penTipY - h * 0.05f), Offset(penTipX, penTipY), strokeW)
    }
}

@Composable
fun SettingsGearIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val strokeW = 2.5.dp.toPx()
        val w = size.width
        val h = size.height
        val cx = w / 2
        val cy = h / 2

        val outerR = w * 0.4f
        val innerR = w * 0.3f
        val toothCount = 8

        val gearPath = Path()
        for (i in 0 until toothCount) {
            val angle1 = (i * 360f / toothCount - 6) * Math.PI.toFloat() / 180f
            val angle2 = (i * 360f / toothCount + 6) * Math.PI.toFloat() / 180f
            val angle3 = (i * 360f / toothCount + 14) * Math.PI.toFloat() / 180f
            val angle4 = (i * 360f / toothCount + 31) * Math.PI.toFloat() / 180f
            val angle5 = (i * 360f / toothCount + 39) * Math.PI.toFloat() / 180f

            if (i == 0) {
                gearPath.moveTo(cx + innerR * kotlin.math.cos(angle1), cy + innerR * kotlin.math.sin(angle1))
            }
            gearPath.lineTo(cx + outerR * kotlin.math.cos(angle2), cy + outerR * kotlin.math.sin(angle2))
            gearPath.lineTo(cx + outerR * kotlin.math.cos(angle3), cy + outerR * kotlin.math.sin(angle3))
            gearPath.lineTo(cx + innerR * kotlin.math.cos(angle4), cy + innerR * kotlin.math.sin(angle4))
            gearPath.lineTo(cx + innerR * kotlin.math.cos(angle5), cy + innerR * kotlin.math.sin(angle5))
        }
        gearPath.close()
        drawPath(gearPath, Color.White, style = Stroke(width = strokeW))

        val centerR = w * 0.12f
        drawCircle(Color.White, center = Offset(cx, cy), radius = centerR, style = Stroke(width = strokeW))
    }
}
