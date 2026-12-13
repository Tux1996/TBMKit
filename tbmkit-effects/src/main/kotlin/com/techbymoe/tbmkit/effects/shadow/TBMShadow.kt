package com.techbymoe.tbmkit.effects.shadow

import androidx.compose.foundation.border
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.Dp

/**
 * SwiftUI's `.shadow(color:radius:x:y:)` — Compose UI's own `Modifier.shadow`
 * (Compose Foundation/UI, not Material) with iOS-appropriate default colors
 * (soft black at low opacity, not the stock Android default) so call sites
 * consume a theme-consistent default rather than passing raw colors.
 */
fun Modifier.tbmShadow(
    elevation: Dp,
    shape: Shape = RectangleShape,
    ambientColor: Color = Color.Black.copy(alpha = 0.20f),
    spotColor: Color = Color.Black.copy(alpha = 0.20f),
): Modifier = this.shadow(
    elevation = elevation,
    shape = shape,
    clip = false,
    ambientColor = ambientColor,
    spotColor = spotColor,
)

/** SwiftUI's `Shape.border` with a gradient brush — Compose Foundation's own `Modifier.border`, under a `TBM`-prefixed name for API consistency. */
fun Modifier.tbmGradientBorder(
    brush: Brush,
    width: Dp,
    shape: Shape,
): Modifier = this.border(width = width, brush = brush, shape = shape)
