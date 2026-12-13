package com.techbymoe.tbmkit.graphics.shapes

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.shapes.TBMCapsuleShape
import com.techbymoe.tbmkit.core.shapes.TBMContinuousRoundedCornerShape
import com.techbymoe.tbmkit.core.shapes.TBMUnevenRoundedCornerShape
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `Rectangle()` — a plain fillable/strokable rect, built from a
 * sized [Box] rather than a stock Android drawable. [fill] defaults to the
 * current accent so `TBMRectangle()` alone renders something visible, the
 * same way SwiftUI's shapes default to the foreground style.
 */
@Composable
fun TBMRectangle(
    modifier: Modifier = Modifier,
    fill: Brush = SolidColor(TBMTheme.colors.accent),
    strokeColor: Color? = null,
    strokeWidth: Dp = 1.dp,
) = TBMShapeBox(modifier, androidx.compose.ui.graphics.RectangleShape, fill, strokeColor, strokeWidth)

/** SwiftUI's `RoundedRectangle` using TBMKit's continuous (superellipse) corner curve. */
@Composable
fun TBMRoundedRectangle(
    cornerRadius: Dp,
    modifier: Modifier = Modifier,
    fill: Brush = SolidColor(TBMTheme.colors.accent),
    strokeColor: Color? = null,
    strokeWidth: Dp = 1.dp,
) = TBMShapeBox(modifier, TBMContinuousRoundedCornerShape(cornerRadius), fill, strokeColor, strokeWidth)

/** SwiftUI's `UnevenRoundedRectangle` — independent per-corner radii. */
@Composable
fun TBMUnevenRoundedRectangle(
    topLeading: Dp = 0.dp,
    topTrailing: Dp = 0.dp,
    bottomLeading: Dp = 0.dp,
    bottomTrailing: Dp = 0.dp,
    modifier: Modifier = Modifier,
    fill: Brush = SolidColor(TBMTheme.colors.accent),
    strokeColor: Color? = null,
    strokeWidth: Dp = 1.dp,
) = TBMShapeBox(
    modifier,
    TBMUnevenRoundedCornerShape(topLeading, topTrailing, bottomLeading, bottomTrailing),
    fill,
    strokeColor,
    strokeWidth,
)

/** SwiftUI's `Circle()` — a true circle (not an ellipse constrained to a square frame's aspect). */
@Composable
fun TBMCircle(
    modifier: Modifier = Modifier,
    fill: Brush = SolidColor(TBMTheme.colors.accent),
    strokeColor: Color? = null,
    strokeWidth: Dp = 1.dp,
) = TBMShapeBox(modifier, androidx.compose.foundation.shape.CircleShape, fill, strokeColor, strokeWidth)

/** SwiftUI's `Ellipse()` — fills its frame's full bounding box, circular only when that frame is square. */
@Composable
fun TBMEllipse(
    modifier: Modifier = Modifier,
    fill: Brush = SolidColor(TBMTheme.colors.accent),
    strokeColor: Color? = null,
    strokeWidth: Dp = 1.dp,
) = TBMShapeBox(modifier, TBMEllipseShape, fill, strokeColor, strokeWidth)

/** SwiftUI's `Capsule()` — a stadium shape, fully rounded ends regardless of aspect ratio. */
@Composable
fun TBMCapsule(
    modifier: Modifier = Modifier,
    fill: Brush = SolidColor(TBMTheme.colors.accent),
    strokeColor: Color? = null,
    strokeWidth: Dp = 1.dp,
) = TBMShapeBox(modifier, TBMCapsuleShape, fill, strokeColor, strokeWidth)

@Composable
private fun TBMShapeBox(
    modifier: Modifier,
    shape: Shape,
    fill: Brush,
    strokeColor: Color?,
    strokeWidth: Dp,
) {
    Box(
        modifier = modifier
            .clip(shape)
            .background(fill)
            .let { if (strokeColor != null) it.border(strokeWidth, strokeColor, shape) else it },
    )
}

/** An ellipse inscribed in its own frame — SwiftUI's `Ellipse()`, distinct from [androidx.compose.foundation.shape.CircleShape] which forces a circle regardless of the frame's aspect. */
private val TBMEllipseShape: Shape = object : Shape {
    override fun createOutline(
        size: androidx.compose.ui.geometry.Size,
        layoutDirection: androidx.compose.ui.unit.LayoutDirection,
        density: androidx.compose.ui.unit.Density,
    ): androidx.compose.ui.graphics.Outline {
        val path = androidx.compose.ui.graphics.Path().apply {
            addOval(androidx.compose.ui.geometry.Rect(androidx.compose.ui.geometry.Offset.Zero, size))
        }
        return androidx.compose.ui.graphics.Outline.Generic(path)
    }
}
