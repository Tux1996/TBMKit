package com.techbymoe.tbmkit.containers.geometry

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * A two-pane layout that switches from stacked (narrow screens) to
 * side-by-side (wide screens/tablets) at [breakpoint] — the common
 * "master-detail on a tablet, single column on a phone" pattern the spec
 * calls for explicitly (section 6, "support phones, tablets and
 * foldables").
 */
@Composable
fun TBMAdaptiveLayout(
    modifier: Modifier = Modifier,
    breakpoint: Dp = 600.dp,
    spacing: Dp = TBMTheme.spacing.md,
    primary: @Composable () -> Unit,
    secondary: @Composable () -> Unit,
) {
    BoxWithConstraints(modifier) {
        if (maxWidth >= breakpoint) {
            Row(horizontalArrangement = Arrangement.spacedBy(spacing)) {
                Box(Modifier.weight(1f)) { primary() }
                Box(Modifier.weight(1f)) { secondary() }
            }
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(spacing)) {
                primary()
                secondary()
            }
        }
    }
}
