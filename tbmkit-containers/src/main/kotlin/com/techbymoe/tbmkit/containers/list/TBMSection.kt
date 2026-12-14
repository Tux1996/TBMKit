package com.techbymoe.tbmkit.containers.list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.techbymoe.tbmkit.containers.divider.TBMDivider
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `Section` (inset-grouped style) — a header, a card of [rows]
 * with a real hairline [TBMDivider] between each pair (not drawn under
 * the last one), and a footer. [rows] takes a list rather than a
 * `@Composable` builder block because Kotlin has no `ViewBuilder`
 * equivalent to collect an arbitrary number of children implicitly.
 */
@Composable
fun TBMSection(
    modifier: Modifier = Modifier,
    header: String? = null,
    footer: String? = null,
    rows: List<@Composable () -> Unit>,
) {
    val colors = TBMTheme.colors
    Column(modifier = modifier.fillMaxWidth()) {
        header?.let {
            TBMText(
                text = it.uppercase(),
                style = TBMTheme.typography.footnote,
                color = colors.secondaryLabel,
                modifier = Modifier.padding(horizontal = TBMTheme.spacing.lg, vertical = TBMTheme.spacing.xs),
            )
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = TBMTheme.spacing.lg)
                .clip(TBMTheme.shapes.medium)
                .background(colors.secondaryGroupedBackground),
        ) {
            rows.forEachIndexed { index, row ->
                row()
                if (index != rows.lastIndex) {
                    TBMDivider(modifier = Modifier.padding(start = TBMTheme.spacing.lg))
                }
            }
        }
        footer?.let {
            TBMText(
                text = it,
                style = TBMTheme.typography.footnote,
                color = colors.secondaryLabel,
                modifier = Modifier.padding(horizontal = TBMTheme.spacing.lg, vertical = TBMTheme.spacing.xs),
            )
        }
    }
}
