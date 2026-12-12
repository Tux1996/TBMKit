package com.techbymoe.tbmkit.containers.stack

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** SwiftUI's `VStack` — a `Column` with spec-token spacing instead of a raw `.dp` literal. */
@Composable
fun TBMVStack(
    modifier: Modifier = Modifier,
    alignment: Alignment.Horizontal = Alignment.CenterHorizontally,
    spacing: Dp = TBMTheme.spacing.sm,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = alignment,
        verticalArrangement = Arrangement.spacedBy(spacing),
        content = content,
    )
}
