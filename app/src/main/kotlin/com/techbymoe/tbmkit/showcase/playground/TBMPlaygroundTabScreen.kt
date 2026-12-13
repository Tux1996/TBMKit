package com.techbymoe.tbmkit.showcase.playground

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techbymoe.tbmkit.animations.haptics.TBMHapticStyle
import com.techbymoe.tbmkit.animations.haptics.rememberTBMHaptics
import com.techbymoe.tbmkit.controls.button.TBMButton
import com.techbymoe.tbmkit.controls.button.TBMButtonStyle
import com.techbymoe.tbmkit.controls.segmented.TBMSegmentedControl
import com.techbymoe.tbmkit.controls.slider.TBMSlider
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.shapes.TBMContinuousRoundedCornerShape
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.effects.glass.TBMGlassCard
import com.techbymoe.tbmkit.effects.glass.TBMGlassContainer
import com.techbymoe.tbmkit.effects.material.TBMMaterialThickness
import com.techbymoe.tbmkit.effects.shadow.tbmShadow
import com.techbymoe.tbmkit.graphics.gradient.TBMMeshGradient
import com.techbymoe.tbmkit.navigation.bar.TBMLargeTitleNavigationBar
import kotlin.math.roundToInt

private enum class PlaygroundStyle(val label: String) { Card("Card"), Button("Button"), GlassCard("Glass Card") }
private enum class PlaygroundWeight(val label: String, val fontWeight: FontWeight) {
    Regular("Regular", FontWeight.Normal),
    Semibold("Semibold", FontWeight.SemiBold),
    Bold("Bold", FontWeight.Bold),
}
private data class PlaygroundColorOption(val label: String, val code: String, val color: (com.techbymoe.tbmkit.core.colors.TBMColorScheme) -> Color)

private val PlaygroundColors = listOf(
    PlaygroundColorOption("Blue", "systemBlue") { it.systemBlue },
    PlaygroundColorOption("Green", "systemGreen") { it.systemGreen },
    PlaygroundColorOption("Orange", "systemOrange") { it.systemOrange },
    PlaygroundColorOption("Pink", "systemPink") { it.systemPink },
    PlaygroundColorOption("Purple", "systemPurple") { it.systemPurple },
    PlaygroundColorOption("Teal", "systemTeal") { it.systemTeal },
)

/**
 * The Playground tab (spec section 21): live property controls over a
 * preview, generating real, copyable Kotlin code from the current
 * configuration — not a static code sample, the actual values the sliders
 * and pickers are set to right now.
 */
@Composable
fun TBMPlaygroundTabScreen() {
    val colors = TBMTheme.colors
    val spacing = TBMTheme.spacing
    val clipboard = LocalClipboardManager.current
    val haptics = rememberTBMHaptics()

    var style by remember { mutableStateOf(PlaygroundStyle.Card) }
    var width by remember { mutableFloatStateOf(220f) }
    var height by remember { mutableFloatStateOf(100f) }
    var cornerRadius by remember { mutableFloatStateOf(16f) }
    var padding by remember { mutableFloatStateOf(16f) }
    var fontSize by remember { mutableFloatStateOf(17f) }
    var weight by remember { mutableStateOf(PlaygroundWeight.Semibold) }
    var colorOption by remember { mutableStateOf(PlaygroundColors[0]) }
    var opacity by remember { mutableFloatStateOf(1f) }
    var shadowElevation by remember { mutableFloatStateOf(6f) }
    var glassThickness by remember { mutableStateOf(TBMMaterialThickness.Regular) }
    var animationDurationMs by remember { mutableFloatStateOf(300f) }
    var springStiffness by remember { mutableFloatStateOf(Spring.StiffnessMedium) }
    var springDamping by remember { mutableFloatStateOf(Spring.DampingRatioNoBouncy) }
    var animateToggle by remember { mutableStateOf(false) }
    var copied by remember { mutableStateOf(false) }

    val previewColor = colorOption.color(colors)
    val animatedScale by androidx.compose.animation.core.animateFloatAsState(
        targetValue = if (animateToggle) 1.12f else 1f,
        animationSpec = spring(dampingRatio = springDamping, stiffness = springStiffness),
        label = "playgroundScale",
    )
    val animatedRotation by androidx.compose.animation.core.animateFloatAsState(
        targetValue = if (animateToggle) 360f else 0f,
        animationSpec = tween(durationMillis = animationDurationMs.roundToInt()),
        label = "playgroundRotation",
    )

    Column(modifier = Modifier.fillMaxWidth()) {
        TBMLargeTitleNavigationBar(title = "Playground", collapseFraction = 0f)
        LazyColumn(contentPadding = PaddingValues(spacing.lg), verticalArrangement = Arrangement.spacedBy(spacing.xl)) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                    TBMText("Preview", style = TBMTheme.typography.headline, color = colors.label)
                    Box(
                        modifier = Modifier.fillMaxWidth().height(180.dp).background(colors.secondaryGroupedBackground),
                        contentAlignment = Alignment.Center,
                    ) {
                        PlaygroundPreview(
                            style = style,
                            width = width.dp,
                            height = height.dp,
                            cornerRadius = cornerRadius.dp,
                            contentPadding = padding.dp,
                            fontSize = fontSize.sp,
                            fontWeight = weight.fontWeight,
                            color = previewColor,
                            opacity = opacity,
                            shadowElevation = shadowElevation.dp,
                            glassThickness = glassThickness,
                            modifier = Modifier.scale(animatedScale).rotate(animatedRotation),
                        )
                    }
                    TBMButton(
                        text = "Animate",
                        style = TBMButtonStyle.Bordered,
                        onClick = { animateToggle = !animateToggle; haptics.perform(TBMHapticStyle.Light) },
                    )
                }
            }
            item {
                PlaygroundSection(title = "Component style") {
                    TBMSegmentedControl(items = PlaygroundStyle.entries, selected = style, onSelectedChange = { style = it }) {
                        TBMText(it.label, style = TBMTheme.typography.footnote)
                    }
                }
            }
            item {
                PlaygroundSection(title = "Layout") {
                    PlaygroundSliderRow("Width", width, 80f..320f, "dp") { width = it }
                    PlaygroundSliderRow("Height", height, 60f..220f, "dp") { height = it }
                    PlaygroundSliderRow("Corner radius", cornerRadius, 0f..48f, "dp") { cornerRadius = it }
                    PlaygroundSliderRow("Padding", padding, 0f..32f, "dp") { padding = it }
                }
            }
            item {
                PlaygroundSection(title = "Typography") {
                    PlaygroundSliderRow("Font size", fontSize, 11f..34f, "sp") { fontSize = it }
                    TBMSegmentedControl(items = PlaygroundWeight.entries, selected = weight, onSelectedChange = { weight = it }) {
                        TBMText(it.label, style = TBMTheme.typography.footnote)
                    }
                }
            }
            item {
                PlaygroundSection(title = "Color & opacity") {
                    Row(horizontalArrangement = Arrangement.spacedBy(spacing.sm)) {
                        PlaygroundColors.forEach { option ->
                            val swatchColor = option.color(colors)
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .background(swatchColor)
                                    .then(
                                        if (option == colorOption) {
                                            Modifier.border(2.dp, colors.label, CircleShape)
                                        } else Modifier,
                                    )
                                    .tbmPressable(contentDescription = option.label) { colorOption = option },
                            )
                        }
                    }
                    PlaygroundSliderRow("Opacity", opacity, 0.2f..1f, "") { opacity = it }
                }
            }
            item {
                PlaygroundSection(title = "Shadow & glass thickness") {
                    PlaygroundSliderRow("Shadow elevation", shadowElevation, 0f..24f, "dp") { shadowElevation = it }
                    if (style == PlaygroundStyle.GlassCard) {
                        TBMSegmentedControl(items = TBMMaterialThickness.entries, selected = glassThickness, onSelectedChange = { glassThickness = it }) {
                            TBMText(it.name, style = TBMTheme.typography.caption1)
                        }
                    } else {
                        TBMText(
                            "Glass thickness only applies to the Glass Card style — this library ties blur radius to a thickness level, not a free-standing number.",
                            style = TBMTheme.typography.footnote,
                            color = colors.secondaryLabel,
                        )
                    }
                }
            }
            item {
                PlaygroundSection(title = "Animation") {
                    PlaygroundSliderRow("Duration", animationDurationMs, 100f..1000f, "ms") { animationDurationMs = it }
                    PlaygroundSliderRow("Spring stiffness", springStiffness, 50f..1500f, "") { springStiffness = it }
                    PlaygroundSliderRow("Damping ratio", springDamping, 0.1f..2f, "") { springDamping = it }
                }
            }
            item {
                PlaygroundSection(title = "Generated code") {
                    val code = remember(style, width, height, cornerRadius, padding, fontSize, weight, colorOption, opacity, shadowElevation, glassThickness, animationDurationMs, springStiffness, springDamping) {
                        generatePlaygroundCode(style, width, height, cornerRadius, padding, fontSize, weight, colorOption, opacity, shadowElevation, glassThickness, animationDurationMs, springStiffness, springDamping)
                    }
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(TBMContinuousRoundedCornerShape(12.dp))
                            .background(colors.tertiaryBackground)
                            .padding(spacing.md),
                    ) {
                        TBMText(code, style = TBMTheme.typography.footnote.copy(fontFamily = FontFamily.Monospace), color = colors.label)
                    }
                    TBMButton(
                        text = if (copied) "Copied!" else "Copy code",
                        style = TBMButtonStyle.Bordered,
                        onClick = { clipboard.setText(AnnotatedString(code)); copied = true },
                    )
                }
            }
        }
    }
}

@Composable
private fun PlaygroundPreview(
    style: PlaygroundStyle,
    width: androidx.compose.ui.unit.Dp,
    height: androidx.compose.ui.unit.Dp,
    cornerRadius: androidx.compose.ui.unit.Dp,
    contentPadding: androidx.compose.ui.unit.Dp,
    fontSize: androidx.compose.ui.unit.TextUnit,
    fontWeight: FontWeight,
    color: Color,
    opacity: Float,
    shadowElevation: androidx.compose.ui.unit.Dp,
    glassThickness: TBMMaterialThickness,
    modifier: Modifier = Modifier,
) {
    val shape = TBMContinuousRoundedCornerShape(cornerRadius)
    when (style) {
        PlaygroundStyle.Button -> {
            TBMButton(
                text = "Preview",
                style = TBMButtonStyle.BorderedProminent,
                onClick = {},
                modifier = modifier.size(width, height).alpha(opacity),
            )
        }
        PlaygroundStyle.Card -> {
            Box(
                modifier = modifier
                    .size(width, height)
                    .alpha(opacity)
                    .tbmShadow(elevation = shadowElevation, shape = shape)
                    .clip(shape)
                    .background(color)
                    .padding(contentPadding),
                contentAlignment = Alignment.Center,
            ) {
                TBMText("Preview", style = TBMTheme.typography.body.copy(fontSize = fontSize, fontWeight = fontWeight), color = Color.White)
            }
        }
        PlaygroundStyle.GlassCard -> {
            TBMGlassContainer(
                modifier = modifier.size(width, height).alpha(opacity),
                backdrop = {
                    TBMMeshGradient(
                        width = 2, height = 2,
                        colors = listOf(color, Color.White, color, Color.White),
                        modifier = Modifier.size(width, height),
                    )
                },
            ) {
                TBMGlassCard(modifier = Modifier.size(width, height), shape = shape, thickness = glassThickness) {
                    Box(modifier = Modifier.fillMaxWidth().padding(contentPadding), contentAlignment = Alignment.Center) {
                        TBMText("Preview", style = TBMTheme.typography.body.copy(fontSize = fontSize, fontWeight = fontWeight))
                    }
                }
            }
        }
    }
}

@Composable
private fun PlaygroundSection(title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm)) {
        TBMText(title, style = TBMTheme.typography.title3.copy(fontWeight = FontWeight.Bold), color = TBMTheme.colors.label)
        content()
    }
}

@Composable
private fun PlaygroundSliderRow(label: String, value: Float, range: ClosedFloatingPointRange<Float>, unit: String, onValueChange: (Float) -> Unit) {
    val displayValue = if (unit == "dp" || unit == "sp" || unit == "ms") value.roundToInt().toString() else "%.2f".format(value)
    Column {
        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            TBMText(label, style = TBMTheme.typography.footnote, color = TBMTheme.colors.secondaryLabel)
            TBMText("$displayValue$unit", style = TBMTheme.typography.footnote, color = TBMTheme.colors.secondaryLabel)
        }
        TBMSlider(value = value, onValueChange = onValueChange, valueRange = range, modifier = Modifier.fillMaxWidth())
    }
}

private fun generatePlaygroundCode(
    style: PlaygroundStyle,
    width: Float,
    height: Float,
    cornerRadius: Float,
    padding: Float,
    fontSize: Float,
    weight: PlaygroundWeight,
    colorOption: PlaygroundColorOption,
    opacity: Float,
    shadowElevation: Float,
    glassThickness: TBMMaterialThickness,
    animationDurationMs: Float,
    springStiffness: Float,
    springDamping: Float,
): String {
    val w = width.roundToInt()
    val h = height.roundToInt()
    val r = cornerRadius.roundToInt()
    val p = padding.roundToInt()
    val fs = fontSize.roundToInt()
    return when (style) {
        PlaygroundStyle.Button -> """
            TBMButton(
                text = "Preview",
                style = TBMButtonStyle.BorderedProminent,
                onClick = { /* ... */ },
                modifier = Modifier.size(${w}.dp, ${h}.dp).alpha(${"%.2f".format(opacity)}f),
            )
        """.trimIndent()
        PlaygroundStyle.Card -> """
            Box(
                modifier = Modifier
                    .size(${w}.dp, ${h}.dp)
                    .alpha(${"%.2f".format(opacity)}f)
                    .tbmShadow(elevation = ${shadowElevation.roundToInt()}.dp, shape = TBMContinuousRoundedCornerShape(${r}.dp))
                    .clip(TBMContinuousRoundedCornerShape(${r}.dp))
                    .background(TBMTheme.colors.${colorOption.code})
                    .padding(${p}.dp),
            ) {
                TBMText("Preview", fontSize = ${fs}.sp, fontWeight = FontWeight.${weight.label})
            }
        """.trimIndent()
        PlaygroundStyle.GlassCard -> """
            TBMGlassContainer(backdrop = { /* ... */ }) {
                TBMGlassCard(
                    modifier = Modifier.size(${w}.dp, ${h}.dp),
                    shape = TBMContinuousRoundedCornerShape(${r}.dp),
                    thickness = TBMMaterialThickness.${glassThickness.name},
                ) {
                    TBMText("Preview", fontSize = ${fs}.sp, fontWeight = FontWeight.${weight.label})
                }
            }
        """.trimIndent()
    } + "\n\n// Animation: spring(dampingRatio = ${"%.2f".format(springDamping)}f, stiffness = ${springStiffness.roundToInt()}f)" +
        "\n// or: tween(durationMillis = ${animationDurationMs.roundToInt()})"
}
