package com.techbymoe.tbmkit.showcase

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.navigation.bar.TBMSearchNavigationBar
import com.techbymoe.tbmkit.navigation.split.TBMNavigationSplitView
import com.techbymoe.tbmkit.navigation.split.TBMSidebar
import com.techbymoe.tbmkit.navigation.tab.TBMFloatingTabBar
import com.techbymoe.tbmkit.navigation.tab.TBMTabItem
import com.techbymoe.tbmkit.navigation.tab.TBMTabView

private enum class Phase4bTab { Home, Search, Profile }

/** Exercises TBMTabView/TBMTabBar, TBMFloatingTabBar, TBMSearchNavigationBar and TBMNavigationSplitView/TBMSidebar. */
@Composable
fun Phase4bShowcaseScreen() {
    var tab by remember { mutableStateOf(Phase4bTab.Home) }
    var floatingTab by remember { mutableStateOf(Phase4bTab.Home) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedSidebarItem by remember { mutableStateOf("Inbox") }

    val tabItems = listOf(
        TBMTabItem(Phase4bTab.Home, "Home") { selected -> TBMText(text = if (selected) "●" else "○") },
        TBMTabItem(Phase4bTab.Search, "Search") { selected -> TBMText(text = if (selected) "🔍" else "⌀") },
        TBMTabItem(Phase4bTab.Profile, "Profile") { selected -> TBMText(text = if (selected) "◆" else "◇") },
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.height(340.dp)) {
            TBMTabView(items = tabItems, selected = tab, onSelectedChange = { tab = it }) { selected ->
                Column(modifier = Modifier.fillMaxSize().padding(TBMTheme.spacing.lg)) {
                    TBMText(text = "TBMTabView / TBMTabBar", style = TBMTheme.typography.headline)
                    TBMText(text = "Selected tab: ${selected.name}", style = TBMTheme.typography.body, color = TBMTheme.colors.secondaryLabel)
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(TBMTheme.spacing.lg),
            verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.lg),
        ) {
            Phase4bSection(title = "Floating tab bar") {
                Box(modifier = Modifier.fillMaxSize().height(72.dp), contentAlignment = Alignment.Center) {
                    TBMFloatingTabBar(items = tabItems, selected = floatingTab, onSelectedChange = { floatingTab = it })
                }
            }

            Phase4bSection(title = "Search navigation bar") {
                TBMSearchNavigationBar(
                    title = "Messages",
                    query = searchQuery,
                    onQueryChange = { searchQuery = it },
                    onCancel = { searchQuery = "" },
                )
            }

            Phase4bSection(title = "Navigation split view") {
                Box(modifier = Modifier.fillMaxSize().height(220.dp)) {
                    TBMNavigationSplitView(
                        breakpoint = 0.dp,
                        sidebar = {
                            TBMSidebar(
                                items = listOf("Inbox", "Sent", "Drafts"),
                                selected = selectedSidebarItem,
                                onSelectedChange = { selectedSidebarItem = it },
                                label = { it },
                            )
                        },
                        detail = {
                            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                TBMText(text = "Detail: $selectedSidebarItem", style = TBMTheme.typography.headline)
                            }
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun Phase4bSection(title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        TBMText(text = title, style = TBMTheme.typography.headline)
        content()
    }
}
