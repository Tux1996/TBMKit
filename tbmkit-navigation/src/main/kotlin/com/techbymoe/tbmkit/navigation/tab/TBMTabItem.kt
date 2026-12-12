package com.techbymoe.tbmkit.navigation.tab

import androidx.compose.runtime.Composable

/** One tab of a [TBMTabBar]/[TBMTabView] — SwiftUI's `.tabItem { Label(...) }`. */
data class TBMTabItem<T>(
    val value: T,
    val label: String,
    val icon: @Composable (selected: Boolean) -> Unit,
)
