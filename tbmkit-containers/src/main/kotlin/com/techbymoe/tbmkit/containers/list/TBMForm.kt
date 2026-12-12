package com.techbymoe.tbmkit.containers.list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** SwiftUI's `Form` — a scrolling, grouped-background column of [TBMSection]s. */
@Composable
fun TBMForm(
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(vertical = TBMTheme.spacing.lg),
    content: LazyListScope.() -> Unit,
) {
    val colors = TBMTheme.colors
    LazyColumn(
        modifier = modifier.fillMaxSize().background(colors.groupedBackground),
        contentPadding = contentPadding,
        verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.lg),
        content = content,
    )
}
