package com.techbymoe.tbmkit.showcase.layouts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.containers.list.TBMListRow
import com.techbymoe.tbmkit.containers.list.TBMSection
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.navigation.bar.TBMLargeTitleNavigationBar
import com.techbymoe.tbmkit.navigation.stack.TBMNavigationStack
import com.techbymoe.tbmkit.navigation.stack.rememberTBMNavigationStackState

private sealed interface TBMLayoutsRoute {
    data object Catalog : TBMLayoutsRoute
    data class Demo(val id: String) : TBMLayoutsRoute
}

/** Layout names from spec section 21 not yet built as a full demo screen — tracked honestly, not silently dropped. */
private val PendingLayoutNames = listOf(
    "Settings", "Contacts", "Photos", "Music player", "Weather dashboard",
    "File explorer", "Login screen", "Financial dashboard",
)

/**
 * The Layouts tab (spec section 21): full iOS-style demo screens built
 * entirely from TBMKit components. Two are real so far — Smart Home and
 * Notes, both modeled directly on real reference screenshots — reached
 * via a genuine [TBMNavigationStack] push, same pattern as the Components
 * tab. The rest of the spec's ten layouts are listed, disabled, as what's
 * still to come.
 */
@Composable
fun TBMLayoutsTabScreen() {
    val navState = rememberTBMNavigationStackState<TBMLayoutsRoute>(TBMLayoutsRoute.Catalog)

    TBMNavigationStack(state = navState) { route ->
        when (route) {
            TBMLayoutsRoute.Catalog -> LayoutsCatalogScreen(onSelect = { navState.push(TBMLayoutsRoute.Demo(it)) })
            is TBMLayoutsRoute.Demo -> when (route.id) {
                "smart-home" -> TBMSmartHomeLayoutScreen(onBack = { navState.pop() })
                "notes" -> TBMNotesLayoutScreen(onBack = { navState.pop() })
                else -> Unit
            }
        }
    }
}

@Composable
private fun LayoutsCatalogScreen(onSelect: (String) -> Unit) {
    val colors = TBMTheme.colors
    Column(modifier = Modifier.fillMaxSize()) {
        TBMLargeTitleNavigationBar(title = "Layouts", collapseFraction = 0f)
        LazyColumn(
            modifier = Modifier.fillMaxSize().background(colors.groupedBackground),
            contentPadding = PaddingValues(vertical = TBMTheme.spacing.lg),
            verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.lg),
        ) {
            item {
                TBMSection(
                    header = "Available",
                    rows = listOf(
                        { TBMListRow(title = "Smart Home Dashboard", showDisclosureChevron = true, onClick = { onSelect("smart-home") }) },
                        { TBMListRow(title = "Notes", showDisclosureChevron = true, onClick = { onSelect("notes") }) },
                    ),
                )
            }
            item {
                TBMSection(
                    header = "Coming soon",
                    footer = "Full demo screens for the rest of the spec's ten layouts.",
                    rows = PendingLayoutNames.map { name ->
                        {
                            TBMListRow(
                                title = name,
                                enabled = false,
                                trailing = { TBMText("Soon", style = TBMTheme.typography.caption1, color = TBMTheme.colors.tertiaryLabel) },
                            )
                        }
                    },
                )
            }
        }
    }
}
