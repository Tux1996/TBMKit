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
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.accessibility.tbmSemantics
import com.techbymoe.tbmkit.core.text.TBMPlaceholder
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `SecureField` — masks input with
 * [PasswordVisualTransformation] (real character-masking, not a styling
 * trick), with an optional reveal toggle. The eye glyph is a text/emoji
 * placeholder, same as the clear button elsewhere, pending `TBMIcons`
 * (Phase 6) — see docs/limitations.md.
 */
@Composable
fun TBMSecureField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String? = null,
    enabled: Boolean = true,
    showVisibilityToggle: Boolean = true,
) {
    val colors = TBMTheme.colors
    var isVisible by remember { mutableStateOf(false) }

    Row(
        modifier = modifier
            .heightIn(min = 36.dp)
            .graphicsLayer { alpha = if (enabled) 1f else 0.4f }
            .clip(TBMTheme.shapes.small)
            .background(colors.systemFill)
            .padding(horizontal = TBMTheme.spacing.sm, vertical = TBMTheme.spacing.xs),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(modifier = Modifier.weight(1f)) {
            if (value.isEmpty() && placeholder != null) {
                TBMPlaceholder(text = placeholder)
            }
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .tbmSemantics(role = Role.Button, enabled = enabled),
                enabled = enabled,
                singleLine = true,
                textStyle = TBMTheme.typography.body.copy(color = colors.label),
                cursorBrush = SolidColor(colors.accent),
                visualTransformation = if (isVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            )
        }
        if (showVisibilityToggle) {
            Spacer(Modifier.width(TBMTheme.spacing.xs))
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .tbmSemantics(
                        role = Role.Button,
                        contentDescription = if (isVisible) "Hide password" else "Show password",
                        enabled = enabled,
                    )
                    .clickable(
                        enabled = enabled,
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() },
                    ) { isVisible = !isVisible },
                contentAlignment = Alignment.Center,
            ) {
                TBMText(
                    text = if (isVisible) "◉" else "○",
                    style = TBMTheme.typography.body,
                    color = colors.secondaryLabel,
                )
            }
        }
    }
}
