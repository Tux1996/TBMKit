package com.techbymoe.tbmkit.controls.colorpicker

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import com.techbymoe.tbmkit.controls.slider.TBMSlider
import com.techbymoe.tbmkit.core.accessibility.tbmSemantics
import com.techbymoe.tbmkit.core.colors.TBMColor
import com.techbymoe.tbmkit.core.colors.TBMDynamicColor
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `ColorPicker` — a circular swatch button that reveals a popup
 * with the system color presets plus real RGB sliders ([TBMSlider], not a
 * stub) for a fully custom color.
 */
@Composable
fun TBMColorPicker(
    color: Color,
    onColorChange: (Color) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
) {
    var expanded by remember { mutableStateOf(false) }
    val colors = TBMTheme.colors

    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
        label?.let { TBMText(text = it, style = TBMTheme.typography.body) }
        Box {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(color)
                    .border(1.dp, colors.separator, CircleShape)
                    .tbmSemantics(role = Role.Button, contentDescription = "Color picker", enabled = true)
                    .clickable(
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() },
                    ) { expanded = true },
            )
            if (expanded) {
                Popup(
                    alignment = Alignment.TopEnd,
                    onDismissRequest = { expanded = false },
                    properties = PopupProperties(focusable = true),
                ) {
                    TBMColorPickerPopup(color = color, onColorChange = onColorChange)
                }
            }
        }
    }
}

@Composable
private fun TBMColorPickerPopup(color: Color, onColorChange: (Color) -> Unit) {
    val colors = TBMTheme.colors
    val presets = remember {
        listOf(
            TBMColor.SystemRed, TBMColor.SystemOrange, TBMColor.SystemYellow,
            TBMColor.SystemGreen, TBMColor.SystemTeal, TBMColor.SystemBlue,
            TBMColor.SystemIndigo, TBMColor.SystemPurple, TBMColor.SystemPink,
        )
    }

    Column(
        modifier = Modifier
            .shadow(elevation = 8.dp, shape = TBMTheme.shapes.medium, clip = false)
            .clip(TBMTheme.shapes.medium)
            .background(colors.tertiaryBackground)
            .padding(16.dp)
            .width(240.dp),
        verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.md),
    ) {
        TBMText(text = "Colors", style = TBMTheme.typography.headline)
        TBMColorPresetGrid(presets = presets, isDark = colors.isDark, onColorChange = onColorChange)

        TBMText(text = "Custom", style = TBMTheme.typography.footnote, color = colors.secondaryLabel)
        TBMColorChannelSlider(label = "R", value = color.red, onValueChange = { onColorChange(color.copy(red = it)) })
        TBMColorChannelSlider(label = "G", value = color.green, onValueChange = { onColorChange(color.copy(green = it)) })
        TBMColorChannelSlider(label = "B", value = color.blue, onValueChange = { onColorChange(color.copy(blue = it)) })
    }
}

@Composable
private fun TBMColorPresetGrid(presets: List<TBMDynamicColor>, isDark: Boolean, onColorChange: (Color) -> Unit) {
    presets.chunked(5).forEach { rowColors ->
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            rowColors.forEach { dynamic ->
                val resolved = dynamic.resolve(isDark)
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(resolved)
                        .tbmSemantics(role = Role.Button, contentDescription = "Preset color", enabled = true)
                        .clickable(
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() },
                        ) { onColorChange(resolved) },
                )
            }
        }
    }
}

@Composable
private fun TBMColorChannelSlider(label: String, value: Float, onValueChange: (Float) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm)) {
        TBMText(text = label, modifier = Modifier.width(16.dp))
        TBMSlider(value = value, onValueChange = onValueChange, modifier = Modifier.weight(1f))
    }
}
