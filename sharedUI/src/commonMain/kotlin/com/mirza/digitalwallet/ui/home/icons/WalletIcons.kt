package com.mirza.digitalwallet.ui.home.icons

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.mirza.digitalwallet.ui.home.WalletGlyph
import kotlin.math.cos
import kotlin.math.sin

/**
 * Lightweight vector icons drawn directly on a [Canvas]. This keeps the home screen
 * dependency-free (no Material icons artifact) while staying crisp at any density,
 * matching the hand-drawn approach already used by the welcome background.
 */

private const val PI = 3.1415927f

private fun DrawScope.stroke(width: Float) = Stroke(
    width = width,
    cap = StrokeCap.Round,
    join = StrokeJoin.Round,
)

@Composable
fun WalletGlyphIcon(
    glyph: WalletGlyph,
    color: Color,
    modifier: Modifier = Modifier,
    size: Dp = 22.dp,
) {
    Canvas(modifier = modifier.size(size)) {
        val s = this.size.minDimension
        val sw = s * 0.09f
        when (glyph) {
            WalletGlyph.Star -> drawStar(color, sw)
            WalletGlyph.Chart -> drawChart(color, sw)
            WalletGlyph.Payment -> drawPayment(color, sw)
            WalletGlyph.Investments -> drawInvestments(color, sw)
            WalletGlyph.Cart -> drawCart(color, sw)
            WalletGlyph.Transfer -> drawTransfer(color, sw)
        }
    }
}

@Composable
fun BellIcon(color: Color, modifier: Modifier = Modifier, size: Dp = 24.dp) {
    Canvas(modifier = modifier.size(size)) {
        val s = this.size.minDimension
        val sw = s * 0.08f
        val w = this.size.width
        val h = this.size.height
        val body = Path().apply {
            moveTo(w * 0.26f, h * 0.62f)
            lineTo(w * 0.26f, h * 0.46f)
            // crude rounded bell shape
            cubicTo(w * 0.26f, h * 0.30f, w * 0.40f, h * 0.22f, w * 0.50f, h * 0.22f)
            cubicTo(w * 0.60f, h * 0.22f, w * 0.74f, h * 0.30f, w * 0.74f, h * 0.46f)
            lineTo(w * 0.74f, h * 0.62f)
            lineTo(w * 0.80f, h * 0.70f)
            lineTo(w * 0.20f, h * 0.70f)
            close()
        }
        drawPath(body, color, style = stroke(sw))
        // clapper
        drawLine(color, Offset(w * 0.43f, h * 0.78f), Offset(w * 0.57f, h * 0.78f), strokeWidth = sw, cap = StrokeCap.Round)
    }
}

@Composable
fun PlusIcon(color: Color, modifier: Modifier = Modifier, size: Dp = 16.dp) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val sw = this.size.minDimension * 0.12f
        drawLine(color, Offset(w * 0.5f, h * 0.2f), Offset(w * 0.5f, h * 0.8f), strokeWidth = sw, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.2f, h * 0.5f), Offset(w * 0.8f, h * 0.5f), strokeWidth = sw, cap = StrokeCap.Round)
    }
}

@Composable
fun ArrowUpRightIcon(color: Color, modifier: Modifier = Modifier, size: Dp = 18.dp) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val sw = this.size.minDimension * 0.12f
        drawLine(color, Offset(w * 0.32f, h * 0.68f), Offset(w * 0.66f, h * 0.34f), strokeWidth = sw, cap = StrokeCap.Round)
        val head = Path().apply {
            moveTo(w * 0.40f, h * 0.34f)
            lineTo(w * 0.66f, h * 0.34f)
            lineTo(w * 0.66f, h * 0.60f)
        }
        drawPath(head, color, style = stroke(sw))
    }
}

@Composable
fun ArrowDownLeftIcon(color: Color, modifier: Modifier = Modifier, size: Dp = 18.dp) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val sw = this.size.minDimension * 0.12f
        drawLine(color, Offset(w * 0.66f, h * 0.32f), Offset(w * 0.32f, h * 0.66f), strokeWidth = sw, cap = StrokeCap.Round)
        val head = Path().apply {
            moveTo(w * 0.32f, h * 0.40f)
            lineTo(w * 0.32f, h * 0.66f)
            lineTo(w * 0.58f, h * 0.66f)
        }
        drawPath(head, color, style = stroke(sw))
    }
}

@Composable
fun ChevronRightIcon(color: Color, modifier: Modifier = Modifier, size: Dp = 14.dp) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val sw = this.size.minDimension * 0.14f
        val p = Path().apply {
            moveTo(w * 0.4f, h * 0.25f)
            lineTo(w * 0.65f, h * 0.5f)
            lineTo(w * 0.4f, h * 0.75f)
        }
        drawPath(p, color, style = stroke(sw))
    }
}

enum class NavGlyph { Home, Cards, Transfers, More }

@Composable
fun NavIcon(glyph: NavGlyph, color: Color, modifier: Modifier = Modifier, size: Dp = 24.dp) {
    Canvas(modifier = modifier.size(size)) {
        val s = this.size.minDimension
        val sw = s * 0.08f
        when (glyph) {
            NavGlyph.Home -> drawHome(color, sw)
            NavGlyph.Cards -> drawCards(color, sw)
            NavGlyph.Transfers -> drawTransfers(color, sw)
            NavGlyph.More -> drawMore(color, sw)
        }
    }
}

// ----- glyph drawers -----

private fun DrawScope.drawStar(color: Color, sw: Float) {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val outer = size.minDimension * 0.42f
    val inner = outer * 0.42f
    val path = Path()
    for (i in 0 until 10) {
        val r = if (i % 2 == 0) outer else inner
        val angle = (-90f + i * 36f) * (PI / 180f)
        val x = cx + r * cos(angle)
        val y = cy + r * sin(angle)
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    // Filled star so the badge reads clearly at small sizes.
    drawPath(path, color, style = Fill)
}

private fun DrawScope.drawChart(color: Color, sw: Float) {
    val w = size.width
    val h = size.height
    val base = h * 0.74f
    val barWidth = w * 0.13f
    fun bar(cx: Float, top: Float) = drawRoundRect(
        color = color,
        topLeft = Offset(cx - barWidth / 2f, top),
        size = Size(barWidth, base - top),
        cornerRadius = CornerRadius(barWidth / 2f),
        style = Fill,
    )
    bar(w * 0.30f, h * 0.54f)
    bar(w * 0.50f, h * 0.30f)
    bar(w * 0.70f, h * 0.44f)
    // baseline axis
    drawLine(color, Offset(w * 0.20f, base), Offset(w * 0.80f, base), strokeWidth = sw, cap = StrokeCap.Round)
}

private fun DrawScope.drawPayment(color: Color, sw: Float) {
    val w = size.width
    val h = size.height
    // Database-style stack of discs (the "Payment" tile in the design).
    val left = w * 0.18f
    val ovalW = w * 0.64f
    val ovalH = h * 0.20f
    val top = h * 0.26f
    val bottom = h * 0.70f
    // Connecting sides of the cylinder.
    drawLine(color, Offset(left, top), Offset(left, bottom), strokeWidth = sw, cap = StrokeCap.Round)
    drawLine(color, Offset(left + ovalW, top), Offset(left + ovalW, bottom), strokeWidth = sw, cap = StrokeCap.Round)
    fun disc(cy: Float) = drawOval(
        color = color,
        topLeft = Offset(left, cy - ovalH / 2f),
        size = Size(ovalW, ovalH),
        style = stroke(sw),
    )
    disc(top)
    disc((top + bottom) / 2f)
    disc(bottom)
}

private fun DrawScope.drawInvestments(color: Color, sw: Float) {
    val w = size.width
    val h = size.height
    val line = Path().apply {
        moveTo(w * 0.18f, h * 0.72f)
        lineTo(w * 0.42f, h * 0.50f)
        lineTo(w * 0.56f, h * 0.60f)
        lineTo(w * 0.82f, h * 0.28f)
    }
    drawPath(line, color, style = stroke(sw))
    // Arrow head at the rising end.
    val head = Path().apply {
        moveTo(w * 0.60f, h * 0.28f)
        lineTo(w * 0.82f, h * 0.28f)
        lineTo(w * 0.82f, h * 0.50f)
    }
    drawPath(head, color, style = stroke(sw))
}

private fun DrawScope.drawCart(color: Color, sw: Float) {
    val w = size.width
    val h = size.height
    val p = Path().apply {
        moveTo(w * 0.18f, h * 0.26f)
        lineTo(w * 0.30f, h * 0.26f)
        lineTo(w * 0.38f, h * 0.62f)
        lineTo(w * 0.74f, h * 0.62f)
        lineTo(w * 0.80f, h * 0.36f)
        lineTo(w * 0.32f, h * 0.36f)
    }
    drawPath(p, color, style = stroke(sw))
    drawCircle(color, sw * 0.9f, Offset(w * 0.42f, h * 0.76f))
    drawCircle(color, sw * 0.9f, Offset(w * 0.70f, h * 0.76f))
}

private fun DrawScope.drawTransfer(color: Color, sw: Float) {
    val w = size.width
    val h = size.height
    // downward arrow into a tray
    drawLine(color, Offset(w * 0.5f, h * 0.22f), Offset(w * 0.5f, h * 0.60f), strokeWidth = sw, cap = StrokeCap.Round)
    val head = Path().apply {
        moveTo(w * 0.34f, h * 0.46f)
        lineTo(w * 0.50f, h * 0.62f)
        lineTo(w * 0.66f, h * 0.46f)
    }
    drawPath(head, color, style = stroke(sw))
    drawLine(color, Offset(w * 0.28f, h * 0.74f), Offset(w * 0.72f, h * 0.74f), strokeWidth = sw, cap = StrokeCap.Round)
}

// ----- nav drawers -----

private fun DrawScope.drawHome(color: Color, sw: Float) {
    val w = size.width
    val h = size.height
    val roof = Path().apply {
        moveTo(w * 0.20f, h * 0.50f)
        lineTo(w * 0.50f, h * 0.24f)
        lineTo(w * 0.80f, h * 0.50f)
    }
    drawPath(roof, color, style = stroke(sw))
    val body = Path().apply {
        moveTo(w * 0.28f, h * 0.46f)
        lineTo(w * 0.28f, h * 0.76f)
        lineTo(w * 0.72f, h * 0.76f)
        lineTo(w * 0.72f, h * 0.46f)
    }
    drawPath(body, color, style = stroke(sw))
}

private fun DrawScope.drawCards(color: Color, sw: Float) {
    val w = size.width
    val h = size.height
    drawRoundRect(
        color = color,
        topLeft = Offset(w * 0.22f, h * 0.34f),
        size = Size(w * 0.56f, h * 0.34f),
        cornerRadius = CornerRadius(sw * 1.4f),
        style = stroke(sw),
    )
    drawLine(color, Offset(w * 0.22f, h * 0.46f), Offset(w * 0.78f, h * 0.46f), strokeWidth = sw, cap = StrokeCap.Butt)
}

private fun DrawScope.drawTransfers(color: Color, sw: Float) {
    val w = size.width
    val h = size.height
    fun stack(cy: Float) {
        val p = Path().apply {
            moveTo(w * 0.30f, cy)
            lineTo(w * 0.50f, cy - h * 0.07f)
            lineTo(w * 0.70f, cy)
            lineTo(w * 0.50f, cy + h * 0.07f)
            close()
        }
        drawPath(p, color, style = stroke(sw))
    }
    stack(h * 0.40f)
    stack(h * 0.60f)
}

private fun DrawScope.drawMore(color: Color, sw: Float) {
    val w = size.width
    val h = size.height
    val r = sw * 1.1f
    for (gx in listOf(0.36f, 0.64f)) {
        for (gy in listOf(0.36f, 0.64f)) {
            drawCircle(color, r, Offset(w * gx, h * gy))
        }
    }
}
