package com.techbymoe.tbmkit.navigation.tab

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.effects.glass.tbmGlassEffect
import com.techbymoe.tbmkit.effects.material.TBMMaterialThickness

/**
 * The iOS 18+ floating pill tab bar — icon + label tabs on a real
 * backdrop-blurred capsule surface, inset from the screen edges rather
 * than docked flush like [TBMTabBar]. Must sit inside a `TBMGlassContainer`
 * whose `backdrop` is the content this bar floats over — see that
 * container's own KDoc for why `backdrop` and `content` are separate
 * slots. Outside one, [Modifier.tbmGlassEffect] itself falls back to an
 * opaque tint rather than a see-through flat color standing in for real
 * glass — see docs/limitations.md.
 *
 * [glassTint] and [selectedTint] default to theme colors but can be
 * overridden — e.g. a tab bar floating over a live camera preview (which
 * can be any color behind it) typically wants a fixed dark glass tint
 * and a white-based selected highlight instead of theme-accent ones,
 * the same way a real iOS app's scanner screen does.
 *
 * [horizontalArrangement] defaults to compact, wrap-content spacing
 * (the bar sizes itself to its tabs). Pass a `modifier` of
 * `Modifier.fillMaxWidth()` with [Arrangement.SpaceEvenly] when the bar
 * should instead stretch edge-to-edge to match other full-width chrome
 * above it — e.g. a screen's own control row or zoom slider.
 */
@Composable
fun <T> TBMFloatingTabBar(
    items: List<TBMTabItem<T>>,
    selected: T,
    onSelectedChange: (T) -> Unit,
    modifier: Modifier = Modifier,
    glassTint: Color = TBMTheme.colors.secondaryBackground,
    selectedTint: Color = TBMTheme.colors.accent,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.spacedBy(TBMTheme.spacing.xxs),
) {
    val colors = TBMTheme.colors
    Row(
        modifier = modifier
            .shadow(elevation = 8.dp, shape = TBMTheme.shapes.capsule, clip = false)
            .tbmGlassEffect(shape = TBMTheme.shapes.capsule, thickness = TBMMaterialThickness.Regular, tint = glassTint)
            .padding(horizontal = TBMTheme.spacing.xs, vertical = TBMTheme.spacing.xs),
        horizontalArrangement = horizontalArrangement,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        items.forEach { item ->
            val isSelected = item.value == selected
            Column(
                modifier = Modifier
                    .clip(TBMTheme.shapes.capsule)
                    .background(if (isSelected) selectedTint.copy(alpha = 0.15f) else Color.Transparent)
                    .tbmPressable(contentDescription = item.label, onClick = { onSelectedChange(item.value) })
                    .padding(horizontal = TBMTheme.spacing.sm, vertical = TBMTheme.spacing.xs),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(1.dp),
            ) {
                item.icon(isSelected)
                TBMText(
                    text = item.label,
                    style = TBMTheme.typography.caption2,
                    color = if (isSelected) selectedTint else colors.secondaryLabel,
                )
            }
        }
    }
}
