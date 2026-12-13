package com.techbymoe.tbmkit.showcase.effects

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.animations.TBMBlurFade
import com.techbymoe.tbmkit.animations.TBMEdge
import com.techbymoe.tbmkit.animations.TBMTransition
import com.techbymoe.tbmkit.animations.haptics.TBMHapticStyle
import com.techbymoe.tbmkit.animations.haptics.rememberTBMHaptics
import com.techbymoe.tbmkit.controls.button.TBMButton
import com.techbymoe.tbmkit.controls.button.TBMButtonStyle
import com.techbymoe.tbmkit.core.accessibility.LocalTBMReducedTransparency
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
import com.techbymoe.tbmkit.effects.shadow.tbmGradientBorder
import com.techbymoe.tbmkit.effects.shadow.tbmShadow
import com.techbymoe.tbmkit.graphics.gradient.TBMAngularGradient
import com.techbymoe.tbmkit.graphics.gradient.TBMLinearGradient
import com.techbymoe.tbmkit.graphics.gradient.TBMMeshGradient
import com.techbymoe.tbmkit.graphics.gradient.TBMRadialGradient
import com.techbymoe.tbmkit.graphics.shapes.TBMRoundedRectangle
import com.techbymoe.tbmkit.navigation.bar.TBMLargeTitleNavigationBar

/**
 * The Effects tab (spec section 21): a curated tour of Phase 6's graphics
 * and effects engine, organized by the spec's own bullet list — glass,
 * background blur, gradients, shadows, transparency, spring animations
 * and interactive transitions, haptic feedback. Content here is adapted
 * from the Phase 6 dev-harness screens (already verified on-device), not
 * rebuilt from scratch, now under a real large-title header and grouped
 * by what each effect demonstrates rather than by which commit built it.
 * `TBMRefraction` isn't demonstrated — it's still deferred (see TASKS.md).
 */
@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun TBMEffectsTabScreen() {
    val colors = TBMTheme.colors
    val spacing = TBMTheme.spacing
    val haptics = rememberTBMHaptics()
    var lastHaptic by remember { mutableStateOf("—") }
    var reducedTransparencyDemo by remember { mutableStateOf(false) }

    var showFade by remember { mutableStateOf(true) }
    var showScale by remember { mutableStateOf(true) }
    var showSlide by remember { mutableStateOf(true) }
    var showBlur by remember { mutableStateOf(true) }

    Column(modifier = Modifier.fillMaxWidth()) {
        TBMLargeTitleNavigationBar(title = "Effects", collapseFraction = 0f)
        LazyColumn(contentPadding = PaddingValues(spacing.lg), verticalArrangement = Arrangement.spacedBy(spacing.xl)) {
            item {
                EffectSection(title = "Glass effects") {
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
                                modifier = Modifier.fillMaxWidth().height(420.dp),
                            )
                        },
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(spacing.md), modifier = Modifier.padding(spacing.sm)) {
                            TBMGlassCard(modifier = Modifier.fillMaxWidth()) {
                                TBMText("Real backdrop blur, sampling the gradient behind it.", style = TBMTheme.typography.body)
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(spacing.md)) {
                                TBMGlassButton(text = "Glass", onClick = {})
                                TBMGlassButton(text = "Ultra thin", onClick = {}, thickness = TBMMaterialThickness.UltraThin)
                            }
                            TBMGlassToolbar(modifier = Modifier.fillMaxWidth()) {
                                TBMText("Toolbar left", style = TBMTheme.typography.body)
                                TBMText("Toolbar right", style = TBMTheme.typography.body)
                            }
                            TBMGlassTabBar(modifier = Modifier.fillMaxWidth()) {
                                TBMText("Tab 1", style = TBMTheme.typography.footnote)
                                TBMText("Tab 2", style = TBMTheme.typography.footnote)
                                TBMText("Tab 3", style = TBMTheme.typography.footnote)
                            }
                        }
                    }
                }
            }
            item {
                EffectSection(
                    title = "Background blur",
                    note = "TBMFrostedGlass is the raw building block glass components above are made from — a real GraphicsLayer capture of whatever's behind it, not a foreground-blur stand-in.",
                ) {
                    TBMFrostedGlass(modifier = Modifier.fillMaxWidth().height(64.dp)) {
                        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                            TBMText("Plain frosted panel", style = TBMTheme.typography.footnote)
                        }
                    }
                }
            }
            item {
                EffectSection(
                    title = "Refraction",
                    note = "Not yet implemented — tracked as deferred in TASKS.md, not silently skipped.",
                ) {}
            }
            item {
                EffectSection(title = "Gradients") {
                    Row(horizontalArrangement = Arrangement.spacedBy(spacing.md)) {
                        TBMRoundedRectangle(
                            cornerRadius = 14.dp,
                            modifier = Modifier.size(72.dp),
                            fill = TBMLinearGradient(listOf(colors.systemBlue, colors.systemPurple)),
                        )
                        TBMRoundedRectangle(
                            cornerRadius = 14.dp,
                            modifier = Modifier.size(72.dp),
                            fill = TBMRadialGradient(listOf(colors.systemOrange, colors.systemPink)),
                        )
                        TBMRoundedRectangle(
                            cornerRadius = 14.dp,
                            modifier = Modifier.size(72.dp),
                            fill = TBMAngularGradient(listOf(colors.systemGreen, colors.systemTeal, colors.systemBlue, colors.systemGreen)),
                        )
                        TBMMeshGradient(
                            width = 2,
                            height = 2,
                            colors = listOf(colors.systemRed, colors.systemYellow, colors.systemBlue, colors.systemPurple),
                            modifier = Modifier.size(72.dp),
                        )
                    }
                }
            }
            item {
                EffectSection(title = "Shadows") {
                    Row(horizontalArrangement = Arrangement.spacedBy(spacing.lg)) {
                        Box(
                            modifier = Modifier
                                .size(80.dp)
                                .tbmShadow(elevation = 12.dp, shape = TBMTheme.shapes.medium)
                                .clip(TBMTheme.shapes.medium)
                                .background(colors.secondaryBackground),
                        )
                        Box(
                            modifier = Modifier
                                .size(80.dp)
                                .tbmGradientBorder(
                                    brush = TBMLinearGradient(listOf(colors.systemPink, colors.systemPurple, colors.systemBlue)),
                                    width = 3.dp,
                                    shape = TBMTheme.shapes.medium,
                                ),
                        )
                        Box(
                            modifier = Modifier
                                .size(80.dp)
                                .tbmGlow(color = colors.systemBlue, radius = 22.dp, cornerRadius = 16.dp)
                                .clip(TBMContinuousRoundedCornerShape(16.dp))
                                .background(colors.systemBlue),
                        )
                    }
                }
            }
            item {
                EffectSection(
                    title = "Transparency",
                    note = "Glass surfaces fall back to an opaque tint under Reduce Transparency, rather than ignoring it.",
                ) {
                    TBMButton(
                        text = if (reducedTransparencyDemo) "Reduced: on" else "Reduced: off",
                        style = TBMButtonStyle.Bordered,
                        onClick = { reducedTransparencyDemo = !reducedTransparencyDemo },
                        modifier = Modifier.padding(bottom = spacing.sm),
                    )
                    CompositionLocalProvider(LocalTBMReducedTransparency provides reducedTransparencyDemo) {
                        TBMGlassContainer(
                            modifier = Modifier.fillMaxWidth().height(90.dp),
                            backdrop = {
                                TBMMeshGradient(
                                    width = 2, height = 2,
                                    colors = listOf(colors.systemGreen, colors.systemBlue, colors.systemPurple, colors.systemPink),
                                    modifier = Modifier.fillMaxWidth().height(90.dp),
                                )
                            },
                        ) {
                            TBMGlassCard(modifier = Modifier.size(width = 160.dp, height = 70.dp)) {
                                TBMText("Glass", style = TBMTheme.typography.headline)
                            }
                        }
                    }
                }
            }
            item {
                EffectSection(
                    title = "Spring animations & interactive transitions",
                    note = "Each toggle below runs on a named TBMAnimation spring spec, not an ad hoc tween.",
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                        TBMButton(text = "Toggle fade", style = TBMButtonStyle.Plain, onClick = { showFade = !showFade })
                        val (fadeIn, fadeOut) = TBMTransition.fade()
                        AnimatedVisibility(visible = showFade, enter = fadeIn, exit = fadeOut) { DemoChip(colors.systemBlue, "Fade") }

                        TBMButton(text = "Toggle scale", style = TBMButtonStyle.Plain, onClick = { showScale = !showScale })
                        val (scaleIn, scaleOut) = TBMTransition.scale()
                        AnimatedVisibility(visible = showScale, enter = scaleIn, exit = scaleOut) { DemoChip(colors.systemGreen, "Scale") }

                        TBMButton(text = "Toggle slide", style = TBMButtonStyle.Plain, onClick = { showSlide = !showSlide })
                        val (moveIn, moveOut) = TBMTransition.move(TBMEdge.Leading)
                        AnimatedVisibility(visible = showSlide, enter = moveIn, exit = moveOut) { DemoChip(colors.systemOrange, "Move") }

                        TBMButton(text = "Toggle blur fade", style = TBMButtonStyle.Plain, onClick = { showBlur = !showBlur })
                        TBMBlurFade(visible = showBlur) { DemoChip(colors.systemPink, "Blur fade") }
                    }
                }
            }
            item {
                EffectSection(title = "Haptic feedback") {
                    Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                        TBMText("Last haptic: $lastHaptic", style = TBMTheme.typography.footnote, color = colors.secondaryLabel)
                        Row(horizontalArrangement = Arrangement.spacedBy(spacing.sm)) {
                            listOf(TBMHapticStyle.Light, TBMHapticStyle.Medium, TBMHapticStyle.Heavy, TBMHapticStyle.Success, TBMHapticStyle.Error).forEach { style ->
                                TBMButton(
                                    text = style.name,
                                    style = TBMButtonStyle.Bordered,
                                    onClick = { haptics.perform(style); lastHaptic = style.name },
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EffectSection(title: String, note: String? = null, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm)) {
        TBMText(title, style = TBMTheme.typography.title3.copy(fontWeight = androidx.compose.ui.text.font.FontWeight.Bold), color = TBMTheme.colors.label)
        note?.let { TBMText(it, style = TBMTheme.typography.footnote, color = TBMTheme.colors.secondaryLabel) }
        content()
    }
}

@Composable
private fun DemoChip(color: Color, label: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(TBMContinuousRoundedCornerShape(14.dp))
            .background(color),
        contentAlignment = Alignment.Center,
    ) {
        TBMText(label, style = TBMTheme.typography.headline, color = Color.White)
    }
}
