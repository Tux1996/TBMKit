package com.techbymoe.tbmkit.showcase

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.containers.list.TBMListRow
import com.techbymoe.tbmkit.containers.list.TBMSection
import com.techbymoe.tbmkit.controls.segmented.TBMSegmentedControl
import com.techbymoe.tbmkit.controls.toggle.TBMToggle
import com.techbymoe.tbmkit.core.accessibility.tbmSemantics
import com.techbymoe.tbmkit.core.colors.TBMColor
import com.techbymoe.tbmkit.core.colors.TBMDynamicColor
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMAppearance
import com.techbymoe.tbmkit.core.theme.TBMDesignStyle
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.navigation.bar.TBMLargeTitleNavigationBar

private data class AccentOption(val name: String, val color: TBMDynamicColor)

private val AccentOptions = listOf(
    AccentOption("Blue", TBMColor.SystemBlue),
    AccentOption("Green", TBMColor.SystemGreen),
    AccentOption("Orange", TBMColor.SystemOrange),
    AccentOption("Pink", TBMColor.SystemPink),
    AccentOption("Purple", TBMColor.SystemPurple),
    AccentOption("Teal", TBMColor.SystemTeal),
    AccentOption("Indigo", TBMColor.SystemIndigo),
)

/**
 * The real Settings tab — every row here mutates [prefs], which
 * `MainActivity` feeds straight into the live `TBMTheme(...)` wrapping the
 * whole app, so every toggle here re-themes the entire showcase
 * immediately, not just this screen.
 */
@Composable
fun TBMSettingsTabScreen(prefs: TBMShowcasePreferences) {
    val colors = TBMTheme.colors

    Column(modifier = Modifier.fillMaxSize()) {
        TBMLargeTitleNavigationBar(title = "Settings", collapseFraction = 0f)

        LazyColumn(
            modifier = Modifier.fillMaxSize().background(colors.groupedBackground),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(vertical = TBMTheme.spacing.lg),
            verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.lg),
        ) {
            item {
                TBMSection(header = "Appearance", rows = listOf({
                    Column(
                        modifier = Modifier.fillMaxSize().padding(horizontal = TBMTheme.spacing.lg, vertical = TBMTheme.spacing.sm),
                    ) {
                        TBMSegmentedControl(
                            items = TBMAppearance.entries.toList(),
                            selected = prefs.appearance,
                            onSelectedChange = { prefs.appearance = it },
                        ) { option ->
                            TBMText(
                                text = when (option) {
                                    TBMAppearance.System -> "System"
                                    TBMAppearance.Light -> "Light"
                                    TBMAppearance.Dark -> "Dark"
                                },
                                style = TBMTheme.typography.footnote,
                            )
                        }
                    }
                }))
            }

            item {
                TBMSection(
                    header = "Design style",
                    footer = "Classic matches traditional SwiftUI chrome. Glass uses TBMKit's real backdrop-blur glass engine (Phase 6) wherever a surface supports it.",
                    rows = listOf({
                        Column(
                            modifier = Modifier.fillMaxSize().padding(horizontal = TBMTheme.spacing.lg, vertical = TBMTheme.spacing.sm),
                        ) {
                            TBMSegmentedControl(
                                items = TBMDesignStyle.entries.toList(),
                                selected = prefs.designStyle,
                                onSelectedChange = { prefs.designStyle = it },
                            ) { option ->
                                TBMText(
                                    text = when (option) {
                                        TBMDesignStyle.Classic -> "Classic"
                                        TBMDesignStyle.Glass -> "Glass"
                                    },
                                    style = TBMTheme.typography.footnote,
                                )
                            }
                        }
                    }),
                )
            }

            item {
                TBMSection(
                    header = "Accent color",
                    rows = listOf({
                        Row(
                            modifier = Modifier.fillMaxSize().padding(horizontal = TBMTheme.spacing.lg, vertical = TBMTheme.spacing.md),
                            horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.md),
                        ) {
                            AccentOptions.forEach { option ->
                                AccentSwatch(
                                    option = option,
                                    selected = prefs.accentColor == option.color,
                                    onClick = { prefs.accentColor = option.color },
                                )
                            }
                        }
                    }),
                )
            }

            item {
                TBMSection(
                    header = "Interaction",
                    rows = listOf(
                        {
                            TBMListRow(
                                title = "Haptic feedback",
                                trailing = { TBMToggle(checked = prefs.hapticsEnabled, onCheckedChange = { prefs.hapticsEnabled = it }) },
                            )
                        },
                        {
                            TBMListRow(
                                title = "Animations",
                                trailing = { TBMToggle(checked = prefs.animationsEnabled, onCheckedChange = { prefs.animationsEnabled = it }) },
                            )
                        },
                        {
                            TBMListRow(
                                title = "Reduce transparency",
                                subtitle = "Replaces glass/blur surfaces with a solid fill",
                                trailing = { TBMToggle(checked = prefs.reducedTransparency, onCheckedChange = { prefs.reducedTransparency = it }) },
                            )
                        },
                        {
                            TBMListRow(
                                title = "Bold text",
                                trailing = { TBMToggle(checked = prefs.boldTextEnabled, onCheckedChange = { prefs.boldTextEnabled = it }) },
                            )
                        },
                    ),
                )
            }

            item {
                TBMSection(
                    header = "About",
                    rows = listOf(
                        { TBMListRow(title = "Library version", trailing = { TBMText("1.0.0-dev", style = TBMTheme.typography.body, color = colors.secondaryLabel) }) },
                        { TBMListRow(title = "Developer", trailing = { TBMText("TechByMoe", style = TBMTheme.typography.body, color = colors.secondaryLabel) }) },
                        {
                            TBMListRow(
                                title = "Documentation",
                                subtitle = "README.md, TASKS.md, docs/limitations.md in the repository",
                            )
                        },
                    ),
                )
            }

            item {
                TBMSection(
                    header = "Developer",
                    footer = "Reaches the per-phase verification screens built up over Phases 1-6, kept for re-testing an individual phase in isolation.",
                    rows = listOf({
                        TBMListRow(
                            title = "Developer phase harness",
                            trailing = { TBMToggle(checked = prefs.showDevHarness, onCheckedChange = { prefs.showDevHarness = it }) },
                        )
                    }),
                )
            }
        }
    }
}

@Composable
private fun AccentSwatch(option: AccentOption, selected: Boolean, onClick: () -> Unit) {
    val isDark = TBMTheme.colors.isDark
    val swatchColor = option.color.resolve(isDark)
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(androidx.compose.foundation.shape.CircleShape)
                .background(swatchColor)
                .then(
                    if (selected) {
                        Modifier.border(2.dp, TBMTheme.colors.label, androidx.compose.foundation.shape.CircleShape)
                    } else {
                        Modifier
                    },
                )
                .tbmSemantics(role = Role.Button, contentDescription = "${option.name} accent", stateDescription = if (selected) "Selected" else null)
                .tbmPressable(contentDescription = option.name, onClick = onClick),
        )
        TBMText(option.name, style = TBMTheme.typography.caption2)
    }
}
