package com.techbymoe.tbmkit.indicators.badge

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.shapes.TBMCapsuleShape
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** SwiftUI's `.badge()` — a small count/label pill, typically anchored to a corner of another view by the caller (e.g. `Box { content(); TBMBadge(count, Modifier.align(Alignment.TopEnd)) }`). */
@Composable
fun TBMBadge(
    count: Int,
    modifier: Modifier = Modifier,
    color: Color = TBMTheme.colors.systemRed,
    maxCount: Int = 99,
) {
    if (count <= 0) return
    val text = if (count > maxCount) "$maxCount+" else count.toString()
    Box(
        modifier = modifier
            .background(color, TBMCapsuleShape)
            .heightIn(min = 18.dp)
            .widthIn(min = 18.dp)
            .padding(horizontal = 5.dp, vertical = 1.dp),
        contentAlignment = Alignment.Center,
    ) {
        TBMText(text, style = TBMTheme.typography.caption2, color = Color.White)
    }
}

/** A dot-only badge — SwiftUI's unread/notification dot, no count. */
@Composable
fun TBMDotBadge(
    modifier: Modifier = Modifier,
    color: Color = TBMTheme.colors.systemRed,
    size: androidx.compose.ui.unit.Dp = 10.dp,
) {
    Box(modifier = modifier.size(size).background(color, TBMCapsuleShape))
}
