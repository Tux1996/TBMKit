package com.techbymoe.tbmkit.inputs.otp

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techbymoe.tbmkit.core.accessibility.tbmSemantics
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * A one-time-passcode field — the segmented-box code entry iOS apps use
 * for SMS/email verification codes. Driven by one real, fully functional
 * (if visually hidden) `BasicTextField` so the platform's keyboard, paste
 * and autofill (including SMS code autofill) all work normally; the boxes
 * below it are a pure reflection of that field's current value, not a
 * separate piece of state to keep in sync by hand.
 */
@Composable
fun TBMOTPField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    length: Int = 6,
    enabled: Boolean = true,
) {
    val colors = TBMTheme.colors
    val focusRequester = remember { FocusRequester() }
    var isFocused by remember { mutableStateOf(false) }

    Box(modifier = modifier) {
        BasicTextField(
            value = value,
            onValueChange = { new -> if (new.length <= length && new.all(Char::isDigit)) onValueChange(new) },
            modifier = Modifier
                .fillMaxWidth()
                .focusRequester(focusRequester)
                .onFocusChanged { isFocused = it.isFocused }
                .alpha(0f),
            enabled = enabled,
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            textStyle = TextStyle(color = Color.Transparent, fontSize = 1.sp),
            cursorBrush = SolidColor(Color.Transparent),
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .tbmSemantics(role = Role.Button, contentDescription = "Enter verification code", enabled = enabled)
                .clickable(
                    enabled = enabled,
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() },
                ) { focusRequester.requestFocus() },
            horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm),
        ) {
            repeat(length) { index ->
                val digit = value.getOrNull(index)?.toString().orEmpty()
                val isActiveSlot = isFocused && index == value.length
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .clip(TBMTheme.shapes.small)
                        .background(colors.systemFill)
                        .then(
                            if (isActiveSlot) Modifier.border(2.dp, colors.accent, TBMTheme.shapes.small) else Modifier,
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    TBMText(text = digit, style = TBMTheme.typography.title2, monospacedDigits = true)
                }
            }
        }
    }
}
