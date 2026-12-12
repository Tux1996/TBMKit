package com.techbymoe.tbmkit.showcase

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.controls.button.TBMButton
import com.techbymoe.tbmkit.controls.button.TBMButtonShape
import com.techbymoe.tbmkit.controls.button.TBMButtonStyle
import com.techbymoe.tbmkit.controls.button.TBMIconButton
import com.techbymoe.tbmkit.controls.edit.TBMEditButton
import com.techbymoe.tbmkit.controls.link.TBMLink
import com.techbymoe.tbmkit.controls.paste.TBMPasteButton
import com.techbymoe.tbmkit.controls.segmented.TBMSegmentedControl
import com.techbymoe.tbmkit.controls.share.TBMShareButton
import com.techbymoe.tbmkit.controls.slider.TBMRangeSlider
import com.techbymoe.tbmkit.controls.slider.TBMSlider
import com.techbymoe.tbmkit.controls.stepper.TBMStepper
import com.techbymoe.tbmkit.controls.toggle.TBMToggle
import com.techbymoe.tbmkit.core.TBMControlSize
import com.techbymoe.tbmkit.core.shapes.TBMContinuousRoundedCornerShape
import com.techbymoe.tbmkit.core.text.TBMFormattedNumber
import com.techbymoe.tbmkit.core.text.TBMLabel
import com.techbymoe.tbmkit.core.text.TBMNumberFormatStyle
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.inputs.labeledcontent.TBMLabeledContent
import com.techbymoe.tbmkit.inputs.textfield.TBMSecureField
import com.techbymoe.tbmkit.inputs.textfield.TBMTextField

private enum class Flavor { Coffee, Tea, Cocoa }

/**
 * Exercises Phase 2's control/input set end to end on a real screen, so
 * every component here is verified by eye (see CLAUDE.md on why compiling
 * custom-drawn controls isn't proof they render correctly), not just by
 * unit test.
 */
@Composable
fun Phase2ShowcaseScreen() {
    val colors = TBMTheme.colors
    val spacing = TBMTheme.spacing

    var wifiEnabled by remember { mutableStateOf(true) }
    var airplaneMode by remember { mutableStateOf(false) }
    var brightness by remember { mutableFloatStateOf(0.6f) }
    var priceRangeLow by remember { mutableFloatStateOf(20f) }
    var priceRangeHigh by remember { mutableFloatStateOf(80f) }
    var partySize by remember { mutableIntStateOf(2) }
    var flavor by remember { mutableStateOf(Flavor.Coffee) }
    var isEditing by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var pasted by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = spacing.lg, vertical = spacing.xl),
        verticalArrangement = Arrangement.spacedBy(spacing.xl),
    ) {
        Phase2Section(title = "Buttons") {
            Row(horizontalArrangement = Arrangement.spacedBy(spacing.sm)) {
                TBMButton(text = "Continue", style = TBMButtonStyle.BorderedProminent, shape = TBMButtonShape.Capsule, onClick = {})
                TBMButton(text = "Bordered", style = TBMButtonStyle.Bordered, onClick = {})
            }
            Row(horizontalArrangement = Arrangement.spacedBy(spacing.sm)) {
                TBMButton(text = "Tinted", style = TBMButtonStyle.Tinted, onClick = {})
                TBMButton(text = "Plain", style = TBMButtonStyle.Plain, onClick = {})
                TBMButton(text = "Delete", style = TBMButtonStyle.Destructive, onClick = {})
            }
            Row(horizontalArrangement = Arrangement.spacedBy(spacing.sm)) {
                TBMButton(text = "Glass", style = TBMButtonStyle.Glass, onClick = {})
                TBMButton(text = "Glass Prominent", style = TBMButtonStyle.GlassProminent, onClick = {})
                TBMIconButton(contentDescription = "Add", onClick = {}) {
                    TBMText(text = "+", style = TBMTheme.typography.title3)
                }
            }
            TBMEditButton(isEditing = isEditing, onEditingChange = { isEditing = it })
        }

        Phase2Section(title = "Toggle & Segmented Control") {
            TBMLabeledContent(label = "Wi-Fi") {
                TBMToggle(checked = wifiEnabled, onCheckedChange = { wifiEnabled = it })
            }
            TBMLabeledContent(label = "Airplane Mode") {
                TBMToggle(checked = airplaneMode, onCheckedChange = { airplaneMode = it })
            }
            TBMSegmentedControl(
                items = Flavor.entries.toList(),
                selected = flavor,
                onSelectedChange = { flavor = it },
            ) { item -> TBMText(text = item.name, style = TBMTheme.typography.footnote) }
        }

        Phase2Section(title = "Slider & Range Slider") {
            TBMLabel(text = "Brightness")
            TBMSlider(value = brightness, onValueChange = { brightness = it })
            TBMFormattedNumber(value = brightness.toDouble(), style = TBMNumberFormatStyle.Percent)

            TBMLabel(text = "Price range")
            TBMRangeSlider(
                lowValue = priceRangeLow,
                highValue = priceRangeHigh,
                onValueChange = { low, high -> priceRangeLow = low; priceRangeHigh = high },
                valueRange = 0f..100f,
            )
            TBMText(text = "$${priceRangeLow.toInt()} – $${priceRangeHigh.toInt()}", monospacedDigits = true)
        }

        Phase2Section(title = "Stepper") {
            TBMStepper(
                value = partySize,
                onValueChange = { partySize = it },
                range = 1..12,
                label = { TBMText(text = "Party size: $partySize") },
            )
        }

        Phase2Section(title = "Text fields") {
            TBMTextField(value = name, onValueChange = { name = it }, placeholder = "Name")
            TBMSecureField(value = password, onValueChange = { password = it }, placeholder = "Password")
        }

        Phase2Section(title = "Link, Share & Paste") {
            TBMLink(text = "TechByMoe on the web", url = "https://example.com")
            Row(horizontalArrangement = Arrangement.spacedBy(spacing.sm)) {
                TBMShareButton(content = "Check out TBMKit!", size = TBMControlSize.Small)
                TBMPasteButton(onPaste = { pasted = it }, size = TBMControlSize.Small)
            }
            if (pasted.isNotEmpty()) {
                TBMText(text = "Pasted: $pasted", style = TBMTheme.typography.footnote, color = colors.secondaryLabel)
            }
        }
    }
}

@Composable
private fun Phase2Section(title: String, content: @Composable () -> Unit) {
    val colors = TBMTheme.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(colors.secondaryGroupedBackground, TBMContinuousRoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        TBMText(text = title, style = TBMTheme.typography.headline)
        content()
    }
}
