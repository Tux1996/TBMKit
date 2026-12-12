package com.techbymoe.tbmkit.navigation.bar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.containers.divider.TBMDivider
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.inputs.searchbar.TBMSearchBar

/** A [TBMNavigationBar] with a [TBMSearchBar] built into it, for a screen whose primary action is searching. */
@Composable
fun TBMSearchNavigationBar(
    title: String,
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    onBack: (() -> Unit)? = null,
    placeholder: String = "Search",
    onCancel: (() -> Unit)? = null,
) {
    val colors = TBMTheme.colors
    Column(modifier = modifier.fillMaxWidth().background(colors.background)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 44.dp)
                .padding(horizontal = TBMTheme.spacing.xs),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(modifier = Modifier.widthIn(min = 44.dp)) {
                onBack?.let { TBMBackButton(onClick = it) }
            }
            TBMText(
                text = title,
                style = TBMTheme.typography.headline,
                color = colors.label,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f),
            )
            Box(modifier = Modifier.widthIn(min = 44.dp))
        }
        TBMSearchBar(
            query = query,
            onQueryChange = onQueryChange,
            placeholder = placeholder,
            onCancel = onCancel,
            modifier = Modifier.padding(horizontal = TBMTheme.spacing.sm, vertical = TBMTheme.spacing.xs),
        )
        TBMDivider()
    }
}
