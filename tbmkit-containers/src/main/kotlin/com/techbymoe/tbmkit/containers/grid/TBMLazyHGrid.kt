package com.techbymoe.tbmkit.containers.grid

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** SwiftUI's `LazyHGrid` — a `LazyHorizontalGrid` with spec-token spacing and [TBMGridCells] sizing. */
@Composable
fun TBMLazyHGrid(
    rows: TBMGridCells,
    modifier: Modifier = Modifier,
    spacing: Dp = TBMTheme.spacing.sm,
    state: LazyGridState = rememberLazyGridState(),
    contentPadding: PaddingValues = PaddingValues(0.dp),
    content: LazyGridScope.() -> Unit,
) {
    LazyHorizontalGrid(
        rows = rows.toGridCells(),
        modifier = modifier,
        state = state,
        verticalArrangement = Arrangement.spacedBy(spacing),
        horizontalArrangement = Arrangement.spacedBy(spacing),
        contentPadding = contentPadding,
        content = content,
    )
}
