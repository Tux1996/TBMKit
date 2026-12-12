package com.techbymoe.tbmkit.navigation.tab

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/** SwiftUI's `TabView` — [content] for the selected tab above a [TBMTabBar]. */
@Composable
fun <T> TBMTabView(
    items: List<TBMTabItem<T>>,
    selected: T,
    onSelectedChange: (T) -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable (T) -> Unit,
) {
    Column(modifier = modifier.fillMaxSize()) {
        Box(modifier = Modifier.weight(1f)) {
            content(selected)
        }
        TBMTabBar(items = items, selected = selected, onSelectedChange = onSelectedChange)
    }
}
