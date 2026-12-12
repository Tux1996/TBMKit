package com.techbymoe.tbmkit.showcase

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.containers.card.TBMCard
import com.techbymoe.tbmkit.containers.disclosure.TBMDisclosureGroup
import com.techbymoe.tbmkit.containers.disclosure.TBMOutlineGroup
import com.techbymoe.tbmkit.containers.disclosure.TBMOutlineNode
import com.techbymoe.tbmkit.containers.divider.TBMDivider
import com.techbymoe.tbmkit.containers.emptystate.TBMContentUnavailableView
import com.techbymoe.tbmkit.containers.geometry.TBMAdaptiveLayout
import com.techbymoe.tbmkit.containers.geometry.TBMGeometryReader
import com.techbymoe.tbmkit.containers.grid.TBMGrid
import com.techbymoe.tbmkit.containers.grid.TBMGridCells
import com.techbymoe.tbmkit.containers.grid.TBMGridRow
import com.techbymoe.tbmkit.containers.grid.TBMLazyVGrid
import com.techbymoe.tbmkit.containers.list.TBMForm
import com.techbymoe.tbmkit.containers.list.TBMListRow
import com.techbymoe.tbmkit.containers.list.TBMSection
import com.techbymoe.tbmkit.containers.settings.TBMSettingsRow
import com.techbymoe.tbmkit.containers.stack.TBMHStack
import com.techbymoe.tbmkit.containers.stack.TBMZStack
import com.techbymoe.tbmkit.containers.swipe.TBMSwipeAction
import com.techbymoe.tbmkit.containers.swipe.TBMSwipeActions
import com.techbymoe.tbmkit.containers.table.TBMTable
import com.techbymoe.tbmkit.containers.table.TBMTableColumn
import com.techbymoe.tbmkit.core.shapes.TBMContinuousRoundedCornerShape
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

private data class Invoice(val client: String, val amount: String, val status: String)

/** Exercises Phase 3's container/layout set. */
@Composable
fun Phase3ShowcaseScreen() {
    val colors = TBMTheme.colors
    var deletedCount by remember { mutableStateOf(0) }

    TBMForm {
        item {
            Phase3Section(title = "Stacks & ZStack") {
                TBMHStack {
                    repeat(3) { i ->
                        TBMZStack(modifier = Modifier.size(40.dp)) {
                            androidx.compose.foundation.layout.Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(TBMContinuousRoundedCornerShape(10.dp))
                                    .background(colors.accent),
                            )
                            TBMText(text = "${i + 1}", color = androidx.compose.ui.graphics.Color.White)
                        }
                    }
                }
            }
        }

        item {
            Phase3Section(title = "Lazy grid") {
                TBMLazyVGrid(
                    columns = TBMGridCells.Fixed(4),
                    modifier = Modifier.height(100.dp),
                ) {
                    items(8) { i ->
                        androidx.compose.foundation.layout.Box(
                            modifier = Modifier
                                .height(40.dp)
                                .clip(TBMContinuousRoundedCornerShape(8.dp))
                                .background(colors.systemFill),
                            contentAlignment = Alignment.Center,
                        ) { TBMText(text = "${i + 1}") }
                    }
                }
            }
        }

        item {
            Phase3Section(title = "TBMGrid (column-aligned)") {
                TBMGrid(
                    rows = listOf(
                        TBMGridRow { cell { TBMText(text = "Name", style = TBMTheme.typography.footnote, color = colors.secondaryLabel) }; cell { TBMText(text = "Qty", style = TBMTheme.typography.footnote, color = colors.secondaryLabel) } },
                        TBMGridRow { cell { TBMText(text = "Espresso") }; cell { TBMText(text = "2", monospacedDigits = true) } },
                        TBMGridRow { cell { TBMText(text = "Croissant") }; cell { TBMText(text = "1", monospacedDigits = true) } },
                    ),
                )
            }
        }

        item {
            Phase3Section(title = "Disclosure & outline") {
                TBMDisclosureGroup(title = "Show details") {
                    TBMText(text = "Revealed content goes here.", style = TBMTheme.typography.footnote, color = colors.secondaryLabel)
                }
                TBMDivider(modifier = Modifier.padding(vertical = TBMTheme.spacing.sm))
                TBMOutlineGroup(
                    nodes = listOf(
                        TBMOutlineNode("Fruits", children = listOf(TBMOutlineNode("Apple"), TBMOutlineNode("Banana"))),
                        TBMOutlineNode("Vegetables", children = listOf(TBMOutlineNode("Carrot"))),
                    ),
                ) { TBMText(text = it) }
            }
        }

        item {
            Phase3Section(title = "List row, settings row & swipe actions") {
                TBMListRow(title = "Plain row", subtitle = "With a subtitle", showDisclosureChevron = true, onClick = {})
                TBMDivider(modifier = Modifier.padding(start = TBMTheme.spacing.lg))
                TBMSettingsRow(title = "Wi-Fi", value = "Connected", onClick = {})
                TBMDivider(modifier = Modifier.padding(start = TBMTheme.spacing.lg))
                TBMSwipeActions(
                    trailingActions = listOf(TBMSwipeAction("Delete", colors.systemRed) { deletedCount++ }),
                ) {
                    TBMListRow(title = "Swipe me left", modifier = Modifier.background(colors.secondaryGroupedBackground))
                }
                TBMText(text = "Deleted: $deletedCount", style = TBMTheme.typography.footnote, color = colors.secondaryLabel)
            }
        }

        item {
            Phase3Section(title = "Section inside a Form") {
                TBMSection(
                    header = "Preferences",
                    rows = listOf(
                        { TBMListRow(title = "Notifications", showDisclosureChevron = true, onClick = {}) },
                        { TBMListRow(title = "Privacy", showDisclosureChevron = true, onClick = {}) },
                    ),
                )
            }
        }

        item {
            Phase3Section(title = "Table") {
                TBMTable(
                    columns = listOf(
                        TBMTableColumn<Invoice>("Client") { TBMText(text = it.client) },
                        TBMTableColumn("Amount") { TBMText(text = it.amount, monospacedDigits = true) },
                        TBMTableColumn("Status") { TBMText(text = it.status, color = colors.secondaryLabel) },
                    ),
                    rows = listOf(
                        Invoice("Acme Co", "$1,200", "Paid"),
                        Invoice("Globex", "$850", "Due"),
                    ),
                )
            }
        }

        item {
            Phase3Section(title = "Adaptive layout") {
                TBMAdaptiveLayout(
                    breakpoint = 9999.dp,
                    primary = { TBMCard { TBMText(text = "Primary pane") } },
                    secondary = { TBMCard { TBMText(text = "Secondary pane") } },
                )
            }
        }

        item {
            Phase3Section(title = "Geometry reader") {
                TBMGeometryReader(modifier = Modifier.height(40.dp)) { proxy ->
                    TBMText(text = "Width: ${proxy.size.width.value.toInt()}dp", style = TBMTheme.typography.footnote)
                }
            }
        }

        item {
            Phase3Section(title = "Content unavailable") {
                TBMContentUnavailableView(title = "No Results", description = "Try a different search.")
            }
        }
    }
}

@Composable
private fun Phase3Section(title: String, content: @Composable () -> Unit) {
    TBMCard(modifier = Modifier.fillMaxWidth().padding(horizontal = TBMTheme.spacing.lg)) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            TBMText(text = title, style = TBMTheme.typography.headline)
            content()
        }
    }
}
