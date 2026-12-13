package com.techbymoe.tbmkit.effects.reflection

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.unit.Dp

/**
 * SwiftUI has no built-in reflection modifier either, but a faded mirror
 * copy below content is common iOS chrome (Music's album art, for one).
 * Captures [content] once into a [androidx.compose.ui.graphics.layer.GraphicsLayer]
 * (Compose UI 1.7's layer-capture API — the same mechanism
 * [com.techbymoe.tbmkit.effects.glass.TBMGlassContainer] uses for real
 * backdrop blur), draws it normally, then redraws that same layer flipped
 * vertically beneath it with a real alpha-gradient mask
 * ([BlendMode.DstIn]) fading it toward transparent — not a flat
 * low-opacity copy, which wouldn't fade.
 */
@Composable
fun TBMReflection(
    modifier: Modifier = Modifier,
    reflectionHeight: Dp,
    fadeStartAlpha: Float = 0.35f,
    content: @Composable () -> Unit,
) {
    val layer = rememberGraphicsLayer()

    Column(modifier = modifier) {
        Box(
            modifier = Modifier.drawWithContent {
                layer.record { this@drawWithContent.drawContent() }
                drawLayer(layer)
            },
        ) {
            content()
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(reflectionHeight)
                .drawWithContent {
                    scale(scaleX = 1f, scaleY = -1f, pivot = Offset(size.width / 2f, 0f)) {
                        drawLayer(layer)
                    }
                    drawRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color.Black.copy(alpha = fadeStartAlpha), Color.Transparent),
                        ),
                        blendMode = BlendMode.DstIn,
                    )
                },
        )
    }
}
