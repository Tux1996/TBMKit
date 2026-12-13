package com.techbymoe.tbmkit.showcase.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.containers.card.TBMCard
import com.techbymoe.tbmkit.containers.divider.TBMDivider
import com.techbymoe.tbmkit.containers.group.TBMGroupBox
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.inputs.otp.TBMOTPField
import com.techbymoe.tbmkit.inputs.searchbar.TBMSearchBar
import com.techbymoe.tbmkit.inputs.textfield.TBMTextField

internal val InputsCatalogEntries: List<TBMComponentCatalogEntry> = listOf(
    TBMComponentCatalogEntry(
        id = "text-field",
        name = "TBMTextField",
        category = "Inputs",
        description = "A single-line text input with native Android keyboard integration and an iOS-inspired rounded background.",
        usageCode = """
            TBMTextField(
                value = text,
                onValueChange = { text = it },
                placeholder = "Email",
            )
        """.trimIndent(),
        accessibilityNotes = "The placeholder doubles as the accessibility label when no separate one is set; focus state is announced by TalkBack automatically.",
        preview = {
            var text by remember { mutableStateOf("") }
            TBMTextField(value = text, onValueChange = { text = it }, placeholder = "Email", modifier = Modifier.fillMaxWidth())
        },
    ),
    TBMComponentCatalogEntry(
        id = "search-bar",
        name = "TBMSearchBar",
        category = "Inputs",
        description = "SwiftUI's searchable() field — a rounded, icon-led text field with a Cancel button that appears on focus.",
        usageCode = """
            TBMSearchBar(
                query = query,
                onQueryChange = { query = it },
            )
        """.trimIndent(),
        accessibilityNotes = "The magnifying-glass leading icon is decorative (no separate content description needed); Cancel is a real button, not a gesture-only affordance.",
        preview = {
            var query by remember { mutableStateOf("") }
            TBMSearchBar(query = query, onQueryChange = { query = it }, modifier = Modifier.fillMaxWidth())
        },
    ),
    TBMComponentCatalogEntry(
        id = "otp-field",
        name = "TBMOTPField",
        category = "Inputs",
        description = "A one-time-code entry field — one boxed digit per character, auto-advancing as the user types.",
        usageCode = """
            TBMOTPField(
                value = code,
                onValueChange = { code = it },
                length = 6,
            )
        """.trimIndent(),
        accessibilityNotes = "Uses a single underlying text field for real keyboard/autofill support, not six separately-focused fields.",
        preview = {
            var code by remember { mutableStateOf("") }
            TBMOTPField(value = code, onValueChange = { code = it }, length = 6)
        },
    ),
)

internal val ContainersCatalogEntries: List<TBMComponentCatalogEntry> = listOf(
    TBMComponentCatalogEntry(
        id = "card",
        name = "TBMCard",
        category = "Containers",
        description = "A rounded, elevated content card — the building block behind grouped sections throughout the showcase.",
        usageCode = """
            TBMCard {
                TBMText("Card content")
            }
        """.trimIndent(),
        accessibilityNotes = "Purely a layout container — accessibility semantics come from whatever content it wraps.",
        preview = {
            TBMCard(modifier = Modifier.fillMaxWidth()) {
                TBMText("A real TBMCard, elevated above the background.", style = TBMTheme.typography.body)
            }
        },
    ),
    TBMComponentCatalogEntry(
        id = "group-box",
        name = "TBMGroupBox",
        category = "Containers",
        description = "SwiftUI's GroupBox — a labeled, bordered content group, distinct from TBMCard's plain elevated panel.",
        usageCode = """
            TBMGroupBox(label = { TBMText("Label") }) {
                TBMText("Grouped content")
            }
        """.trimIndent(),
        accessibilityNotes = "The label composable is read before its content by TalkBack's linear traversal order.",
        preview = {
            TBMGroupBox(label = { TBMText("Storage", style = TBMTheme.typography.headline) }) {
                TBMText("42.1 GB of 128 GB used", style = TBMTheme.typography.body)
            }
        },
    ),
    TBMComponentCatalogEntry(
        id = "divider",
        name = "TBMDivider",
        category = "Containers",
        description = "A real hairline divider, 1dp thick with the semantic separator color — not a stock Android Divider.",
        usageCode = "TBMDivider()",
        accessibilityNotes = "Purely decorative; excluded from the accessibility tree.",
        preview = {
            Column(verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm)) {
                TBMText("Above", style = TBMTheme.typography.body)
                TBMDivider()
                TBMText("Below", style = TBMTheme.typography.body)
            }
        },
    ),
)
