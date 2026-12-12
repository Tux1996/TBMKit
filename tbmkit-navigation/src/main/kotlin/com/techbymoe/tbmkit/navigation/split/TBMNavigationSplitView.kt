package com.techbymoe.tbmkit.navigation.split

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.containers.divider.TBMDivider
import com.techbymoe.tbmkit.containers.divider.TBMDividerOrientation

/**
 * SwiftUI's `NavigationSplitView` — [sidebar] and [detail] side by side
 * once the available width reaches [breakpoint] (tablet/foldable-unfolded
 * widths); below it, only one pane shows at a time, matching how
 * `NavigationSplitView` collapses to a single column on a phone.
 * [showingDetailOnCompact] is the caller's own selection state — this
 * component doesn't own navigation history, the same way the real one
 * leaves that to its bound selection.
 */
@Composable
fun TBMNavigationSplitView(
    modifier: Modifier = Modifier,
    breakpoint: Dp = 700.dp,
    sidebarWidth: Dp = 300.dp,
    showingDetailOnCompact: Boolean = false,
    sidebar: @Composable () -> Unit,
    detail: @Composable () -> Unit,
) {
    BoxWithConstraints(modifier) {
        if (maxWidth >= breakpoint) {
            Row {
                Box(Modifier.width(sidebarWidth)) { sidebar() }
                TBMDivider(orientation = TBMDividerOrientation.Vertical)
                Box(Modifier.weight(1f)) { detail() }
            }
        } else if (showingDetailOnCompact) {
            detail()
        } else {
            sidebar()
        }
    }
}
