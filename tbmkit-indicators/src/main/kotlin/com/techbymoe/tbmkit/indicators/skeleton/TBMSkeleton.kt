package com.techbymoe.tbmkit.indicators.skeleton

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import com.techbymoe.tbmkit.core.accessibility.LocalTBMReducedMotion
import com.techbymoe.tbmkit.core.shapes.TBMContinuousRoundedCornerShape
import com.techbymoe.tbmkit.core.theme.TBMTheme
import androidx.compose.ui.unit.dp

/**
 * SwiftUI's `.redacted(reason: .placeholder)` shimmer — a base-color block
 * with a lighter diagonal highlight sweeping across it in a loop, the
 * loading-placeholder look iOS apps show before real content arrives. The
 * sweep respects "Reduce Motion" by holding still (plain base color) rather
 * than looping indefinitely.
 */
@Composable
fun TBMSkeleton(
    modifier: Modifier = Modifier,
    shape: Shape = TBMContinuousRoundedCornerShape(8.dp),
    baseColor: Color = TBMTheme.colors.systemFill,
    highlightColor: Color = TBMTheme.colors.tertiaryBackground,
) {
    val reducedMotion = LocalTBMReducedMotion.current
    val phase by rememberInfiniteTransition(label = "tbmSkeleton").animateFloat(
        initialValue = -1f,
        targetValue = 2f,
        animationSpec = infiniteRepeatable(tween(1200, easing = LinearEasing), RepeatMode.Restart),
        label = "tbmSkeletonPhase",
    )

    val brush = if (reducedMotion) {
        Brush.linearGradient(listOf(baseColor, baseColor))
    } else {
        Brush.linearGradient(
            colors = listOf(baseColor, highlightColor, baseColor),
            start = Offset(phase * 300f, 0f),
            end = Offset(phase * 300f + 300f, 300f),
        )
    }

    Box(modifier = modifier.clip(shape).background(brush))
}
