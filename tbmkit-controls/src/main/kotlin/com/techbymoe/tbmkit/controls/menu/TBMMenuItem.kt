package com.techbymoe.tbmkit.controls.menu

import androidx.compose.runtime.Composable

/**
 * One row in a [TBMMenu], [TBMPullDownButton] or [com.techbymoe.tbmkit.controls.popup.TBMPopUpButton]'s
 * popup — SwiftUI's `Menu { Button(...) }` content, flattened into data
 * since TBMKit's menus aren't given arbitrary `@Composable` content (every
 * row needs to be measured and laid out identically for the shared
 * dropdown surface to work).
 */
data class TBMMenuItem(
    val label: String,
    val destructive: Boolean = false,
    val enabled: Boolean = true,
    val icon: (@Composable () -> Unit)? = null,
    val onClick: () -> Unit,
)
