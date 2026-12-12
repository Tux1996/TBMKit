package com.techbymoe.tbmkit.navigation.toolbar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.containers.divider.TBMDivider
import com.techbymoe.tbmkit.containers.divider.TBMDividerOrientation
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** SwiftUI's `.toolbar { ... }` bottom bar — a leading and a trailing [TBMToolbarItemGroup], divided from the content above it. */
@Composable
fun TBMToolbar(
    modifier: Modifier = Modifier,
    leading: List<TBMToolbarItem> = emptyList(),
    trailing: List<TBMToolbarItem> = emptyList(),
) {
    val colors = TBMTheme.colors
    Column(modifier = modifier.fillMaxWidth()) {
        TBMDivider(orientation = TBMDividerOrientation.Horizontal)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .background(colors.background)
                .padding(horizontal = TBMTheme.spacing.lg, vertical = TBMTheme.spacing.sm),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            TBMToolbarItemGroup(items = leading)
            TBMToolbarItemGroup(items = trailing)
        }
    }
}
