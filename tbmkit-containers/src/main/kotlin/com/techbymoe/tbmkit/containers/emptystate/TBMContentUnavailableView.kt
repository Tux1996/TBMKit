package com.techbymoe.tbmkit.containers.emptystate

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** SwiftUI's `ContentUnavailableView` — the empty-state placeholder for a list, search result or error. */
@Composable
fun TBMContentUnavailableView(
    title: String,
    modifier: Modifier = Modifier,
    description: String? = null,
    icon: (@Composable () -> Unit)? = null,
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(TBMTheme.spacing.xl),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm),
    ) {
        icon?.invoke()
        TBMText(
            text = title,
            style = TBMTheme.typography.headline,
            color = TBMTheme.colors.label,
            textAlign = TextAlign.Center,
        )
        description?.let {
            TBMText(
                text = it,
                style = TBMTheme.typography.subheadline,
                color = TBMTheme.colors.secondaryLabel,
                textAlign = TextAlign.Center,
            )
        }
    }
}
