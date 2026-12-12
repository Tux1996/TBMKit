package com.techbymoe.tbmkit.containers.table

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.containers.divider.TBMDivider
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** One column of a [TBMTable] — SwiftUI's `TableColumn`: a header label and how to render a row's cell. */
data class TBMTableColumn<T>(val title: String, val cell: @Composable (T) -> Unit)

/**
 * SwiftUI's `Table` — a header row plus equal-width data columns. Real
 * tabular data on a phone is uncommon (`Table` is mainly an iPad/Mac
 * control), so this is deliberately simple: every column shares the same
 * width. [com.techbymoe.tbmkit.containers.grid.TBMGrid] is the one to
 * reach for when columns need to size to their content instead.
 */
@Composable
fun <T> TBMTable(
    columns: List<TBMTableColumn<T>>,
    rows: List<T>,
    modifier: Modifier = Modifier,
) {
    val colors = TBMTheme.colors
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(colors.secondaryBackground)
                .padding(vertical = TBMTheme.spacing.xs),
        ) {
            columns.forEach { column ->
                TBMText(
                    text = column.title,
                    style = TBMTheme.typography.footnote,
                    color = colors.secondaryLabel,
                    modifier = Modifier.weight(1f).padding(horizontal = TBMTheme.spacing.sm),
                )
            }
        }
        TBMDivider()
        rows.forEachIndexed { index, row ->
            Row(modifier = Modifier.fillMaxWidth().padding(vertical = TBMTheme.spacing.sm)) {
                columns.forEach { column ->
                    Box(modifier = Modifier.weight(1f).padding(horizontal = TBMTheme.spacing.sm)) {
                        column.cell(row)
                    }
                }
            }
            if (index != rows.lastIndex) TBMDivider()
        }
    }
}
