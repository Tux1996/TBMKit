package com.techbymoe.tbmkit.containers.grid

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Dp
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * Builds one row of cells for [TBMGrid] — SwiftUI's `GridRow { ... }`.
 * Plain data, not a composable itself: Kotlin has no `ViewBuilder` to
 * collect an implicit list of children the way SwiftUI's result builders
 * do, so a small explicit builder (`cell { ... }` per column) stands in.
 */
class TBMGridRowScope internal constructor() {
    internal val cells = mutableListOf<@Composable () -> Unit>()

    fun cell(content: @Composable () -> Unit) {
        cells.add(content)
    }
}

fun TBMGridRow(block: TBMGridRowScope.() -> Unit): List<@Composable () -> Unit> =
    TBMGridRowScope().apply(block).cells

/**
 * SwiftUI's `Grid` — a true table-like layout where every column shares
 * one width (the widest cell in that column, across all rows) and every
 * row shares one height, built as a genuine two-pass custom [Layout]
 * (measure every cell at its intrinsic size first, then compute column
 * widths/row heights, then place) — not a `LazyVerticalGrid`, which only
 * aligns cells within fixed, equal tracks.
 */
@Composable
fun TBMGrid(
    rows: List<List<@Composable () -> Unit>>,
    modifier: Modifier = Modifier,
    horizontalSpacing: Dp = TBMTheme.spacing.sm,
    verticalSpacing: Dp = TBMTheme.spacing.sm,
) {
    val density = LocalDensity.current
    val hSpacingPx = with(density) { horizontalSpacing.roundToPx() }
    val vSpacingPx = with(density) { verticalSpacing.roundToPx() }
    val columnCount = rows.maxOfOrNull { it.size } ?: 0

    Layout(
        modifier = modifier,
        content = { rows.forEach { row -> row.forEach { cell -> cell() } } },
    ) { measurables, constraints ->
        if (columnCount == 0) return@Layout layout(0, 0) {}

        val looseConstraints = Constraints()
        var measurableIndex = 0
        val placeablesByRow = rows.map { row ->
            row.map {
                val placeable = measurables[measurableIndex].measure(looseConstraints)
                measurableIndex++
                placeable
            }
        }

        val columnWidths = IntArray(columnCount)
        placeablesByRow.forEach { row ->
            row.forEachIndexed { colIndex, placeable ->
                columnWidths[colIndex] = maxOf(columnWidths[colIndex], placeable.width)
            }
        }
        val rowHeights = placeablesByRow.map { row -> row.maxOfOrNull { it.height } ?: 0 }

        val totalWidth = (columnWidths.sum() + hSpacingPx * (columnCount - 1).coerceAtLeast(0))
            .coerceIn(constraints.minWidth, constraints.maxWidth)
        val totalHeight = (rowHeights.sum() + vSpacingPx * (rowHeights.size - 1).coerceAtLeast(0))
            .coerceIn(constraints.minHeight, constraints.maxHeight)

        layout(totalWidth, totalHeight) {
            var y = 0
            placeablesByRow.forEachIndexed { rowIndex, row ->
                var x = 0
                row.forEachIndexed { colIndex, placeable ->
                    placeable.placeRelative(x, y)
                    x += columnWidths[colIndex] + hSpacingPx
                }
                y += rowHeights[rowIndex] + vSpacingPx
            }
        }
    }
}
