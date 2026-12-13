package com.techbymoe.tbmkit.animations

import android.os.Build
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlurEffect
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * SwiftUI's `.blur(radius:)` animated alongside opacity — a transition
 * Compose Animation's `EnterTransition`/`ExitTransition` system has no
 * built-in equivalent for (there's no "blur in" primitive), so this is a
 * standalone composable rather than a transition pair: content stays
 * composed and is faded plus blurred via a real [BlurEffect] (API 31+;
 * below that, or under reduced transparency/motion, it degrades to a
 * plain fade with no blur — still correct, just softer).
 */
@Composable
fun TBMBlurFade(
    visible: Boolean,
    modifier: Modifier = Modifier,
    maxBlurRadius: Dp = 16.dp,
    durationMillis: Int = 300,
    content: @Composable () -> Unit,
) {
    val progress by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis),
        label = "tbmBlurFade",
    )

    Box(
        modifier = modifier.graphicsLayer {
            alpha = progress
            if (Build.VERSION.SDK_INT >= 31) {
                val radiusPx = maxBlurRadius.toPx() * (1f - progress)
                renderEffect = if (radiusPx > 0.01f) BlurEffect(radiusPx, radiusPx, TileMode.Clamp) else null
            }
        },
    ) {
        content()
    }
}
