package com.techbymoe.tbmkit.navigation.stack

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.containers.list.TBMListRow

/** SwiftUI's `NavigationLink` — a [TBMListRow] whose tap pushes [destination] onto [state]. */
@Composable
fun <T> TBMNavigationLink(
    title: String,
    destination: T,
    state: TBMNavigationStackState<T>,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    leading: (@Composable () -> Unit)? = null,
    enabled: Boolean = true,
) {
    TBMListRow(
        title = title,
        modifier = modifier,
        subtitle = subtitle,
        leading = leading,
        showDisclosureChevron = true,
        enabled = enabled,
        onClick = { state.push(destination) },
    )
}
