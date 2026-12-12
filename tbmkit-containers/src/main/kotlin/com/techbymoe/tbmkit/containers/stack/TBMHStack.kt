package com.techbymoe.tbmkit.containers.stack

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** SwiftUI's `HStack` — a `Row` with spec-token spacing instead of a raw `.dp` literal. */
@Composable
fun TBMHStack(
    modifier: Modifier = Modifier,
    alignment: Alignment.Vertical = Alignment.CenterVertically,
    spacing: Dp = TBMTheme.spacing.sm,
    content: @Composable RowScope.() -> Unit,
) {
    Row(
        modifier = modifier,
        verticalAlignment = alignment,
        horizontalArrangement = Arrangement.spacedBy(spacing),
        content = content,
    )
}
