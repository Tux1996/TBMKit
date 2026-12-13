package com.techbymoe.tbmkit.presentation.sheet

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.techbymoe.tbmkit.core.accessibility.LocalTBMReducedMotion
import com.techbymoe.tbmkit.core.theme.TBMTheme
import kotlinx.coroutines.launch
import kotlin.math.abs

private val SheetTopCornerRadius = 20.dp

/**
 * SwiftUI's `.sheet(isPresented:) { ... }` with `.presentationDetents` —
 * a draggable bottom sheet (not a Material `ModalBottomSheet`) that
 * resizes live as the user drags it, snaps to the nearest of [detents] on
 * release, and dismisses if dragged below the smallest one. Entrance and
 * exit are both real, awaited animations (an `Animatable`, not just the
 * `Dialog` appearing/disappearing): dismissing — by drag, by tapping the
 * scrim, or by the caller flipping [isPresented] to `false` — animates the
 * sheet back down before the dialog is actually removed.
 */
@Composable
fun TBMSheet(
    isPresented: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    detents: List<TBMPresentationDetent> = listOf(TBMPresentationDetent.Medium),
    showDragIndicator: Boolean = true,
    content: @Composable () -> Unit,
) {
    var dialogVisible by remember { mutableStateOf(false) }
    if (isPresented && !dialogVisible) {
        dialogVisible = true
    }

    if (dialogVisible) {
        Dialog(
            onDismissRequest = onDismissRequest,
            properties = DialogProperties(usePlatformDefaultWidth = false),
        ) {
            TBMSheetContent(
                isPresented = isPresented,
                detents = detents,
                showDragIndicator = showDragIndicator,
                onRequestDismiss = onDismissRequest,
                onFullyDismissed = { dialogVisible = false },
                content = content,
            )
        }
    }
}

@Composable
private fun TBMSheetContent(
    isPresented: Boolean,
    detents: List<TBMPresentationDetent>,
    showDragIndicator: Boolean,
    onRequestDismiss: () -> Unit,
    onFullyDismissed: () -> Unit,
    content: @Composable () -> Unit,
) {
    val colors = TBMTheme.colors
    val reducedMotion = LocalTBMReducedMotion.current
    val density = LocalDensity.current
    val scope = rememberCoroutineScope()
    val sheetShape = remember { RoundedCornerShape(topStart = SheetTopCornerRadius, topEnd = SheetTopCornerRadius) }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val screenHeightPx = with(density) { maxHeight.toPx() }
        val sortedFractions = remember(detents) { detents.map { it.toFraction() }.sorted() }
        val minFraction = sortedFractions.first()
        val maxFraction = sortedFractions.last()

        val animatable = remember { Animatable(0f) }
        var dragAccumPx by remember { mutableStateOf(0f) }

        LaunchedEffect(isPresented) {
            if (isPresented) {
                animatable.animateTo(
                    minFraction,
                    animationSpec = if (reducedMotion) snap() else spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMediumLow),
                )
            } else {
                animatable.animateTo(0f, animationSpec = if (reducedMotion) snap() else spring(stiffness = Spring.StiffnessMedium))
                onFullyDismissed()
            }
        }

        val liveFraction = (animatable.value - dragAccumPx / screenHeightPx).coerceIn(0f, maxFraction)

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.4f * (liveFraction / maxFraction).coerceIn(0f, 1f)))
                .clickable(
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() },
                ) { onRequestDismiss() },
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .fillMaxHeight(fraction = liveFraction.coerceIn(0.0001f, 1f))
                .shadow(elevation = 12.dp, shape = sheetShape, clip = false)
                .clip(sheetShape)
                .background(colors.secondaryBackground)
                .pointerInput(sortedFractions, screenHeightPx) {
                    detectVerticalDragGestures(
                        onDragEnd = {
                            val target = animatable.value - dragAccumPx / screenHeightPx
                            dragAccumPx = 0f
                            scope.launch {
                                if (target < minFraction * 0.6f) {
                                    onRequestDismiss()
                                } else {
                                    val snapped = sortedFractions.minByOrNull { abs(it - target) } ?: minFraction
                                    animatable.animateTo(
                                        snapped,
                                        animationSpec = if (reducedMotion) snap() else spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMedium),
                                    )
                                }
                            }
                        },
                        onDragCancel = { dragAccumPx = 0f },
                    ) { change, dragAmount ->
                        change.consume()
                        dragAccumPx += dragAmount
                    }
                },
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            if (showDragIndicator) {
                TBMPresentationDragIndicator()
            }
            content()
        }
    }
}
