package com.techbymoe.tbmkit.showcase.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.controls.button.TBMButton
import com.techbymoe.tbmkit.controls.button.TBMButtonStyle
import com.techbymoe.tbmkit.controls.menu.TBMMenu
import com.techbymoe.tbmkit.controls.menu.TBMMenuItem
import com.techbymoe.tbmkit.controls.segmented.TBMSegmentedControl
import com.techbymoe.tbmkit.controls.slider.TBMSlider
import com.techbymoe.tbmkit.controls.stepper.TBMStepper
import com.techbymoe.tbmkit.controls.toggle.TBMToggle
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

internal val ControlsCatalogEntries: List<TBMComponentCatalogEntry> = listOf(
    TBMComponentCatalogEntry(
        id = "button",
        name = "TBMButton",
        category = "Controls",
        description = "SwiftUI's Button in nine styles (Automatic, Plain, Borderless, Bordered, Bordered Prominent, Tinted, Destructive, Glass, Glass Prominent), four shapes and five control sizes. Every style resolves to a capsule shape by default, matching real iOS buttons.",
        usageCode = """
            TBMButton(
                text = "Continue",
                style = TBMButtonStyle.BorderedProminent,
                onClick = { /* ... */ },
            )
        """.trimIndent(),
        accessibilityNotes = "Exposes Role.Button semantics and a 48dp minimum touch target via Modifier.tbmPressable; disabled state is announced automatically.",
        preview = {
            var tapped by remember { mutableStateOf(0) }
            Column(verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm)) {
                TBMButton(text = "Tapped $tapped times", style = TBMButtonStyle.BorderedProminent, onClick = { tapped++ })
                TBMButton(text = "Tinted", style = TBMButtonStyle.Tinted, onClick = {})
                TBMButton(text = "Destructive", style = TBMButtonStyle.Destructive, onClick = {})
            }
        },
    ),
    TBMComponentCatalogEntry(
        id = "toggle",
        name = "TBMToggle",
        category = "Controls",
        description = "An iOS-style switch, hand-drawn (not a clipped Android Switch) to UIKit's exact 51x31pt track metrics, with a spring-animated thumb.",
        usageCode = """
            TBMToggle(
                checked = isOn,
                onCheckedChange = { isOn = it },
            )
        """.trimIndent(),
        accessibilityNotes = "Announces its checked/unchecked state and toggles via TalkBack's double-tap action.",
        preview = {
            var checked by remember { mutableStateOf(true) }
            TBMToggle(checked = checked, onCheckedChange = { checked = it })
        },
    ),
    TBMComponentCatalogEntry(
        id = "slider",
        name = "TBMSlider",
        category = "Controls",
        description = "SwiftUI's Slider — a continuous value picker with a draggable thumb, drawn entirely on Canvas.",
        usageCode = """
            TBMSlider(
                value = value,
                onValueChange = { value = it },
                valueRange = 0f..100f,
            )
        """.trimIndent(),
        accessibilityNotes = "Supports TalkBack's adjustable gesture (swipe up/down) to change value in fixed increments.",
        preview = {
            var value by remember { mutableFloatStateOf(0.4f) }
            TBMSlider(value = value, onValueChange = { value = it }, modifier = Modifier.fillMaxWidth())
        },
    ),
    TBMComponentCatalogEntry(
        id = "stepper",
        name = "TBMStepper",
        category = "Controls",
        description = "SwiftUI's Stepper — a plus/minus pair for integer values within a range.",
        usageCode = """
            TBMStepper(
                value = count,
                onValueChange = { count = it },
                range = 0..10,
            )
        """.trimIndent(),
        accessibilityNotes = "Each button is independently labeled 'Increment'/'Decrement' for TalkBack.",
        preview = {
            var count by remember { mutableIntStateOf(3) }
            TBMStepper(value = count, onValueChange = { count = it }, range = 0..10)
        },
    ),
    TBMComponentCatalogEntry(
        id = "segmented-control",
        name = "TBMSegmentedControl",
        category = "Controls",
        description = "SwiftUI's segmented Picker style — a sliding selection indicator behind equal-width segments. Best for 2-5 short options (a longer list should use a scrolling row of chips instead, as Phase 6's own showcase learned the hard way).",
        usageCode = """
            TBMSegmentedControl(
                items = listOf("Day", "Week", "Month"),
                selected = selected,
                onSelectedChange = { selected = it },
            ) { TBMText(it) }
        """.trimIndent(),
        accessibilityNotes = "Each segment exposes Role.Tab with a 'Selected' state description for the active one.",
        preview = {
            var selected by remember { mutableStateOf("Day") }
            TBMSegmentedControl(items = listOf("Day", "Week", "Month"), selected = selected, onSelectedChange = { selected = it }) {
                TBMText(it, style = TBMTheme.typography.footnote)
            }
        },
    ),
    TBMComponentCatalogEntry(
        id = "menu",
        name = "TBMMenu",
        category = "Controls",
        description = "SwiftUI's Menu — a button that reveals a list of actions in a real popup anchored just below it.",
        usageCode = """
            TBMMenu(text = "Actions", items = listOf(
                TBMMenuItem(label = "Copy") { /* ... */ },
                TBMMenuItem(label = "Delete", destructive = true) { /* ... */ },
            ))
        """.trimIndent(),
        accessibilityNotes = "The trigger button and each menu item both expose Role.Button semantics.",
        preview = {
            var last by remember { mutableStateOf("—") }
            Column(verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm)) {
                TBMMenu(
                    text = "Actions",
                    items = listOf(
                        TBMMenuItem(label = "Copy") { last = "Copy" },
                        TBMMenuItem(label = "Delete", destructive = true) { last = "Delete" },
                    ),
                )
                TBMText("Last action: $last", style = TBMTheme.typography.footnote)
            }
        },
    ),
)
