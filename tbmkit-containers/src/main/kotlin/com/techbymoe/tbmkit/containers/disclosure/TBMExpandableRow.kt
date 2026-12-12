package com.techbymoe.tbmkit.containers.disclosure

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.containers.list.TBMListRow
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** A [TBMListRow] that expands in place to reveal [expandedContent], rather than navigating away. */
@Composable
fun TBMExpandableRow(
    title: String,
    modifier: Modifier = Modifier,
    leading: (@Composable () -> Unit)? = null,
    initiallyExpanded: Boolean = false,
    expandedContent: @Composable () -> Unit,
) {
    var expanded by remember { mutableStateOf(initiallyExpanded) }
    Column(modifier = modifier.fillMaxWidth()) {
        TBMListRow(
            title = title,
            leading = leading,
            trailing = {
                TBMText(
                    text = if (expanded) "⌃" else "⌄",
                    color = TBMTheme.colors.tertiaryLabel,
                )
            },
            onClick = { expanded = !expanded },
        )
        AnimatedVisibility(visible = expanded) { expandedContent() }
    }
}
