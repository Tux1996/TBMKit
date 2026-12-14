package com.techbymoe.tbmkit.showcase

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.showcase.components.TBMComponentsTabScreen
import com.techbymoe.tbmkit.showcase.effects.TBMEffectsTabScreen
import com.techbymoe.tbmkit.showcase.layouts.TBMLayoutsTabScreen
import com.techbymoe.tbmkit.showcase.playground.TBMPlaygroundTabScreen
import com.techbymoe.tbmkit.icons.TBMIcon
import com.techbymoe.tbmkit.icons.TBMIcons
import com.techbymoe.tbmkit.navigation.tab.TBMFloatingTabBar
import com.techbymoe.tbmkit.navigation.tab.TBMTabItem

/** The five tabs the spec calls for — the real showcase, not the per-phase dev harness. */
private enum class TBMShowcaseTab { Components, Layouts, Effects, Playground, Settings }

/**
 * TBMKit Showcase — TechByMoe's demonstration app, built entirely from
 * TBMKit's own components. Replaces the per-phase dev harness
 * ([TBMDevHarnessRoot], still reachable from Settings) as the real,
 * polished entry point the spec's section 21 describes.
 */
@Composable
fun TBMShowcaseApp(prefs: TBMShowcasePreferences) {
    var tab by remember { mutableStateOf(TBMShowcaseTab.Components) }
    val colors = TBMTheme.colors

    fun tabTint(selected: Boolean): Color = if (selected) colors.accent else colors.secondaryLabel

    val tabs = listOf(
        TBMTabItem(TBMShowcaseTab.Components, "Components") { selected ->
            TBMIcon(TBMIcons.Development.Code, size = 24.dp, tint = tabTint(selected))
        },
        TBMTabItem(TBMShowcaseTab.Layouts, "Layouts") { selected ->
            TBMIcon(TBMIcons.Files.Folder, size = 24.dp, tint = tabTint(selected))
        },
        TBMTabItem(TBMShowcaseTab.Effects, "Effects") { selected ->
            TBMIcon(TBMIcons.Productivity.Star, size = 24.dp, tint = tabTint(selected))
        },
        TBMTabItem(TBMShowcaseTab.Playground, "Playground") { selected ->
            TBMIcon(TBMIcons.Development.Terminal, size = 24.dp, tint = tabTint(selected))
        },
        TBMTabItem(TBMShowcaseTab.Settings, "Settings") { selected ->
            TBMIcon(TBMIcons.SystemSettings.Gear, size = 24.dp, tint = tabTint(selected))
        },
    )

    // A floating pill tab bar (spec section 7's "floating glass tab bars"),
    // not TBMTabView's own docked-flush TBMTabBar: inset from both edges in
    // its own bottom strip rather than spanning full width, so it genuinely
    // reads as floating above the app background instead of just another
    // edge-to-edge bar.
    Column(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.weight(1f)) {
            when (tab) {
                TBMShowcaseTab.Components -> TBMComponentsTabScreen()
                TBMShowcaseTab.Layouts -> TBMLayoutsTabScreen()
                TBMShowcaseTab.Effects -> TBMEffectsTabScreen()
                TBMShowcaseTab.Playground -> TBMPlaygroundTabScreen()
                TBMShowcaseTab.Settings -> TBMSettingsTabScreen(prefs)
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(colors.background)
                .padding(horizontal = TBMTheme.spacing.xl, vertical = TBMTheme.spacing.sm),
            contentAlignment = Alignment.Center,
        ) {
            TBMFloatingTabBar(items = tabs, selected = tab, onSelectedChange = { tab = it })
        }
    }
}
