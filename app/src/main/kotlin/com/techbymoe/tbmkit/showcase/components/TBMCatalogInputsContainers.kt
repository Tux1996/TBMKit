package com.techbymoe.tbmkit.showcase.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.containers.card.TBMCard
import com.techbymoe.tbmkit.containers.divider.TBMDivider
import com.techbymoe.tbmkit.containers.group.TBMGroupBox
import com.techbymoe.tbmkit.containers.refresh.TBMRefreshControl
import com.techbymoe.tbmkit.containers.reorder.TBMReorderableList
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.icons.TBMIcon
import com.techbymoe.tbmkit.icons.TBMIcons
import com.techbymoe.tbmkit.inputs.otp.TBMOTPField
import com.techbymoe.tbmkit.inputs.searchbar.TBMSearchBar
import com.techbymoe.tbmkit.inputs.textfield.TBMTextField
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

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
    TBMComponentCatalogEntry(
        id = "refresh-control",
        name = "TBMRefreshControl",
        category = "Containers",
        description = "SwiftUI's .refreshable { await ... } — a real pull-to-refresh gesture built on Compose's own NestedScrollConnection, not a wrapped Material PullToRefreshBox.",
        usageCode = """
            TBMRefreshControl(
                isRefreshing = isRefreshing,
                onRefresh = { /* kick off the real refresh */ },
            ) {
                LazyColumn { /* your scrollable content */ }
            }
        """.trimIndent(),
        accessibilityNotes = "The pull gesture has no TalkBack equivalent, the same way a real iOS refresh control relies on sight — pair it with a reachable refresh button elsewhere for an accessible alternative, as most real apps do.",
        preview = {
            var isRefreshing by remember { mutableStateOf(false) }
            var refreshCount by remember { mutableIntStateOf(0) }
            val scope = rememberCoroutineScope()
            Box(modifier = Modifier.fillMaxWidth().height(220.dp)) {
                TBMRefreshControl(
                    isRefreshing = isRefreshing,
                    onRefresh = {
                        isRefreshing = true
                        scope.launch {
                            delay(1200)
                            refreshCount += 1
                            isRefreshing = false
                        }
                    },
                    modifier = Modifier.fillMaxSize(),
                ) {
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        item {
                            TBMText(
                                "Pull down to refresh — refreshed $refreshCount time(s)",
                                style = TBMTheme.typography.footnote,
                                color = TBMTheme.colors.secondaryLabel,
                                modifier = Modifier.padding(TBMTheme.spacing.md),
                            )
                        }
                        items(8) { index ->
                            TBMText(
                                "Row ${index + 1}",
                                style = TBMTheme.typography.body,
                                modifier = Modifier.fillMaxWidth().padding(horizontal = TBMTheme.spacing.md, vertical = TBMTheme.spacing.sm),
                            )
                            TBMDivider()
                        }
                    }
                }
            }
        },
    ),
    TBMComponentCatalogEntry(
        id = "reorderable-list",
        name = "TBMReorderableList",
        category = "Containers",
        description = "SwiftUI's List.onMove — long-press-then-drag a row past a neighbor to reorder, built from scratch with its own NestedScroll-free drag state machine (no Material ReorderableLazyColumn).",
        usageCode = """
            TBMReorderableList(
                items = items,
                key = { it.id },
                onMove = { from, to -> items = items.moved(from, to) },
            ) { item, isDragging, dragHandleModifier ->
                MyRow(item, modifier = dragHandleModifier)
            }
        """.trimIndent(),
        accessibilityNotes = "Long-press-then-drag has no TalkBack equivalent, so every row also exposes real \"Move up\"/\"Move down\" custom accessibility actions that call onMove directly — the same gap this library's own accessibility audit found in TBMSwipeActions, fixed here from the start rather than retrofitted.",
        preview = {
            var items by remember { mutableStateOf(listOf("Alpha", "Bravo", "Charlie", "Delta", "Echo")) }
            TBMReorderableList(
                items = items,
                key = { it },
                onMove = { from, to -> items = items.toMutableList().apply { add(to, removeAt(from)) } },
                modifier = Modifier.fillMaxWidth().height(260.dp),
            ) { item, isDragging, dragHandleModifier ->
                TBMCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .then(dragHandleModifier),
                    backgroundColor = if (isDragging) TBMTheme.colors.tertiaryGroupedBackground else TBMTheme.colors.secondaryGroupedBackground,
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        TBMText(item, style = TBMTheme.typography.body)
                        Spacer(modifier = Modifier.weight(1f))
                        TBMIcon(TBMIcons.Navigation.Menu, tint = TBMTheme.colors.tertiaryLabel, size = 18.dp, contentDescription = null)
                    }
                }
            }
        },
    ),
)
