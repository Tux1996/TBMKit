package com.techbymoe.tbmkit.core.text

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * Hint text rendered in `TBMTheme.colors.placeholderText` — the empty-state
 * prompt inside an unfilled `TBMTextField`/`TBMSearchBar`, or any other spot
 * that needs the dimmed "nothing entered yet" look iOS uses consistently.
 */
@Composable
fun TBMPlaceholder(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = TBMTheme.typography.body,
) {
    TBMText(text = text, modifier = modifier, style = style, color = TBMTheme.colors.placeholderText)
}
