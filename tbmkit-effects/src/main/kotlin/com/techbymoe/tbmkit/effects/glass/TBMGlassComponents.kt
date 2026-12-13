package com.techbymoe.tbmkit.effects.glass

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.shapes.TBMCapsuleShape
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.effects.material.TBMMaterialThickness

/**
 * SwiftUI's generic `.background(Material, in: shape)` — the same
 * mechanism as [tbmGlassEffect], exposed under the spec's "visual effect"
 * naming for callers that want the raw blurred/tinted surface without the
 * "glass" framing (no implied button/card semantics).
 */
fun Modifier.tbmVisualEffect(
    shape: Shape,
    thickness: TBMMaterialThickness = TBMMaterialThickness.Regular,
    tint: Color = Color.White,
): Modifier = this.tbmGlassEffect(shape, thickness, tint)

/** SwiftUI's `.glassEffect()` applied to a plain panel — the base building block [TBMGlassButton]/[TBMGlassCard]/etc. are built from. */
@Composable
fun TBMFrostedGlass(
    modifier: Modifier = Modifier,
    shape: Shape = TBMTheme.shapes.large,
    thickness: TBMMaterialThickness = TBMMaterialThickness.Regular,
    tint: Color = Color.White,
    content: @Composable BoxScope.() -> Unit = {},
) {
    Box(modifier = modifier.tbmGlassEffect(shape, thickness, tint), content = content)
}

/** A capsule glass button — SwiftUI's `.buttonStyle(.glass)`, inside a [TBMGlassContainer]. */
@Composable
fun TBMGlassButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    thickness: TBMMaterialThickness = TBMMaterialThickness.Thin,
) {
    Box(
        modifier = modifier
            .tbmGlassEffect(TBMCapsuleShape, thickness)
            .tbmPressable(contentDescription = text, onClick = onClick)
            .padding(horizontal = TBMTheme.spacing.lg, vertical = TBMTheme.spacing.sm),
        contentAlignment = Alignment.Center,
    ) {
        TBMText(text = text, style = TBMTheme.typography.headline)
    }
}

/** A frosted content card — SwiftUI's `.glassEffect()` applied to a card-shaped panel. */
@Composable
fun TBMGlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = TBMTheme.shapes.large,
    thickness: TBMMaterialThickness = TBMMaterialThickness.Regular,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier = modifier
            .tbmGlassEffect(shape, thickness)
            .padding(TBMTheme.spacing.lg),
        content = content,
    )
}

/** A floating, pill-shaped glass tab bar surface — the real-blur counterpart to `tbmkit-navigation`'s flat-tint `TBMFloatingTabBar` (see docs/limitations.md: wiring these together is a follow-up integration, since `tbmkit-navigation` predates this module). */
@Composable
fun TBMGlassTabBar(
    modifier: Modifier = Modifier,
    thickness: TBMMaterialThickness = TBMMaterialThickness.Thick,
    content: @Composable RowScope.() -> Unit,
) {
    Row(
        modifier = modifier
            .tbmGlassEffect(TBMCapsuleShape, thickness)
            .height(56.dp)
            .padding(horizontal = TBMTheme.spacing.sm),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly,
        content = content,
    )
}

/** A full-width glass toolbar surface — the real-blur counterpart to `tbmkit-navigation`'s flat-tint `TBMToolbar`. */
@Composable
fun TBMGlassToolbar(
    modifier: Modifier = Modifier,
    thickness: TBMMaterialThickness = TBMMaterialThickness.Regular,
    content: @Composable RowScope.() -> Unit,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .tbmGlassEffect(RectangleShape, thickness)
            .height(52.dp)
            .padding(horizontal = TBMTheme.spacing.lg),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        content = content,
    )
}
