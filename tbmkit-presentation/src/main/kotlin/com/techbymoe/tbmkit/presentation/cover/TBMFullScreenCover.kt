package com.techbymoe.tbmkit.presentation.cover

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.techbymoe.tbmkit.core.accessibility.LocalTBMReducedMotion
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `.fullScreenCover(isPresented:) { ... }` — a full-bleed modal
 * (no corners, no scrim behind it) that slides up and fades in, the
 * animated-entrance/exit sibling of [com.techbymoe.tbmkit.presentation.sheet.TBMSheet]
 * for content that should cover the whole screen rather than a partial sheet.
 */
@Composable
fun TBMFullScreenCover(
    isPresented: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    var dialogVisible by remember { mutableStateOf(false) }
    if (isPresented && !dialogVisible) dialogVisible = true

    if (dialogVisible) {
        Dialog(
            onDismissRequest = onDismissRequest,
            properties = DialogProperties(usePlatformDefaultWidth = false),
        ) {
            val reducedMotion = LocalTBMReducedMotion.current
            val animatable = remember { Animatable(0f) }

            LaunchedEffect(isPresented) {
                if (isPresented) {
                    animatable.animateTo(1f, if (reducedMotion) snap() else spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMedium))
                } else {
                    animatable.animateTo(0f, if (reducedMotion) snap() else spring(stiffness = Spring.StiffnessMedium))
                    dialogVisible = false
                }
            }

            Box(
                modifier = modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        alpha = animatable.value
                        translationY = size.height * (1f - animatable.value) * 0.15f
                    }
                    .background(TBMTheme.colors.background),
            ) {
                content()
            }
        }
    }
}
