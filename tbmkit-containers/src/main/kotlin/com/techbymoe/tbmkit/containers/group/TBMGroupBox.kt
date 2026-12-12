package com.techbymoe.tbmkit.containers.group

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** SwiftUI's `GroupBox` — a bordered, optionally-labeled container, distinct from a plain [TBMCard][com.techbymoe.tbmkit.containers.card.TBMCard] in having a visible outline rather than elevation. */
@Composable
fun TBMGroupBox(
    modifier: Modifier = Modifier,
    label: (@Composable () -> Unit)? = null,
    content: @Composable () -> Unit,
) {
    val colors = TBMTheme.colors
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(TBMTheme.shapes.medium)
            .background(colors.secondaryBackground)
            .border(1.dp, colors.separator, TBMTheme.shapes.medium)
            .padding(TBMTheme.spacing.md),
        verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm),
    ) {
        label?.invoke()
        content()
    }
}
