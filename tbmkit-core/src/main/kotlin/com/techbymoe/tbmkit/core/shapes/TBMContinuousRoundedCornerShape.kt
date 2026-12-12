package com.techbymoe.tbmkit.core.shapes

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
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
 * A rounded-rectangle [Shape] whose corners follow a superellipse (Lamé
 * curve) instead of a plain circular arc, so the curvature eases in and
 * out the way iOS's "continuous" corner style (`UIBezierPath`'s
 * `.continuous` corner curve, used throughout SwiftUI chrome) reads
 * visually — flatter near the corner tip, rounder through the middle of
 * the turn.
 *
 * This is a documented mathematical approximation (a quarter-superellipse
 * per corner, `(x/r)^n + (y/r)^n = 1`), not a reverse-engineered copy of
 * Apple's private Bézier construction; [smoothness] trades how close to a
 * plain circle (`1f`) versus how "squared-off-then-round" (higher values)
 * the curve reads. The default of `3f` is a starting point for visual
 * comparison against real iOS screenshots, per the parity checklist.
 */
class TBMContinuousRoundedCornerShape(
    private val cornerRadius: Dp,
    private val smoothness: Float = 3f,
    private val segmentsPerCorner: Int = 20,
) : Shape {

    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density,
    ): Outline {
        val radiusPx = with(density) {
            min(cornerRadius.toPx(), min(size.width, size.height) / 2f)
        }
        if (radiusPx <= 0f) {
            return Outline.Rectangle(androidx.compose.ui.geometry.Rect(Offset.Zero, size))
        }

        val path = Path()
        val w = size.width
        val h = size.height
        val r = radiusPx
        val quarter = superellipseQuarter(r, smoothness, segmentsPerCorner)

        // Top-right corner: curve from (w - r, 0) to (w, r).
        path.moveTo(r, 0f)
        path.lineTo(w - r, 0f)
        for (p in quarter) path.lineTo(w - r + p.y, r - p.x)

        // Bottom-right corner: curve from (w, h - r) to (w - r, h).
        path.lineTo(w, h - r)
        for (p in quarter) path.lineTo(w - r + p.x, h - r + p.y)

        // Bottom-left corner: curve from (r, h) to (0, h - r).
        path.lineTo(r, h)
        for (p in quarter) path.lineTo(r - p.y, h - r + p.x)

        // Top-left corner: curve from (0, r) to (r, 0).
        path.lineTo(0f, r)
        for (p in quarter) path.lineTo(r - p.x, r - p.y)

        path.close()
        return Outline.Generic(path)
    }

    companion object {
        /**
         * One quarter-superellipse, sampled from `(r, 0)` to `(0, r)`
         * (relative offsets), for a corner of radius [r] and exponent [n].
         * Cached per (r, n, segments) by the caller if needed — kept
         * simple here since corner counts per frame are small.
         */
        private fun superellipseQuarter(r: Float, n: Float, segments: Int): List<Offset> {
            val points = ArrayList<Offset>(segments)
            for (i in 1..segments) {
                val theta = (PI.toFloat() / 2f) * (i / segments.toFloat())
                // cos/sin are mathematically in [0, 1] over this range, but
                // float rounding of theta can push cos(theta) just below
                // zero at the π/2 end (and sin similarly near 0) — raising
                // a negative base to a fractional exponent yields NaN, which
                // silently makes the whole Path degenerate. Clamp first.
                val x = r * cos(theta).coerceIn(0f, 1f).pow(2f / n)
                val y = r * sin(theta).coerceIn(0f, 1f).pow(2f / n)
                points.add(Offset(x, y))
            }
            return points
        }
    }
}
