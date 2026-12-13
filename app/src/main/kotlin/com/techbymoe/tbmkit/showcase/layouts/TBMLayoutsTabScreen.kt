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
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.navigation.bar.TBMLargeTitleNavigationBar
import com.techbymoe.tbmkit.navigation.stack.TBMNavigationStack
import com.techbymoe.tbmkit.navigation.stack.rememberTBMNavigationStackState

private sealed interface TBMLayoutsRoute {
    data object Catalog : TBMLayoutsRoute
    data class Demo(val id: String) : TBMLayoutsRoute
}

private data class LayoutEntry(val id: String, val title: String)

private val AllLayouts = listOf(
    LayoutEntry("settings", "Settings"),
    LayoutEntry("contacts", "Contacts"),
    LayoutEntry("notes", "Notes"),
    LayoutEntry("photos", "Photos"),
    LayoutEntry("music-player", "Music Player"),
    LayoutEntry("weather", "Weather Dashboard"),
    LayoutEntry("file-explorer", "File Explorer"),
    LayoutEntry("login", "Login Screen"),
    LayoutEntry("financial-dashboard", "Financial Dashboard"),
    LayoutEntry("smart-home", "Smart Home Dashboard"),
)

/**
 * The Layouts tab (spec section 21): full iOS-style demo screens built
 * entirely from TBMKit components, reached via a genuine
 * [TBMNavigationStack] push from a browsable catalog — same pattern as
 * the Components tab. All ten of the spec's named layouts are real now.
 */
@Composable
fun TBMLayoutsTabScreen() {
    val navState = rememberTBMNavigationStackState<TBMLayoutsRoute>(TBMLayoutsRoute.Catalog)

    TBMNavigationStack(state = navState) { route ->
        when (route) {
            TBMLayoutsRoute.Catalog -> LayoutsCatalogScreen(onSelect = { navState.push(TBMLayoutsRoute.Demo(it)) })
            is TBMLayoutsRoute.Demo -> {
                val onBack: () -> Unit = { navState.pop() }
                when (route.id) {
                    "smart-home" -> TBMSmartHomeLayoutScreen(onBack = onBack)
                    "notes" -> TBMNotesLayoutScreen(onBack = onBack)
                    "settings" -> TBMSettingsLayoutScreen(onBack = onBack)
                    "contacts" -> TBMContactsLayoutScreen(onBack = onBack)
                    "photos" -> TBMPhotosLayoutScreen(onBack = onBack)
                    "music-player" -> TBMMusicPlayerLayoutScreen(onBack = onBack)
                    "weather" -> TBMWeatherLayoutScreen(onBack = onBack)
                    "file-explorer" -> TBMFileExplorerLayoutScreen(onBack = onBack)
                    "login" -> TBMLoginLayoutScreen(onBack = onBack)
                    "financial-dashboard" -> TBMFinancialDashboardLayoutScreen(onBack = onBack)
                    else -> Unit
                }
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
                    header = "All layouts",
                    rows = AllLayouts.map { entry ->
                        { TBMListRow(title = entry.title, showDisclosureChevron = true, onClick = { onSelect(entry.id) }) }
                    },
                )
            }
        }
    }
}
