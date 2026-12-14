package com.techbymoe.tbmkit.navigation.bar

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.icons.TBMIcon

/** The chevron (+ optional previous-screen title) that leads a [TBMNavigationBar]. */
@Composable
fun TBMBackButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
) {
    Row(
        modifier = modifier
            .tbmPressable(contentDescription = label ?: "Back", onClick = onClick)
            .padding(start = TBMTheme.spacing.xs, end = TBMTheme.spacing.sm, top = TBMTheme.spacing.xs, bottom = TBMTheme.spacing.xs),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // A real vector glyph, not a text character: the "‹" character this
        // used before silently failed to render (the bundled Inter font has
        // no glyph for it), leaving the back button invisible — found by
        // actually looking at a screenshot, not by compiling or linting.
        TBMIcon("chevron-left", size = 20.dp, tint = TBMTheme.colors.accent)
        label?.let {
            Spacer(Modifier.width(2.dp))
            TBMText(text = it, style = TBMTheme.typography.body, color = TBMTheme.colors.accent)
        }
    }
}
