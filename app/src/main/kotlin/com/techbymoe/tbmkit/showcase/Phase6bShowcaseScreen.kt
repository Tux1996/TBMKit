package com.techbymoe.tbmkit.showcase

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.effects.glass.TBMGlassContainer
import com.techbymoe.tbmkit.effects.glass.tbmGlassEffect
import com.techbymoe.tbmkit.effects.material.TBMMaterialThickness
import com.techbymoe.tbmkit.graphics.gradient.TBMMeshGradient

/**
 * A focused correctness check for the real-backdrop-blur mechanism before
 * building the rest of Phase 6's glass/effects components on top of it:
 * a busy mesh-gradient backdrop with two glass cards at different
 * positions. If the blur sampling/translation math is wrong, this shows
 * it immediately — either a solid color (no real sampling) or a visibly
 * misaligned blur (wrong offset) rather than the backdrop's own colors,
 * blurred, lining up with what's actually behind each card.
 */
@Composable
fun Phase6bShowcaseScreen() {
    val colors = TBMTheme.colors
    val spacing = TBMTheme.spacing

    Box(modifier = Modifier.fillMaxSize().padding(spacing.lg)) {
        TBMText(
            text = "Phase 6b — Glass backdrop blur check",
            style = TBMTheme.typography.largeTitle,
            modifier = Modifier.padding(bottom = spacing.sm),
        )

        Box(modifier = Modifier.fillMaxSize().padding(top = 48.dp)) {
            TBMGlassContainer(
                modifier = Modifier.fillMaxSize(),
                backdrop = {
                    TBMMeshGradient(
                        width = 3,
                        height = 3,
                        colors = listOf(
                            colors.systemPurple, colors.systemPink, colors.systemOrange,
                            colors.systemBlue, colors.systemTeal, colors.systemYellow,
                            colors.systemIndigo, colors.systemGreen, colors.systemRed,
                        ),
                        modifier = Modifier.fillMaxSize(),
                    )
                },
            ) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .offset(x = 24.dp, y = 40.dp)
                        .size(width = 220.dp, height = 120.dp)
                        .tbmGlassEffect(shape = TBMTheme.shapes.large, thickness = TBMMaterialThickness.Regular),
                    contentAlignment = Alignment.Center,
                ) {
                    TBMText("Glass card A", style = TBMTheme.typography.headline)
                }

                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .offset(x = (-24).dp, y = (-40).dp)
                        .size(width = 180.dp, height = 180.dp)
                        .tbmGlassEffect(shape = TBMTheme.shapes.extraLarge, thickness = TBMMaterialThickness.Thick),
                    contentAlignment = Alignment.Center,
                ) {
                    TBMText("Glass card B\n(Thick)", style = TBMTheme.typography.headline)
                }
            }
        }
    }
}
