package com.techbymoe.tbmkit.containers.stack

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** SwiftUI's `LazyVStack` — a `LazyColumn` with spec-token spacing. */
@Composable
fun TBMLazyVStack(
    modifier: Modifier = Modifier,
    alignment: Alignment.Horizontal = Alignment.CenterHorizontally,
    spacing: Dp = TBMTheme.spacing.sm,
    state: LazyListState = rememberLazyListState(),
    contentPadding: PaddingValues = PaddingValues(0.dp),
    content: LazyListScope.() -> Unit,
) {
    LazyColumn(
        modifier = modifier,
        state = state,
        horizontalAlignment = alignment,
        verticalArrangement = Arrangement.spacedBy(spacing),
        contentPadding = contentPadding,
        content = content,
    )
}
