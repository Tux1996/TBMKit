package com.techbymoe.tbmkit.inputs.textfield

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.accessibility.tbmSemantics
import com.techbymoe.tbmkit.core.text.TBMPlaceholder
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `TextField` — built on Compose Foundation's `BasicTextField`
 * (no Material `TextField`), with native Android keyboard integration, an
 * iOS-style rounded-fill background, and a clear button that only shows up
 * once there's text and the field is focused (matching `UITextField`'s
 * `.whileEditing` clear-button behavior). [leadingIcon]/[trailingIcon] are
 * content slots — there's no icon library yet (Phase 6), so pass any
 * composable glyph.
 */
@Composable
fun TBMTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String? = null,
    enabled: Boolean = true,
    singleLine: Boolean = true,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
    showClearButton: Boolean = true,
) {
    val colors = TBMTheme.colors
    var isFocused by remember { mutableStateOf(false) }

    Row(
        modifier = modifier
            .heightIn(min = 36.dp)
            .graphicsLayer { alpha = if (enabled) 1f else 0.4f }
            .clip(TBMTheme.shapes.small)
            .background(colors.systemFill)
            .padding(horizontal = TBMTheme.spacing.sm, vertical = TBMTheme.spacing.xs),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        leadingIcon?.let {
            it()
            Spacer(Modifier.width(TBMTheme.spacing.xs))
        }
        Box(modifier = Modifier.weight(1f)) {
            if (value.isEmpty() && placeholder != null) {
                TBMPlaceholder(text = placeholder)
            }
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .onFocusChanged { isFocused = it.isFocused }
                    .tbmSemantics(role = Role.Button, enabled = enabled),
                enabled = enabled,
                singleLine = singleLine,
                textStyle = TBMTheme.typography.body.copy(color = colors.label),
                cursorBrush = SolidColor(colors.accent),
                keyboardOptions = keyboardOptions,
                keyboardActions = keyboardActions,
            )
        }
        if (showClearButton && value.isNotEmpty() && isFocused) {
            Spacer(Modifier.width(TBMTheme.spacing.xs))
            Box(
                modifier = Modifier
                    .size(20.dp)
                    .clip(CircleShape)
                    .background(colors.tertiaryLabel.copy(alpha = 0.3f))
                    .tbmSemantics(role = Role.Button, contentDescription = "Clear text", enabled = enabled)
                    .clickable(
                        enabled = enabled,
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() },
                    ) { onValueChange("") },
                contentAlignment = Alignment.Center,
            ) {
                TBMText(text = "✕", style = TBMTheme.typography.caption2, color = colors.background)
            }
        }
        trailingIcon?.let {
            Spacer(Modifier.width(TBMTheme.spacing.xs))
            it()
        }
    }
}
