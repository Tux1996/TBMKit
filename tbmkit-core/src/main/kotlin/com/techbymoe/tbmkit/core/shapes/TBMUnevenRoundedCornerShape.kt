package com.techbymoe.tbmkit.core.shapes

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.sin

/**
 * Like [TBMContinuousRoundedCornerShape], but each corner takes its own
 * radius — SwiftUI's `UnevenRoundedRectangle`. Useful for chrome rounded
 * on only some corners, such as a bottom sheet's top edge. [topLeading] and
 * [topTrailing] follow layout direction the way SwiftUI's own leading/
 * trailing corner radii do, swapping to physical left/right under RTL.
 */
class TBMUnevenRoundedCornerShape(
    private val topLeading: Dp,
    private val topTrailing: Dp,
    private val bottomLeading: Dp,
    private val bottomTrailing: Dp,
    private val smoothness: Float = 3f,
    private val segmentsPerCorner: Int = 20,
) : Shape {

    override fun createOutline(
        size: androidx.compose.ui.geometry.Size,
        layoutDirection: LayoutDirection,
        density: Density,
    ): Outline {
        val maxRadius = min(size.width, size.height) / 2f
        val (topLeftDp, topRightDp) = if (layoutDirection == LayoutDirection.Ltr) {
            topLeading to topTrailing
        } else {
            topTrailing to topLeading
        }
        val (bottomLeftDp, bottomRightDp) = if (layoutDirection == LayoutDirection.Ltr) {
            bottomLeading to bottomTrailing
        } else {
            bottomTrailing to bottomLeading
        }

        val topLeft = with(density) { topLeftDp.toPx() }.coerceIn(0f, maxRadius)
        val topRight = with(density) { topRightDp.toPx() }.coerceIn(0f, maxRadius)
        val bottomLeft = with(density) { bottomLeftDp.toPx() }.coerceIn(0f, maxRadius)
        val bottomRight = with(density) { bottomRightDp.toPx() }.coerceIn(0f, maxRadius)

        if (topLeft <= 0f && topRight <= 0f && bottomLeft <= 0f && bottomRight <= 0f) {
            return Outline.Rectangle(Rect(Offset.Zero, size))
        }

        val w = size.width
        val h = size.height
        val path = Path()

        path.moveTo(topLeft, 0f)
        path.lineTo(w - topRight, 0f)
        for (p in quarter(topRight, smoothness, segmentsPerCorner)) path.lineTo(w - topRight + p.y, topRight - p.x)

        path.lineTo(w, h - bottomRight)
        for (p in quarter(bottomRight, smoothness, segmentsPerCorner)) path.lineTo(w - bottomRight + p.x, h - bottomRight + p.y)

        path.lineTo(bottomLeft, h)
        for (p in quarter(bottomLeft, smoothness, segmentsPerCorner)) path.lineTo(bottomLeft - p.y, h - bottomLeft + p.x)

        path.lineTo(0f, topLeft)
        for (p in quarter(topLeft, smoothness, segmentsPerCorner)) path.lineTo(topLeft - p.x, topLeft - p.y)

        path.close()
        return Outline.Generic(path)
    }

    companion object {
        /** See [TBMContinuousRoundedCornerShape]'s identical helper for the NaN-at-zero-radius pitfall this guards against. */
        private fun quarter(r: Float, n: Float, segments: Int): List<Offset> {
            if (r <= 0f) return emptyList()
            val points = ArrayList<Offset>(segments)
            for (i in 1..segments) {
                val theta = (PI.toFloat() / 2f) * (i / segments.toFloat())
                val x = r * cos(theta).coerceIn(0f, 1f).pow(2f / n)
                val y = r * sin(theta).coerceIn(0f, 1f).pow(2f / n)
                points.add(Offset(x, y))
            }
            return points
        }
    }
}
