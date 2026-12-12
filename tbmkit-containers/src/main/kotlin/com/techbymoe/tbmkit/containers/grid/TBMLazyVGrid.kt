package com.techbymoe.tbmkit.containers.grid

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** SwiftUI's `LazyVGrid` — a `LazyVerticalGrid` with spec-token spacing and [TBMGridCells] sizing. */
@Composable
fun TBMLazyVGrid(
    columns: TBMGridCells,
    modifier: Modifier = Modifier,
    spacing: Dp = TBMTheme.spacing.sm,
    state: LazyGridState = rememberLazyGridState(),
    contentPadding: PaddingValues = PaddingValues(0.dp),
    content: LazyGridScope.() -> Unit,
) {
    LazyVerticalGrid(
        columns = columns.toGridCells(),
        modifier = modifier,
        state = state,
        verticalArrangement = Arrangement.spacedBy(spacing),
        horizontalArrangement = Arrangement.spacedBy(spacing),
        contentPadding = contentPadding,
        content = content,
    )
}

internal fun TBMGridCells.toGridCells(): GridCells = when (this) {
    is TBMGridCells.Fixed -> GridCells.Fixed(count)
    is TBMGridCells.Adaptive -> GridCells.Adaptive(minSize)
}
