package com.techbymoe.tbmkit.graphics.gradient

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.LinearGradientShader
import androidx.compose.ui.graphics.RadialGradientShader
import androidx.compose.ui.graphics.Shader
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.SweepGradientShader
import androidx.compose.ui.graphics.TileMode

/**
 * SwiftUI's `LinearGradient` — [start] and [end] are given as [TBMUnitPoint]
 * fractions of the drawn area (SwiftUI's own `UnitPoint` convention), not
 * pixels, so the same gradient definition works at any size. Compose's own
 * `Brush.linearGradient` only accepts pixel [Offset]s fixed at creation
 * time, which would only resolve correctly for a 1×1px view — this builds
 * a [ShaderBrush] instead, which resolves the fraction against the real
 * [Size] at draw time.
 */
fun TBMLinearGradient(
    colors: List<Color>,
    start: TBMUnitPoint = TBMUnitPoint.TopLeading,
    end: TBMUnitPoint = TBMUnitPoint.BottomTrailing,
): Brush = object : ShaderBrush() {
    override fun createShader(size: Size): Shader = LinearGradientShader(
        from = Offset(start.x * size.width, start.y * size.height),
        to = Offset(end.x * size.width, end.y * size.height),
        colors = colors,
        tileMode = TileMode.Clamp,
    )
}

/** SwiftUI's `RadialGradient` — colors radiating from [center] out to [radius] (a fraction of the shortest side), resolved against real size the same way as [TBMLinearGradient]. */
fun TBMRadialGradient(
    colors: List<Color>,
    center: TBMUnitPoint = TBMUnitPoint.Center,
    radius: Float = 0.5f,
): Brush = object : ShaderBrush() {
    override fun createShader(size: Size): Shader = RadialGradientShader(
        center = Offset(center.x * size.width, center.y * size.height),
        radius = radius * minOf(size.width, size.height),
        colors = colors,
        tileMode = TileMode.Clamp,
    )
}

/** SwiftUI's `AngularGradient` — a sweep/conic gradient around [center], resolved against real size the same way as [TBMLinearGradient]. */
fun TBMAngularGradient(
    colors: List<Color>,
    center: TBMUnitPoint = TBMUnitPoint.Center,
): Brush = object : ShaderBrush() {
    override fun createShader(size: Size): Shader = SweepGradientShader(
        center = Offset(center.x * size.width, center.y * size.height),
        colors = colors,
    )
}

/**
 * SwiftUI's `UnitPoint` — a gradient anchor expressed as a fraction of the
 * drawn area (`0f..1f` on each axis) rather than a pixel offset, so the
 * same gradient definition works at any size.
 */
data class TBMUnitPoint(val x: Float, val y: Float) {
    companion object {
        val TopLeading = TBMUnitPoint(0f, 0f)
        val Top = TBMUnitPoint(0.5f, 0f)
        val TopTrailing = TBMUnitPoint(1f, 0f)
        val Leading = TBMUnitPoint(0f, 0.5f)
        val Center = TBMUnitPoint(0.5f, 0.5f)
        val Trailing = TBMUnitPoint(1f, 0.5f)
        val BottomLeading = TBMUnitPoint(0f, 1f)
        val Bottom = TBMUnitPoint(0.5f, 1f)
        val BottomTrailing = TBMUnitPoint(1f, 1f)
    }
}
