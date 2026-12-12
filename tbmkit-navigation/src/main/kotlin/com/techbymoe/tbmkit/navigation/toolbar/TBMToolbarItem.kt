package com.techbymoe.tbmkit.navigation.toolbar

import androidx.compose.runtime.Composable

/** One action in a [TBMToolbar] — SwiftUI's `ToolbarItem(placement:) { Button(...) }`. */
data class TBMToolbarItem(
    val contentDescription: String,
    val enabled: Boolean = true,
    val icon: @Composable () -> Unit,
    val onClick: () -> Unit,
)
