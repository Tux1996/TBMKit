package com.techbymoe.tbmkit.effects.glass

import android.os.Build
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.BlurEffect
import androidx.compose.ui.graphics.RenderEffect
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.layer.GraphicsLayer
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.onGloballyPositioned

/**
 * The real-backdrop-sampling half of TBMKit's glass effect. Android has no
 * automatic whole-window backdrop capture the way SwiftUI's materials get
 * for free, so this is the explicit ancestor a glass surface needs: it
 * records its own content into one [GraphicsLayer] each frame using
 * Compose UI 1.7's layer-capture API, draws it once plainly here (what you
 * actually see behind the glass), and lets [TBMGlassEffect] (a descendant,
 * in [content]) redraw that same recorded layer again — translated and
 * clipped to its own bounds, with a blur [RenderEffect] applied just for
 * that draw — so what shows through the glass is the real content behind
 * it, actually blurred, not a fake tinted rectangle standing in for it.
 *
 * [backdrop] and [content] are deliberately separate slots, not one
 * combined tree, for two reasons verified by actually running this on an
 * emulator, not just by it compiling (see TASKS.md):
 * - A [TBMGlassEffect] surface placed inside the captured [backdrop]
 *   would be re-entered while recording its own ancestor layer, which
 *   crashes the render thread natively.
 * - Recording the same content into *two* layers once each (rather than
 *   one layer drawn twice with its `renderEffect` toggled) produced a
 *   visible full-screen content duplication elsewhere in the tree — this
 *   single-layer, toggle-per-draw design avoids calling `record()` more
 *   than once per frame entirely.
 *
 * Real `RenderEffect`-based blur needs API 31+; below that, or under
 * "Reduce Transparency", [TBMGlassEffect] falls back to an opaque tint
 * with no blur sampling at all — see docs/limitations.md.
 */
@Composable
fun TBMGlassContainer(
    modifier: Modifier = Modifier,
    backdrop: @Composable () -> Unit,
    content: @Composable () -> Unit,
) {
    val backdropLayer = rememberGraphicsLayer()
    var containerCoordinates by remember { mutableStateOf<LayoutCoordinates?>(null) }

    Box(modifier = modifier.onGloballyPositioned { containerCoordinates = it }) {
        Box(
            modifier = Modifier.matchParentSize().drawWithContent {
                backdropLayer.renderEffect = null
                backdropLayer.record { this@drawWithContent.drawContent() }
                drawLayer(backdropLayer)
            },
        ) {
            backdrop()
        }

        val state = remember(backdropLayer) { TBMGlassBackdropState(backdropLayer) }
        CompositionLocalProvider(
            LocalTBMGlassBackdrop provides state,
            LocalTBMGlassContainerCoordinates provides { containerCoordinates },
        ) {
            content()
        }
    }
}

/** Shared state a descendant [TBMGlassEffect] reads to sample this container's already-recorded backdrop. */
internal class TBMGlassBackdropState(private val backdropLayer: GraphicsLayer) {
    /**
     * Draws the already-recorded backdrop layer with [radiusPx] of blur
     * applied just for this one draw, then restores the layer's previous
     * effect — so two glass surfaces with different thicknesses sampling
     * the same container don't fight over shared mutable state, and the
     * container's own plain (unblurred) draw earlier in the frame is
     * unaffected.
     */
    fun drawBlurred(radiusPx: Float, draw: (GraphicsLayer) -> Unit) {
        val previous = backdropLayer.renderEffect
        backdropLayer.renderEffect = if (Build.VERSION.SDK_INT >= 31 && radiusPx > 0f) {
            BlurEffect(radiusPx, radiusPx, TileMode.Decal)
        } else {
            null
        }
        draw(backdropLayer)
        backdropLayer.renderEffect = previous
    }
}

internal val LocalTBMGlassBackdrop = compositionLocalOf<TBMGlassBackdropState?> { null }
internal val LocalTBMGlassContainerCoordinates = compositionLocalOf<() -> LayoutCoordinates?> { { null } }
