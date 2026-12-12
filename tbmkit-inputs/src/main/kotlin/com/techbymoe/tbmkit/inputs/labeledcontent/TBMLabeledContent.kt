package com.techbymoe.tbmkit.inputs.labeledcontent

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SwiftUI's `LabeledContent` — a title on the leading edge, arbitrary
 * [content] trailing, the row pattern behind every iOS Settings-style
 * "Wi-Fi … Connected" row.
 */
@Composable
fun TBMLabeledContent(label: String, modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        TBMText(text = label, style = TBMTheme.typography.body)
        content()
    }
}
