package com.techbymoe.tbmkit.navigation.toolbar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.containers.divider.TBMDivider
import com.techbymoe.tbmkit.containers.divider.TBMDividerOrientation
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.effects.glass.tbmGlassEffect
import com.techbymoe.tbmkit.effects.material.TBMMaterialThickness

/**
 * SwiftUI's `.toolbar { ... }` bottom bar — a leading and a trailing
 * [TBMToolbarItemGroup] on a real backdrop-blurred surface, matching
 * iOS's own `.toolbarBackground(.ultraThinMaterial, for: .bottomBar)`.
 * For that blur to show anything, [content] (the screen's own scrollable
 * body) must be placed so it actually scrolls *underneath* this bar —
 * the same `TBMGlassContainer`/`backdrop`+`content` split
 * [com.techbymoe.tbmkit.navigation.tab.TBMFloatingTabBar] documents, not
 * a column where the toolbar docks in its own space below the content.
 * Outside a `TBMGlassContainer`, [Modifier.tbmGlassEffect] falls back to
 * an opaque tint rather than a see-through flat color — see
 * docs/limitations.md.
 */
@Composable
fun TBMToolbar(
    modifier: Modifier = Modifier,
    leading: List<TBMToolbarItem> = emptyList(),
    trailing: List<TBMToolbarItem> = emptyList(),
    glassTint: Color = TBMTheme.colors.secondaryBackground,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        TBMDivider(orientation = TBMDividerOrientation.Horizontal)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .tbmGlassEffect(shape = RectangleShape, thickness = TBMMaterialThickness.Regular, tint = glassTint)
                .padding(horizontal = TBMTheme.spacing.lg, vertical = TBMTheme.spacing.sm),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            TBMToolbarItemGroup(items = leading)
            TBMToolbarItemGroup(items = trailing)
        }
    }
}
