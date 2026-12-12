package com.techbymoe.tbmkit.containers.divider

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.theme.TBMTheme

enum class TBMDividerOrientation { Horizontal, Vertical }

/** SwiftUI's `Divider` — a hairline drawn in `TBMTheme.colors.separator`, not an Android `View` divider. */
@Composable
fun TBMDivider(
    modifier: Modifier = Modifier,
    orientation: TBMDividerOrientation = TBMDividerOrientation.Horizontal,
    thickness: Dp = 0.5.dp,
    color: Color = TBMTheme.colors.separator,
) {
    when (orientation) {
        TBMDividerOrientation.Horizontal -> Box(modifier.fillMaxWidth().height(thickness).background(color))
        TBMDividerOrientation.Vertical -> Box(modifier.fillMaxHeight().width(thickness).background(color))
    }
}
