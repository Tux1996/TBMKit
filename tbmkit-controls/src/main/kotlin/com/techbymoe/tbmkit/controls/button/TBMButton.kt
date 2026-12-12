package com.techbymoe.tbmkit.controls.button

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.TBMControlSize
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.shapes.TBMShapes
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.LocalTBMContentColor
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `Button` — the state-hoisted, content-slot base every other
 * TBMKit button convenience (the `text:` overload below, `TBMIconButton`,
 * `TBMLabelButton`) builds on. [style] drives the fill/content colors
 * ([tbmButtonVisuals]); [shape] and [size] drive the corner radius and
 * metrics. Press feedback (scale + opacity) and disabled dimming come from
 * [com.techbymoe.tbmkit.core.modifiers.tbmPressable].
 */
@Composable
fun TBMButton(
    modifier: Modifier = Modifier,
    style: TBMButtonStyle = TBMButtonStyle.Automatic,
    shape: TBMButtonShape = TBMButtonShape.Automatic,
    size: TBMControlSize = TBMControlSize.Regular,
    enabled: Boolean = true,
    contentDescription: String? = null,
    onClick: () -> Unit,
    content: @Composable RowScope.() -> Unit,
) {
    val colors = TBMTheme.colors
    val visuals = remember(style, colors) { tbmButtonVisuals(style, colors) }
    val resolvedShape = resolveButtonShape(shape, size, TBMTheme.shapes)
    val isCircle = shape == TBMButtonShape.Circle

    Row(
        modifier = modifier
            .graphicsLayer { alpha = if (enabled) 1f else 0.4f }
            .defaultMinSize(minHeight = size.height)
            .then(if (isCircle) Modifier.size(size.height) else Modifier)
            .clip(resolvedShape)
            .background(visuals.background, resolvedShape)
            .tbmPressable(enabled = enabled, contentDescription = contentDescription, onClick = onClick)
            .padding(horizontal = if (isCircle) 0.dp else size.horizontalPadding),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        CompositionLocalProvider(LocalTBMContentColor provides visuals.content) {
            content()
        }
    }
}

/**
 * The text-label convenience overload — the one shown in the spec's own
 * example (`TBMButton(text = "Continue", style = ..., size = ..., shape =
 * ..., onClick = { ... })`).
 */
@Composable
fun TBMButton(
    text: String,
    modifier: Modifier = Modifier,
    style: TBMButtonStyle = TBMButtonStyle.Automatic,
    shape: TBMButtonShape = TBMButtonShape.Automatic,
    size: TBMControlSize = TBMControlSize.Regular,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    TBMButton(
        modifier = modifier,
        style = style,
        shape = shape,
        size = size,
        enabled = enabled,
        contentDescription = null,
        onClick = onClick,
    ) {
        TBMText(text = text, style = tbmButtonTextStyle(size))
    }
}

/**
 * The label-text style a button of [size] uses by default — a starting
 * reference mapping (mini → caption1 … extraLarge → title3), subject to
 * tuning once compared against real iOS screenshots per the parity
 * checklist (spec section 22).
 */
@Composable
internal fun tbmButtonTextStyle(size: TBMControlSize): TextStyle = when (size) {
    TBMControlSize.Mini -> TBMTheme.typography.caption1
    TBMControlSize.Small -> TBMTheme.typography.footnote
    TBMControlSize.Regular -> TBMTheme.typography.body
    TBMControlSize.Large -> TBMTheme.typography.headline
    TBMControlSize.ExtraLarge -> TBMTheme.typography.title3
}

private fun resolveButtonShape(shape: TBMButtonShape, size: TBMControlSize, shapes: TBMShapes): Shape = when (shape) {
    // Real iOS buttons — bordered, borderedProminent, tinted, glass, at
    // every control size — default to a full capsule, not a modest
    // rounded rectangle; a fixed-radius corner looks "squared off" next
    // to the real system button it's standing in for. `RoundedRectangle`
    // stays available below for a call site that explicitly wants that
    // squarer look instead.
    TBMButtonShape.Automatic, TBMButtonShape.Capsule -> shapes.capsule
    TBMButtonShape.Circle -> CircleShape
    TBMButtonShape.RoundedRectangle -> when (size) {
        TBMControlSize.Mini, TBMControlSize.Small -> shapes.small
        TBMControlSize.Regular -> shapes.medium
        TBMControlSize.Large -> shapes.large
        TBMControlSize.ExtraLarge -> shapes.extraLarge
    }
}
