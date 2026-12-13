package com.techbymoe.tbmkit.showcase

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalSharedTransitionApi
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
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.animations.TBMBlurFade
import com.techbymoe.tbmkit.animations.TBMEdge
import com.techbymoe.tbmkit.animations.TBMMatchedGeometryLayout
import com.techbymoe.tbmkit.animations.TBMTransition
import com.techbymoe.tbmkit.animations.haptics.TBMHapticStyle
import com.techbymoe.tbmkit.animations.haptics.rememberTBMHaptics
import com.techbymoe.tbmkit.animations.tbmMatchedGeometry
import com.techbymoe.tbmkit.controls.button.TBMButton
import com.techbymoe.tbmkit.controls.button.TBMButtonStyle
import com.techbymoe.tbmkit.core.shapes.TBMContinuousRoundedCornerShape
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import androidx.compose.foundation.background
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color

/** Exercises Phase 6d's animation engine and haptics: named springs/transitions, blur fade, matched geometry, haptic styles. */
@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun Phase6dShowcaseScreen() {
    val colors = TBMTheme.colors
    val spacing = TBMTheme.spacing
    val haptics = rememberTBMHaptics()
    var lastHaptic by remember { mutableStateOf("—") }

    var showFade by remember { mutableStateOf(true) }
    var showScale by remember { mutableStateOf(true) }
    var showSlide by remember { mutableStateOf(true) }
    var showExpand by remember { mutableStateOf(true) }
    var showBlur by remember { mutableStateOf(true) }
    var geometryToggled by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(spacing.lg),
        verticalArrangement = Arrangement.spacedBy(spacing.lg),
    ) {
        TBMText("Phase 6d — Animation engine & haptics", style = TBMTheme.typography.largeTitle)
        TBMText("Last haptic: $lastHaptic", style = TBMTheme.typography.footnote)

        TBMText("Haptic styles", style = TBMTheme.typography.headline)
        Row(horizontalArrangement = Arrangement.spacedBy(spacing.sm)) {
            listOf(
                TBMHapticStyle.Light, TBMHapticStyle.Medium, TBMHapticStyle.Heavy,
                TBMHapticStyle.Success, TBMHapticStyle.Error,
            ).forEach { style ->
                TBMButton(
                    text = style.name,
                    style = TBMButtonStyle.Bordered,
                    onClick = { haptics.perform(style); lastHaptic = style.name },
                )
            }
        }

        TBMText("Transitions (tap to toggle)", style = TBMTheme.typography.headline)

        TBMButton(text = "Toggle fade", style = TBMButtonStyle.Plain, onClick = { showFade = !showFade })
        val (fadeIn, fadeOut) = TBMTransition.fade()
        AnimatedVisibility(visible = showFade, enter = fadeIn, exit = fadeOut) {
            DemoChip(colors.systemBlue, "Fade")
        }

        TBMButton(text = "Toggle scale", style = TBMButtonStyle.Plain, onClick = { showScale = !showScale })
        val (scaleIn, scaleOut) = TBMTransition.scale()
        AnimatedVisibility(visible = showScale, enter = scaleIn, exit = scaleOut) {
            DemoChip(colors.systemGreen, "Scale")
        }

        TBMButton(text = "Toggle slide", style = TBMButtonStyle.Plain, onClick = { showSlide = !showSlide })
        val (moveIn, moveOut) = TBMTransition.move(TBMEdge.Leading)
        AnimatedVisibility(visible = showSlide, enter = moveIn, exit = moveOut) {
            DemoChip(colors.systemOrange, "Move(.leading)")
        }

        TBMButton(text = "Toggle expand/collapse", style = TBMButtonStyle.Plain, onClick = { showExpand = !showExpand })
        val (expandIn, collapseOut) = TBMTransition.expandCollapse()
        AnimatedVisibility(visible = showExpand, enter = expandIn, exit = collapseOut) {
            DemoChip(colors.systemPurple, "Expand/collapse")
        }

        TBMButton(text = "Toggle blur fade", style = TBMButtonStyle.Plain, onClick = { showBlur = !showBlur })
        TBMBlurFade(visible = showBlur) {
            DemoChip(colors.systemPink, "Blur fade")
        }

        TBMText("Matched geometry (tap to move)", style = TBMTheme.typography.headline)
        TBMMatchedGeometryLayout {
            AnimatedVisibility(visible = true) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(70.dp),
                    contentAlignment = if (geometryToggled) Alignment.CenterEnd else Alignment.CenterStart,
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .tbmMatchedGeometry("geometryDemo", this@TBMMatchedGeometryLayout, this@AnimatedVisibility)
                            .clip(TBMContinuousRoundedCornerShape(14.dp))
                            .background(colors.systemTeal),
                    )
                }
            }
        }
        TBMButton(
            text = "Move it",
            style = TBMButtonStyle.BorderedProminent,
            onClick = { geometryToggled = !geometryToggled },
        )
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
