package com.techbymoe.tbmkit.indicators.pageindicator

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.shapes.TBMCapsuleShape
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** SwiftUI's `.indexViewStyle(.page)` — the row of dots under a `TabView`/carousel, the current page wider and fully opaque. */
@Composable
fun TBMPageIndicator(
    pageCount: Int,
    currentPage: Int,
    modifier: Modifier = Modifier,
    onPageSelected: ((Int) -> Unit)? = null,
    activeColor: Color = TBMTheme.colors.accent,
    inactiveColor: Color = TBMTheme.colors.systemFill,
) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
        repeat(pageCount) { index ->
            val isActive = index == currentPage
            val width by animateDpAsState(if (isActive) 18.dp else 6.dp, label = "tbmPageIndicatorWidth")
            val alpha by animateFloatAsState(if (isActive) 1f else 0.4f, label = "tbmPageIndicatorAlpha")
            Row(
                modifier = Modifier
                    .height(6.dp)
                    .width(width)
                    .graphicsLayer { this.alpha = alpha }
                    .background(if (isActive) activeColor else inactiveColor, TBMCapsuleShape)
                    .let { base ->
                        if (onPageSelected != null) {
                            base.clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                role = Role.Button,
                            ) { onPageSelected(index) }
                        } else base
                    },
            ) {}
        }
    }
}
