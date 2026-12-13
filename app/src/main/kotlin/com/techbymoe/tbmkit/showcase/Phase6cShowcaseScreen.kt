package com.techbymoe.tbmkit.showcase

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.shapes.TBMContinuousRoundedCornerShape
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.effects.glass.TBMFrostedGlass
import com.techbymoe.tbmkit.effects.glass.TBMGlassButton
import com.techbymoe.tbmkit.effects.glass.TBMGlassCard
import com.techbymoe.tbmkit.effects.glass.TBMGlassContainer
import com.techbymoe.tbmkit.effects.glass.TBMGlassTabBar
import com.techbymoe.tbmkit.effects.glass.TBMGlassToolbar
import com.techbymoe.tbmkit.effects.glow.tbmGlow
import com.techbymoe.tbmkit.effects.material.TBMMaterialThickness
import com.techbymoe.tbmkit.effects.noise.tbmNoiseOverlay
import com.techbymoe.tbmkit.effects.reflection.TBMReflection
import com.techbymoe.tbmkit.effects.shadow.tbmGradientBorder
import com.techbymoe.tbmkit.effects.shadow.tbmShadow
import com.techbymoe.tbmkit.effects.vibrancy.tbmVibrancy
import com.techbymoe.tbmkit.graphics.gradient.TBMLinearGradient
import com.techbymoe.tbmkit.graphics.gradient.TBMMeshGradient
import com.techbymoe.tbmkit.graphics.shapes.TBMRoundedRectangle

/** Exercises the rest of Phase 6's effects: glass components, shadow, glow, gradient border, noise overlay, vibrancy, reflection. */
@Composable
fun Phase6cShowcaseScreen() {
    val colors = TBMTheme.colors
    val spacing = TBMTheme.spacing
    var lastTapped by remember { mutableStateOf("—") }

    Box(modifier = Modifier.fillMaxWidth()) {
        TBMGlassContainer(
            modifier = Modifier.fillMaxWidth(),
            backdrop = {
                TBMMeshGradient(
                    width = 3,
                    height = 2,
                    colors = listOf(
                        colors.systemIndigo, colors.systemPurple, colors.systemPink,
                        colors.systemBlue, colors.systemTeal, colors.systemGreen,
                    ),
                    modifier = Modifier.fillMaxWidth().height(2400.dp),
                )
            },
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(spacing.lg),
                verticalArrangement = Arrangement.spacedBy(spacing.lg),
            ) {
                TBMText("Phase 6c — Glass components & effects", style = TBMTheme.typography.largeTitle)
                TBMText("Last tapped: $lastTapped", style = TBMTheme.typography.footnote)

                TBMText("TBMGlassCard", style = TBMTheme.typography.headline)
                TBMGlassCard(modifier = Modifier.fillMaxWidth()) {
                    TBMText("A frosted content card, real backdrop blur.", style = TBMTheme.typography.body)
                }

                TBMText("TBMGlassButton", style = TBMTheme.typography.headline)
                Row(horizontalArrangement = Arrangement.spacedBy(spacing.md)) {
                    TBMGlassButton(text = "Glass A", onClick = { lastTapped = "Glass A" })
                    TBMGlassButton(text = "Glass B", onClick = { lastTapped = "Glass B" }, thickness = TBMMaterialThickness.UltraThin)
                }

                TBMText("TBMGlassToolbar", style = TBMTheme.typography.headline)
                TBMGlassToolbar(modifier = Modifier.fillMaxWidth()) {
                    TBMText("Toolbar left", style = TBMTheme.typography.body)
                    TBMText("Toolbar right", style = TBMTheme.typography.body)
                }

                TBMText("TBMGlassTabBar", style = TBMTheme.typography.headline)
                TBMGlassTabBar(modifier = Modifier.fillMaxWidth()) {
                    TBMText("Tab 1", style = TBMTheme.typography.footnote)
                    TBMText("Tab 2", style = TBMTheme.typography.footnote)
                    TBMText("Tab 3", style = TBMTheme.typography.footnote)
                }

                TBMText("Shadow + gradient border", style = TBMTheme.typography.headline)
                Row(horizontalArrangement = Arrangement.spacedBy(spacing.lg)) {
                    Box(
                        modifier = Modifier
                            .size(90.dp)
                            .tbmShadow(elevation = 12.dp, shape = TBMTheme.shapes.medium)
                            .clip(TBMTheme.shapes.medium)
                            .background(colors.secondaryBackground),
                    )
                    Box(
                        modifier = Modifier
                            .size(90.dp)
                            .tbmGradientBorder(
                                brush = TBMLinearGradient(listOf(colors.systemPink, colors.systemPurple, colors.systemBlue)),
                                width = 3.dp,
                                shape = TBMTheme.shapes.medium,
                            ),
                    )
                }

                TBMText("Glow", style = TBMTheme.typography.headline)
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .tbmGlow(color = colors.systemBlue, radius = 24.dp, cornerRadius = 18.dp)
                        .clip(TBMContinuousRoundedCornerShape(18.dp))
                        .background(colors.systemBlue),
                )

                TBMText("Noise overlay (on a flat fill)", style = TBMTheme.typography.headline)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(70.dp)
                        .background(colors.systemIndigo)
                        .tbmNoiseOverlay(opacity = 0.12f),
                )

                TBMText("Vibrancy (saturation boost on the right)", style = TBMTheme.typography.headline)
                Row(horizontalArrangement = Arrangement.spacedBy(spacing.md)) {
                    TBMMeshGradient(
                        width = 2,
                        height = 2,
                        colors = listOf(colors.systemRed, colors.systemGreen, colors.systemBlue, colors.systemYellow),
                        modifier = Modifier.size(90.dp),
                    )
                    TBMMeshGradient(
                        width = 2,
                        height = 2,
                        colors = listOf(colors.systemRed, colors.systemGreen, colors.systemBlue, colors.systemYellow),
                        modifier = Modifier.size(90.dp).tbmVibrancy(saturationBoost = 2.2f),
                    )
                }

                TBMText("Reflection", style = TBMTheme.typography.headline)
                TBMReflection(reflectionHeight = 50.dp) {
                    TBMRoundedRectangle(
                        cornerRadius = 14.dp,
                        modifier = Modifier.fillMaxWidth().height(90.dp),
                        fill = TBMLinearGradient(listOf(colors.systemOrange, colors.systemPink)),
                    )
                }

                TBMText("TBMFrostedGlass (raw building block)", style = TBMTheme.typography.headline)
                TBMFrostedGlass(modifier = Modifier.fillMaxWidth().height(70.dp)) {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        TBMText("Plain frosted panel, no border or padding assumptions", style = TBMTheme.typography.footnote)
                    }
                }
            }
        }
    }
}
