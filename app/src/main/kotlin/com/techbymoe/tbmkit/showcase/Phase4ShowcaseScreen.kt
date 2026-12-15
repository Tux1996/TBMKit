package com.techbymoe.tbmkit.showcase

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import com.techbymoe.tbmkit.effects.glass.TBMGlassContainer
import com.techbymoe.tbmkit.navigation.bar.TBMLargeTitleNavigationBar
import com.techbymoe.tbmkit.navigation.bar.TBMNavigationBar
import com.techbymoe.tbmkit.navigation.breadcrumb.TBMBreadcrumb
import com.techbymoe.tbmkit.navigation.breadcrumb.TBMBreadcrumbItem
import com.techbymoe.tbmkit.navigation.stack.TBMNavigationLink
import com.techbymoe.tbmkit.navigation.stack.TBMNavigationStack
import com.techbymoe.tbmkit.navigation.stack.TBMNavigationStackState
import com.techbymoe.tbmkit.navigation.stack.rememberTBMNavigationStackState
import com.techbymoe.tbmkit.navigation.bar.rememberTBMLargeTitleCollapseFraction
import com.techbymoe.tbmkit.navigation.toolbar.TBMToolbar
import com.techbymoe.tbmkit.navigation.toolbar.TBMToolbarItem

private sealed interface Phase4Route {
    data object Root : Phase4Route
    data class Detail(val id: Int) : Phase4Route
}

/** Exercises TBMNavigationStack's real push/pop + predictive-back, the large-title collapse, and the toolbar/breadcrumb. */
@Composable
fun Phase4ShowcaseScreen() {
    val navState = rememberTBMNavigationStackState<Phase4Route>(Phase4Route.Root)

    TBMNavigationStack(state = navState) { route ->
        when (route) {
            Phase4Route.Root -> Phase4RootScreen(navState)
            is Phase4Route.Detail -> Phase4DetailScreen(route.id, navState)
        }
    }
}

@Composable
private fun Phase4RootScreen(navState: TBMNavigationStackState<Phase4Route>) {
    val scrollState = rememberScrollState()
    val collapseFraction = rememberTBMLargeTitleCollapseFraction(scrollState)
    var lastToolbarAction by remember { mutableStateOf("—") }

    Column(modifier = Modifier.fillMaxSize()) {
        TBMLargeTitleNavigationBar(title = "Phase 4", collapseFraction = collapseFraction)
        // The toolbar floats as a TBMGlassContainer `content` overlay over this scrollable
        // backdrop, the same split TBMFloatingTabBar's own KDoc documents — a toolbar docked in
        // its own opaque strip below the content would have nothing behind it worth blurring.
        TBMGlassContainer(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            backdrop = {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(scrollState)
                        .padding(horizontal = TBMTheme.spacing.lg, vertical = TBMTheme.spacing.md),
                    verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm),
                ) {
                    TBMBreadcrumb(
                        items = listOf(
                            TBMBreadcrumbItem("Home") {},
                            TBMBreadcrumbItem("Navigation") {},
                            TBMBreadcrumbItem("Phase 4"),
                        ),
                    )
                    TBMText(text = "Last toolbar action: $lastToolbarAction", style = TBMTheme.typography.footnote, color = TBMTheme.colors.secondaryLabel)
                    TBMNavigationLink(title = "Push detail #1", destination = Phase4Route.Detail(1), state = navState)
                    TBMNavigationLink(title = "Push detail #2", destination = Phase4Route.Detail(2), state = navState)
                    repeat(20) { i ->
                        TBMText(text = "Scroll filler row ${i + 1}", style = TBMTheme.typography.body)
                    }
                    // So the last filler row can scroll fully clear of the floating toolbar below.
                    TBMText(text = "", modifier = Modifier.padding(top = 48.dp))
                }
            },
            content = {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
                    TBMToolbar(
                        trailing = listOf(
                            TBMToolbarItem(contentDescription = "Add", icon = { TBMText(text = "+", style = TBMTheme.typography.title3) }) {
                                lastToolbarAction = "Add"
                            },
                        ),
                        leading = listOf(
                            TBMToolbarItem(contentDescription = "Refresh", icon = { TBMText(text = "⟳", style = TBMTheme.typography.title3) }) {
                                lastToolbarAction = "Refresh"
                            },
                        ),
                    )
                }
            },
        )
    }
}

@Composable
private fun Phase4DetailScreen(id: Int, navState: TBMNavigationStackState<Phase4Route>) {
    Column(modifier = Modifier.fillMaxSize()) {
        TBMNavigationBar(title = "Detail $id", onBack = { navState.pop() })
        Column(modifier = Modifier.padding(TBMTheme.spacing.lg)) {
            TBMText(text = "This is detail screen #$id.", style = TBMTheme.typography.body)
            TBMText(
                text = "Pushed via TBMNavigationLink; back via TBMBackButton, the system back button, or a predictive-back edge swipe.",
                style = TBMTheme.typography.footnote,
                color = TBMTheme.colors.secondaryLabel,
            )
        }
    }
}
