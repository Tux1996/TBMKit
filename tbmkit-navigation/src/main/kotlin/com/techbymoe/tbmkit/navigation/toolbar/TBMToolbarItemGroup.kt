package com.techbymoe.tbmkit.navigation.toolbar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** SwiftUI's `ToolbarItemGroup` — a cluster of [TBMToolbarItem]s laid out together inside a [TBMToolbar]. */
@Composable
fun TBMToolbarItemGroup(items: List<TBMToolbarItem>, modifier: Modifier = Modifier) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.lg)) {
        items.forEach { item ->
            Box(
                modifier = Modifier.tbmPressable(
                    enabled = item.enabled,
                    contentDescription = item.contentDescription,
                    onClick = item.onClick,
                ),
            ) {
                item.icon()
            }
        }
    }
}
