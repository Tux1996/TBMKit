package com.techbymoe.tbmkit.containers.list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.containers.divider.TBMDivider
import com.techbymoe.tbmkit.core.modifiers.thenIf
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `List` — a flat, lazily-laid-out row list in one of
 * [TBMListStyle]'s visual treatments. For the "cluster several rows into
 * one rounded card with a header" grouping iOS's inset-grouped style is
 * really known for, reach for [TBMSection] inside a [TBMForm] instead —
 * this is the simpler, single-list case (`style` here only changes
 * background and per-row margins/corners, not cross-row card merging).
 */
@Composable
fun <T> TBMList(
    items: List<T>,
    modifier: Modifier = Modifier,
    style: TBMListStyle = TBMListStyle.Automatic,
    key: ((T) -> Any)? = null,
    rowContent: @Composable (T) -> Unit,
) {
    val colors = TBMTheme.colors
    val isGroupedLike = style != TBMListStyle.Plain && style != TBMListStyle.Sidebar
    val isInset = style == TBMListStyle.Inset || style == TBMListStyle.InsetGrouped
    val backgroundColor = if (isGroupedLike) colors.groupedBackground else colors.background
    val rowBackground = if (isGroupedLike) colors.secondaryGroupedBackground else colors.background
    val horizontalMargin = when (style) {
        TBMListStyle.Inset, TBMListStyle.InsetGrouped -> TBMTheme.spacing.lg
        TBMListStyle.Sidebar -> TBMTheme.spacing.xl
        else -> 0.dp
    }

    LazyColumn(
        modifier = modifier.fillMaxSize().background(backgroundColor),
        contentPadding = PaddingValues(horizontal = horizontalMargin, vertical = TBMTheme.spacing.sm),
        verticalArrangement = if (isInset) {
            androidx.compose.foundation.layout.Arrangement.spacedBy(TBMTheme.spacing.sm)
        } else {
            androidx.compose.foundation.layout.Arrangement.Top
        },
    ) {
        itemsIndexed(items, key = key?.let { k -> { _: Int, item: T -> k(item) } }) { index, item ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .thenIf(isInset) { clip(TBMTheme.shapes.medium) }
                    .background(if (isInset) rowBackground else Color.Transparent),
            ) {
                rowContent(item)
            }
            if (index != items.lastIndex && !isInset) {
                TBMDivider(modifier = Modifier.padding(start = TBMTheme.spacing.lg))
            }
        }
    }
}
