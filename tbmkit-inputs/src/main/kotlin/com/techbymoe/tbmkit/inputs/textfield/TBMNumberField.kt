package com.techbymoe.tbmkit.inputs.textfield

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.text.TBMPlaceholder
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `TextField(value:format:)` bound to a number — filters input
 * down to valid numeric characters as the user types (real filtering, not
 * just a numeric keyboard hint) and reports `null` while the field doesn't
 * yet hold a parseable number, clamping into [range] once it does.
 */
@Composable
fun TBMNumberField(
    value: Double?,
    onValueChange: (Double?) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String? = null,
    enabled: Boolean = true,
    allowDecimal: Boolean = true,
    allowNegative: Boolean = false,
    range: ClosedFloatingPointRange<Double>? = null,
) {
    val colors = TBMTheme.colors
    var text by remember(value) { mutableStateOf(value?.let(::tbmFormatPlainNumber) ?: "") }

    fun commit(raw: String) {
        val filtered = buildString {
            raw.forEachIndexed { index, c ->
                when {
                    c.isDigit() -> append(c)
                    c == '-' && allowNegative && index == 0 -> append(c)
                    c == '.' && allowDecimal && !contains('.') -> append(c)
                }
            }
        }
        text = filtered
        val parsed = filtered.toDoubleOrNull()
        onValueChange(if (parsed != null && range != null) parsed.coerceIn(range) else parsed)
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 36.dp)
            .graphicsLayer { alpha = if (enabled) 1f else 0.4f }
            .clip(TBMTheme.shapes.small)
            .background(colors.systemFill)
            .padding(horizontal = TBMTheme.spacing.sm, vertical = TBMTheme.spacing.xs),
    ) {
        if (text.isEmpty() && placeholder != null) {
            TBMPlaceholder(text = placeholder)
        }
        BasicTextField(
            value = text,
            onValueChange = ::commit,
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            singleLine = true,
            textStyle = TBMTheme.typography.body.copy(color = colors.label),
            cursorBrush = SolidColor(colors.accent),
            keyboardOptions = KeyboardOptions(
                keyboardType = if (allowDecimal) KeyboardType.Decimal else KeyboardType.Number,
            ),
        )
    }
}

private fun tbmFormatPlainNumber(value: Double): String =
    if (value == value.toLong().toDouble()) value.toLong().toString() else value.toString()
