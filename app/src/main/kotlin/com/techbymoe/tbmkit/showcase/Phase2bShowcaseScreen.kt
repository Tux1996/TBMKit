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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.controls.colorpicker.TBMColorPicker
import com.techbymoe.tbmkit.controls.datetime.TBMDatePicker
import com.techbymoe.tbmkit.controls.datetime.TBMTimePicker
import com.techbymoe.tbmkit.controls.menu.TBMMenu
import com.techbymoe.tbmkit.controls.menu.TBMMenuItem
import com.techbymoe.tbmkit.controls.menu.TBMPullDownButton
import com.techbymoe.tbmkit.controls.picker.TBMPicker
import com.techbymoe.tbmkit.controls.wheel.TBMWheelPicker
import com.techbymoe.tbmkit.core.colors.TBMColor
import com.techbymoe.tbmkit.core.shapes.TBMContinuousRoundedCornerShape
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.inputs.linktext.TBMLinkText
import com.techbymoe.tbmkit.inputs.otp.TBMOTPField
import com.techbymoe.tbmkit.inputs.searchbar.TBMSearchBar
import com.techbymoe.tbmkit.inputs.textfield.TBMNumberField
import com.techbymoe.tbmkit.inputs.textfield.TBMTextEditor
import java.time.LocalDate
import java.time.LocalTime

private enum class Size { Small, Medium, Large }

/** Exercises the pickers, menus and remaining text inputs that round out Phase 2. */
@Composable
fun Phase2bShowcaseScreen() {
    val spacing = TBMTheme.spacing

    var lastAction by remember { mutableStateOf("—") }
    var size by remember { mutableStateOf(Size.Medium) }
    var date by remember { mutableStateOf(LocalDate.now()) }
    var time by remember { mutableStateOf(LocalTime.now()) }
    var wheelIndex by remember { mutableStateOf(0) }
    var accent by remember { mutableStateOf(TBMColor.SystemBlue.resolve(false)) }
    var bio by remember { mutableStateOf("") }
    var searchQuery by remember { mutableStateOf("") }
    var price by remember { mutableStateOf<Double?>(9.99) }
    var otp by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = spacing.lg, vertical = spacing.xl),
        verticalArrangement = Arrangement.spacedBy(spacing.xl),
    ) {
        Phase2bSection(title = "Menus & pickers") {
            Row(horizontalArrangement = Arrangement.spacedBy(spacing.sm)) {
                TBMMenu(
                    text = "Actions",
                    items = listOf(
                        TBMMenuItem(label = "Duplicate", onClick = { lastAction = "Duplicate" }),
                        TBMMenuItem(label = "Rename", onClick = { lastAction = "Rename" }),
                        TBMMenuItem(label = "Delete", destructive = true, onClick = { lastAction = "Delete" }),
                    ),
                )
                TBMPullDownButton(contentDescription = "More options", items = listOf(
                    TBMMenuItem(label = "Sort by name", onClick = { lastAction = "Sort by name" }),
                    TBMMenuItem(label = "Sort by date", onClick = { lastAction = "Sort by date" }),
                )) {
                    TBMText(text = "⋯", style = TBMTheme.typography.title3)
                }
            }
            TBMText(text = "Last action: $lastAction", style = TBMTheme.typography.footnote, color = TBMTheme.colors.secondaryLabel)

            TBMPicker(
                label = "Size",
                selected = size,
                options = Size.entries,
                onSelectedChange = { size = it },
                optionLabel = { it.name },
            )
        }

        Phase2bSection(title = "Wheel picker") {
            TBMWheelPicker(
                items = (1..20).toList(),
                selectedIndex = wheelIndex,
                onSelectedIndexChange = { wheelIndex = it },
            ) { n -> TBMText(text = n.toString(), monospacedDigits = true) }
        }

        Phase2bSection(title = "Date & time pickers") {
            TBMDatePicker(date = date, onDateChange = { date = it })
            TBMText(text = date.toString(), style = TBMTheme.typography.footnote, color = TBMTheme.colors.secondaryLabel)
            TBMTimePicker(time = time, onTimeChange = { time = it })
            TBMText(text = time.toString(), style = TBMTheme.typography.footnote, color = TBMTheme.colors.secondaryLabel)
        }

        Phase2bSection(title = "Color picker") {
            TBMColorPicker(color = accent, onColorChange = { accent = it }, label = "Accent color")
        }

        Phase2bSection(title = "Text editor & search") {
            TBMTextEditor(value = bio, onValueChange = { bio = it }, placeholder = "Bio")
            TBMSearchBar(query = searchQuery, onQueryChange = { searchQuery = it }, onCancel = { searchQuery = "" })
        }

        Phase2bSection(title = "Number field & OTP") {
            TBMNumberField(value = price, onValueChange = { price = it }, placeholder = "Price")
            TBMOTPField(value = otp, onValueChange = { otp = it })
        }

        Phase2bSection(title = "Link text") {
            TBMLinkText(
                text = "By continuing, you agree to the Terms and Privacy Policy.",
                links = mapOf(
                    "Terms" to { lastAction = "Tapped Terms" },
                    "Privacy Policy" to { lastAction = "Tapped Privacy Policy" },
                ),
            )
        }
    }
}

@Composable
private fun Phase2bSection(title: String, content: @Composable () -> Unit) {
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
