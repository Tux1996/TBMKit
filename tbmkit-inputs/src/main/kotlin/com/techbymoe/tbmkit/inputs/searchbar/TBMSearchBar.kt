package com.techbymoe.tbmkit.inputs.searchbar

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.accessibility.tbmSemantics
import com.techbymoe.tbmkit.core.text.TBMPlaceholder
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `.searchable` search bar — a capsule field with a leading
 * search glyph, a clear button once there's text, and a "Cancel" that
 * slides in while focused (shown only when [onCancel] is supplied, since
 * not every search bar sits in a navigation bar that can dismiss it). The
 * magnifier glyph is a Unicode placeholder pending `TBMIcons` (Phase 6).
 */
@Composable
fun TBMSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "Search",
    enabled: Boolean = true,
    onCancel: (() -> Unit)? = null,
) {
    val colors = TBMTheme.colors
    var isFocused by remember { mutableStateOf(false) }

    Row(modifier = modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm)) {
        Row(
            modifier = Modifier
                .weight(1f)
                .heightIn(min = 36.dp)
                .clip(TBMTheme.shapes.capsule)
                .background(colors.systemFill)
                .padding(horizontal = TBMTheme.spacing.sm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            TBMText(text = "🔍", style = TBMTheme.typography.body, color = colors.secondaryLabel)
            Spacer(Modifier.width(TBMTheme.spacing.xs))
            Box(modifier = Modifier.weight(1f)) {
                if (query.isEmpty() && !isFocused) {
                    TBMPlaceholder(text = placeholder)
                }
                BasicTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .onFocusChanged { isFocused = it.isFocused },
                    enabled = enabled,
                    singleLine = true,
                    textStyle = TBMTheme.typography.body.copy(color = colors.label),
                    cursorBrush = SolidColor(colors.accent),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                )
            }
            if (query.isNotEmpty()) {
                Box(
                    modifier = Modifier
                        .size(18.dp)
                        .clip(CircleShape)
                        .background(colors.tertiaryLabel.copy(alpha = 0.3f))
                        .tbmSemantics(role = Role.Button, contentDescription = "Clear search", enabled = enabled)
                        .clickable(
                            enabled = enabled,
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() },
                        ) { onQueryChange("") },
                    contentAlignment = Alignment.Center,
                ) {
                    TBMText(text = "✕", style = TBMTheme.typography.caption2, color = colors.background)
                }
            }
        }
        if (isFocused && onCancel != null) {
            TBMText(
                text = "Cancel",
                style = TBMTheme.typography.body,
                color = colors.accent,
                modifier = Modifier
                    .tbmSemantics(role = Role.Button, contentDescription = "Cancel search", enabled = enabled)
                    .clickable(
                        enabled = enabled,
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() },
                    ) {
                        onQueryChange("")
                        onCancel()
                    },
            )
        }
    }
}
