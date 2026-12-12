package com.techbymoe.tbmkit.controls.stepper

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `Stepper` — a joined "−"/"+" control, [range]-clamped, that
 * calls [onValueChange] with the next value rather than owning state
 * itself. [label] is an optional leading content slot, laid out to the
 * control's left the way `Stepper("Quantity") { ... }` places its title.
 */
@Composable
fun TBMStepper(
    value: Int,
    onValueChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    range: IntRange = Int.MIN_VALUE..Int.MAX_VALUE,
    step: Int = 1,
    enabled: Boolean = true,
    label: (@Composable () -> Unit)? = null,
) {
    val colors = TBMTheme.colors

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        label?.invoke()
        Row(
            modifier = Modifier
                .clip(TBMTheme.shapes.small)
                .background(colors.systemFill),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            TBMStepperGlyphButton(
                symbol = "−",
                contentDescription = "Decrement",
                enabled = enabled && value - step >= range.first,
                onClick = { onValueChange((value - step).coerceIn(range)) },
            )
            Box(
                Modifier
                    .width(1.dp)
                    .height(24.dp)
                    .background(colors.separator),
            )
            TBMStepperGlyphButton(
                symbol = "+",
                contentDescription = "Increment",
                enabled = enabled && value + step <= range.last,
                onClick = { onValueChange((value + step).coerceIn(range)) },
            )
        }
    }
}

@Composable
private fun TBMStepperGlyphButton(symbol: String, contentDescription: String, enabled: Boolean, onClick: () -> Unit) {
    val colors = TBMTheme.colors
    Box(
        modifier = Modifier
            .size(width = 30.dp, height = 28.dp)
            .tbmPressable(enabled = enabled, contentDescription = contentDescription, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        TBMText(
            text = symbol,
            style = TBMTheme.typography.headline,
            color = if (enabled) colors.accent else colors.tertiaryLabel,
        )
    }
}
