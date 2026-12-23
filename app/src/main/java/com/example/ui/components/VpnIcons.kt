package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.AmberGold
import com.example.ui.theme.CrimsonAccent
import com.example.ui.theme.EmeraldNeon
import com.example.ui.theme.TealGlow
import kotlin.math.cos
import kotlin.math.sin

/**
 * Custom lightweight Canvas icons (zero dependency overhead, keeping APK well under 30MB).
 */
@Composable
fun ChinarLeafMark(modifier: Modifier = Modifier.size(26.dp)) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val leaf = Path().apply {
            moveTo(w * 0.5f, h * 0.06f)
            lineTo(w * 0.58f, h * 0.30f)
            lineTo(w * 0.72f, h * 0.22f)
            lineTo(w * 0.68f, h * 0.39f)
            lineTo(w * 0.90f, h * 0.34f)
            lineTo(w * 0.79f, h * 0.52f)
            lineTo(w * 0.92f, h * 0.60f)
            lineTo(w * 0.68f, h * 0.67f)
            lineTo(w * 0.72f, h * 0.79f)
            lineTo(w * 0.54f, h * 0.74f)
            lineTo(w * 0.53f, h * 0.95f)
            lineTo(w * 0.47f, h * 0.95f)
            lineTo(w * 0.46f, h * 0.74f)
            lineTo(w * 0.28f, h * 0.79f)
            lineTo(w * 0.32f, h * 0.67f)
            lineTo(w * 0.08f, h * 0.60f)
            lineTo(w * 0.21f, h * 0.52f)
            lineTo(w * 0.10f, h * 0.34f)
            lineTo(w * 0.32f, h * 0.39f)
            lineTo(w * 0.28f, h * 0.22f)
            lineTo(w * 0.42f, h * 0.30f)
            close()
        }
        drawPath(
            path = leaf,
            brush = Brush.linearGradient(
                colors = listOf(EmeraldNeon, AmberGold, CrimsonAccent),
                start = Offset(0f, 0f),
                end = Offset(w, h)
            )
        )
    }
}

@Composable
fun GlobeIcon(tint: Color, modifier: Modifier = Modifier.size(22.dp)) {
    Canvas(modifier = modifier) {
        val stroke = Stroke(width = size.minDimension * 0.08f)
        val r = size.minDimension * 0.40f
        val c = center
        drawCircle(tint, radius = r, center = c, style = stroke)
        drawOval(
            color = tint,
            topLeft = Offset(c.x - r * 0.46f, c.y - r),
            size = Size(r * 0.92f, r * 2f),
            style = stroke
        )
        drawLine(
            color = tint,
            start = Offset(c.x - r * 0.92f, c.y - r * 0.30f),
            end = Offset(c.x + r * 0.92f, c.y - r * 0.30f),
            strokeWidth = stroke.width
        )
        drawLine(
            color = tint,
            start = Offset(c.x - r * 0.92f, c.y + r * 0.30f),
            end = Offset(c.x + r * 0.92f, c.y + r * 0.30f),
            strokeWidth = stroke.width
        )
    }
}

@Composable
fun ShieldIcon(tint: Color, modifier: Modifier = Modifier.size(22.dp), filled: Boolean = false) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val path = Path().apply {
            moveTo(w * 0.5f, h * 0.08f)
            lineTo(w * 0.84f, h * 0.22f)
            lineTo(w * 0.82f, h * 0.52f)
            cubicTo(w * 0.80f, h * 0.72f, w * 0.65f, h * 0.84f, w * 0.5f, h * 0.92f)
            cubicTo(w * 0.35f, h * 0.84f, w * 0.20f, h * 0.72f, w * 0.18f, h * 0.52f)
            lineTo(w * 0.16f, h * 0.22f)
            close()
        }
        if (filled) {
            drawPath(path, color = tint.copy(alpha = 0.22f))
        }
        drawPath(
            path = path,
            color = tint,
            style = Stroke(width = w * 0.085f, join = StrokeJoin.Round)
        )
        // Check mark inside shield
        val check = Path().apply {
            moveTo(w * 0.36f, h * 0.51f)
            lineTo(w * 0.46f, h * 0.61f)
            lineTo(w * 0.66f, h * 0.41f)
        }
        drawPath(
            path = check,
            color = tint,
            style = Stroke(width = w * 0.08f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
    }
}

@Composable
fun HomeIcon(tint: Color, modifier: Modifier = Modifier.size(22.dp), filled: Boolean = false) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val roof = Path().apply {
            moveTo(w * 0.14f, h * 0.48f)
            lineTo(w * 0.50f, h * 0.14f)
            lineTo(w * 0.86f, h * 0.48f)
            lineTo(w * 0.78f, h * 0.48f)
            lineTo(w * 0.78f, h * 0.86f)
            lineTo(w * 0.58f, h * 0.86f)
            lineTo(w * 0.58f, h * 0.62f)
            lineTo(w * 0.42f, h * 0.62f)
            lineTo(w * 0.42f, h * 0.86f)
            lineTo(w * 0.22f, h * 0.86f)
            lineTo(w * 0.22f, h * 0.48f)
            close()
        }
        if (filled) {
            drawPath(roof, color = tint)
        } else {
            drawPath(roof, color = tint, style = Stroke(width = w * 0.08f, join = StrokeJoin.Round))
        }
    }
}

@Composable
fun GearIcon(tint: Color, modifier: Modifier = Modifier.size(22.dp)) {
    Canvas(modifier = modifier) {
        val c = center
        val outerR = size.minDimension * 0.40f
        val innerR = size.minDimension * 0.29f
        val teeth = 8
        val stroke = size.minDimension * 0.09f
        drawCircle(tint, radius = innerR, center = c, style = Stroke(stroke))
        drawCircle(tint, radius = size.minDimension * 0.13f, center = c, style = Stroke(stroke * 0.9f))
        for (i in 0 until teeth) {
            val angle = Math.toRadians(i * (360.0 / teeth))
            val x1 = c.x + (innerR * cos(angle)).toFloat()
            val y1 = c.y + (innerR * sin(angle)).toFloat()
            val x2 = c.x + (outerR * 1.08f * cos(angle)).toFloat()
            val y2 = c.y + (outerR * 1.08f * sin(angle)).toFloat()
            drawLine(tint, Offset(x1, y1), Offset(x2, y2), strokeWidth = stroke * 1.15f, cap = StrokeCap.Round)
        }
    }
}

@Composable
fun DownloadGlyph(modifier: Modifier = Modifier.size(18.dp), tint: Color = EmeraldNeon) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val sw = w * 0.10f
        drawLine(tint, Offset(w * 0.5f, h * 0.16f), Offset(w * 0.5f, h * 0.64f), sw, StrokeCap.Round)
        val arrow = Path().apply {
            moveTo(w * 0.28f, h * 0.46f)
            lineTo(w * 0.5f, h * 0.68f)
            lineTo(w * 0.72f, h * 0.46f)
        }
        drawPath(arrow, tint, style = Stroke(sw, cap = StrokeCap.Round, join = StrokeJoin.Round))
        val tray = Path().apply {
            moveTo(w * 0.18f, h * 0.72f)
            lineTo(w * 0.18f, h * 0.84f)
            lineTo(w * 0.82f, h * 0.84f)
            lineTo(w * 0.82f, h * 0.72f)
        }
        drawPath(tray, tint, style = Stroke(sw, cap = StrokeCap.Round, join = StrokeJoin.Round))
    }
}

@Composable
fun UploadGlyph(modifier: Modifier = Modifier.size(18.dp), tint: Color = TealGlow) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val sw = w * 0.10f
        drawLine(tint, Offset(w * 0.5f, h * 0.66f), Offset(w * 0.5f, h * 0.18f), sw, StrokeCap.Round)
        val arrow = Path().apply {
            moveTo(w * 0.28f, h * 0.38f)
            lineTo(w * 0.5f, h * 0.16f)
            lineTo(w * 0.72f, h * 0.38f)
        }
        drawPath(arrow, tint, style = Stroke(sw, cap = StrokeCap.Round, join = StrokeJoin.Round))
        val tray = Path().apply {
            moveTo(w * 0.18f, h * 0.72f)
            lineTo(w * 0.18f, h * 0.84f)
            lineTo(w * 0.82f, h * 0.84f)
            lineTo(w * 0.82f, h * 0.72f)
        }
        drawPath(tray, tint, style = Stroke(sw, cap = StrokeCap.Round, join = StrokeJoin.Round))
    }
}

@Composable
fun SignalBarsIcon(
    tint: Color = EmeraldNeon,
    width: Dp = 16.dp,
    height: Dp = 12.dp,
    strength: Int = 4
) {
    Canvas(modifier = Modifier.size(width = width, height = height)) {
        val count = 4
        val barWidth = size.width / (count * 1.8f)
        val gap = (size.width - barWidth * count) / (count - 1)
        for (i in 0 until count) {
            val frac = (i + 1).toFloat() / count
            val barH = size.height * (0.30f + 0.70f * frac)
            drawRoundRect(
                color = if (i < strength) tint else tint.copy(alpha = 0.25f),
                topLeft = Offset(i * (barWidth + gap), size.height - barH),
                size = Size(barWidth, barH),
                cornerRadius = CornerRadius(barWidth * 0.35f)
            )
        }
    }
}

@Composable
fun BellIcon(tint: Color, modifier: Modifier = Modifier.size(20.dp)) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val bell = Path().apply {
            moveTo(w * 0.50f, h * 0.14f)
            cubicTo(w * 0.28f, h * 0.14f, w * 0.24f, h * 0.38f, w * 0.24f, h * 0.56f)
            lineTo(w * 0.14f, h * 0.72f)
            lineTo(w * 0.86f, h * 0.72f)
            lineTo(w * 0.76f, h * 0.56f)
            cubicTo(w * 0.76f, h * 0.38f, w * 0.72f, h * 0.14f, w * 0.50f, h * 0.14f)
            close()
        }
        drawPath(bell, tint, style = Stroke(w * 0.085f, cap = StrokeCap.Round, join = StrokeJoin.Round))
        drawArc(
            color = tint,
            startAngle = 0f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(w * 0.40f, h * 0.72f),
            size = Size(w * 0.20f, h * 0.14f),
            style = Stroke(w * 0.085f, cap = StrokeCap.Round)
        )
    }
}

@Composable
fun MenuLinesIcon(tint: Color, modifier: Modifier = Modifier.size(20.dp)) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val sw = h * 0.095f
        listOf(0.28f, 0.50f, 0.72f).forEach { y ->
            drawLine(tint, Offset(w * 0.16f, h * y), Offset(w * 0.84f, h * y), sw, StrokeCap.Round)
        }
    }
}

@Composable
fun QrGlyph(tint: Color, modifier: Modifier = Modifier.size(20.dp)) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val sw = w * 0.085f
        drawRoundRect(tint, Offset(w * 0.12f, h * 0.12f), Size(w * 0.30f, h * 0.30f), CornerRadius(w * 0.05f), Stroke(sw))
        drawRoundRect(tint, Offset(w * 0.58f, h * 0.12f), Size(w * 0.30f, h * 0.30f), CornerRadius(w * 0.05f), Stroke(sw))
        drawRoundRect(tint, Offset(w * 0.12f, h * 0.58f), Size(w * 0.30f, h * 0.30f), CornerRadius(w * 0.05f), Stroke(sw))
        drawRect(tint, Offset(w * 0.22f, h * 0.22f), Size(w * 0.10f, h * 0.10f))
        drawRect(tint, Offset(w * 0.68f, h * 0.22f), Size(w * 0.10f, h * 0.10f))
        drawRect(tint, Offset(w * 0.22f, h * 0.68f), Size(w * 0.10f, h * 0.10f))
        drawRect(tint, Offset(w * 0.58f, h * 0.58f), Size(w * 0.12f, h * 0.12f))
        drawRect(tint, Offset(w * 0.76f, h * 0.76f), Size(w * 0.12f, h * 0.12f))
        drawRect(tint, Offset(w * 0.76f, h * 0.58f), Size(w * 0.12f, h * 0.10f))
        drawRect(tint, Offset(w * 0.58f, h * 0.78f), Size(w * 0.10f, h * 0.10f))
    }
}

@Composable
fun CopyGlyph(tint: Color, modifier: Modifier = Modifier.size(18.dp)) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val sw = w * 0.09f
        drawRoundRect(
            color = tint,
            topLeft = Offset(w * 0.32f, h * 0.30f),
            size = Size(w * 0.54f, h * 0.58f),
            cornerRadius = CornerRadius(w * 0.08f),
            style = Stroke(sw)
        )
        val back = Path().apply {
            moveTo(w * 0.24f, h * 0.68f)
            lineTo(w * 0.18f, h * 0.68f)
            lineTo(w * 0.18f, h * 0.16f)
            lineTo(w * 0.68f, h * 0.16f)
            lineTo(w * 0.68f, h * 0.24f)
        }
        drawPath(back, tint, style = Stroke(sw, cap = StrokeCap.Round, join = StrokeJoin.Round))
    }
}

@Composable
fun TerminalGlyph(tint: Color, modifier: Modifier = Modifier.size(18.dp)) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val sw = w * 0.09f
        drawRoundRect(
            color = tint,
            topLeft = Offset(w * 0.10f, h * 0.16f),
            size = Size(w * 0.80f, h * 0.68f),
            cornerRadius = CornerRadius(w * 0.10f),
            style = Stroke(sw)
        )
        val chevron = Path().apply {
            moveTo(w * 0.26f, h * 0.38f)
            lineTo(w * 0.42f, h * 0.50f)
            lineTo(w * 0.26f, h * 0.62f)
        }
        drawPath(chevron, tint, style = Stroke(sw, cap = StrokeCap.Round, join = StrokeJoin.Round))
        drawLine(tint, Offset(w * 0.50f, h * 0.62f), Offset(w * 0.72f, h * 0.62f), sw, StrokeCap.Round)
    }
}

@Composable
fun PowerSymbol(
    modifier: Modifier = Modifier.size(48.dp),
    brush: Brush
) {
    Canvas(modifier = modifier) {
        val sw = size.minDimension * 0.11f
        val pad = sw * 1.1f
        drawArc(
            brush = brush,
            startAngle = -52f,
            sweepAngle = 284f,
            useCenter = false,
            topLeft = Offset(pad, pad),
            size = Size(size.width - pad * 2f, size.height - pad * 2f),
            style = Stroke(width = sw, cap = StrokeCap.Round)
        )
        drawLine(
            brush = brush,
            start = Offset(size.width / 2f, pad * 0.45f),
            end = Offset(size.width / 2f, size.height * 0.48f),
            strokeWidth = sw,
            cap = StrokeCap.Round
        )
    }
}
