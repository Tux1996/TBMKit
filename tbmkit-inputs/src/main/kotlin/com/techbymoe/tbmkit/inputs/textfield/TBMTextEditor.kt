package com.techbymoe.tbmkit.inputs.textfield

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.text.TBMPlaceholder
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `TextEditor` — a multiline `BasicTextField`, the same visual
 * language as [TBMTextField] but sized and configured for paragraphs
 * rather than a single line.
 */
@Composable
fun TBMTextEditor(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String? = null,
    enabled: Boolean = true,
    minLines: Int = 3,
) {
    val colors = TBMTheme.colors
    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = (minLines * 22).dp)
            .graphicsLayer { alpha = if (enabled) 1f else 0.4f }
            .clip(TBMTheme.shapes.small)
            .background(colors.systemFill)
            .padding(TBMTheme.spacing.sm),
    ) {
        if (value.isEmpty() && placeholder != null) {
            TBMPlaceholder(text = placeholder)
        }
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            enabled = enabled,
            singleLine = false,
            minLines = minLines,
            textStyle = TBMTheme.typography.body.copy(color = colors.label),
            cursorBrush = SolidColor(colors.accent),
        )
    }
}
