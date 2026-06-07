package com.mirza.digitalwallet.ui.welcome

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import com.mirza.digitalwallet.ui.theme.TkxelBlue
import kotlin.math.cos
import kotlin.math.sin

/**
 * Light, airy gradient backdrop tinted with the TKXEL brand blue, fading to white,
 * with a soft top-right glow and a few translucent hexagons. Shapes are vector-drawn
 * so they stay crisp on any density.
 */
private val SkyTint = Color(0xFFEAF0FF)
private val MistTint = Color(0xFFF5F8FF)
private val PaperWhite = Color(0xFFFFFFFF)

@Composable
fun WelcomeBackground(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    0f to SkyTint,
                    0.45f to MistTint,
                    1f to PaperWhite,
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Soft brand-blue glow, top-right.
            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(TkxelBlue.copy(alpha = 0.10f), Color.Transparent),
                    center = Offset(w * 0.85f, h * 0.12f),
                    radius = w * 0.9f,
                )
            )

            // Large hexagon, top-right.
            drawPath(
                path = hexagonPath(Offset(w * 0.78f, h * 0.22f), w * 0.30f),
                color = TkxelBlue.copy(alpha = 0.10f),
            )
            // Medium hexagon, overlapping below it.
            drawPath(
                path = hexagonPath(Offset(w * 0.92f, h * 0.40f), w * 0.22f),
                color = TkxelBlue.copy(alpha = 0.08f),
            )
            // Small accent hexagon, upper area.
            drawPath(
                path = hexagonPath(Offset(w * 0.55f, h * 0.12f), w * 0.16f),
                color = TkxelBlue.copy(alpha = 0.06f),
            )
        }
        content()
    }
}

private fun hexagonPath(center: Offset, radius: Float): Path {
    val path = Path()
    for (i in 0 until 6) {
        // Flat-top-ish hexagon; start at -90deg and step 60deg.
        val angle = (-90f + i * 60f) * (PI / 180f)
        val x = center.x + radius * cos(angle)
        val y = center.y + radius * sin(angle)
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    return path
}

private const val PI = 3.1415927f
