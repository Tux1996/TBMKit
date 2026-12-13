package com.techbymoe.tbmkit.presentation.toast

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI has no single stock "Toast" view, but the pattern (a transient,
 * auto-dismissing message overlaid near the top of the screen) is common
 * across iOS apps. Place one `TBMToastHost` near the root of a screen and
 * drive it with a [TBMToastHostState].
 */
@Composable
fun TBMToastHost(state: TBMToastHostState, modifier: Modifier = Modifier) {
    val message = state.current
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        AnimatedVisibility(
            visible = message != null,
            enter = slideInVertically { -it } + fadeIn(),
            exit = slideOutVertically { -it } + fadeOut(),
            modifier = Modifier.padding(top = TBMTheme.spacing.xl),
        ) {
            message?.let { TBMToastCard(it) }
        }
    }
}

@Composable
private fun TBMToastCard(message: TBMToastMessage) {
    Row(
        modifier = Modifier
            .shadow(elevation = 8.dp, shape = TBMTheme.shapes.capsule, clip = false)
            .clip(TBMTheme.shapes.capsule)
            .background(TBMTheme.colors.tertiaryBackground)
            .padding(horizontal = TBMTheme.spacing.lg, vertical = TBMTheme.spacing.sm),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm),
    ) {
        message.icon?.invoke()
        TBMText(text = message.text, style = TBMTheme.typography.footnote, color = TBMTheme.colors.label)
    }
}
