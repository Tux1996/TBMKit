package com.techbymoe.tbmkit.showcase

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.containers.emptystate.TBMContentUnavailableView
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.navigation.bar.TBMLargeTitleNavigationBar

/**
 * A placeholder for a Phase 7 tab not yet built in this same work session —
 * not a permanent stub, a mid-construction marker for a sub-part still to
 * come in this phase's own remaining commits (see TASKS.md's Phase 7
 * checklist for exactly which). `TBMComponentsTabScreen` and
 * `TBMSettingsTabScreen` are the real thing already.
 */
@Composable
internal fun TBMPendingTabScreen(title: String, note: String) {
    Column(modifier = Modifier.fillMaxSize()) {
        TBMLargeTitleNavigationBar(title = title, collapseFraction = 0f)
        Column(
            modifier = Modifier.fillMaxSize().padding(TBMTheme.spacing.lg),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            TBMContentUnavailableView(title = "Coming soon", description = note)
        }
    }
}

@Composable
fun TBMComponentsTabScreen() {
    TBMPendingTabScreen(
        title = "Components",
        note = "A browsable catalog of every TBMKit component — preview, variants, usage code — lands later in Phase 7.",
    )
}

@Composable
fun TBMLayoutsTabScreen() {
    TBMPendingTabScreen(
        title = "Layouts",
        note = "Full iOS-style demo screens (Settings, Contacts, Notes, Photos, Music, Weather, File explorer, Login, Financial dashboard, Smart home) land later in Phase 7.",
    )
}

@Composable
fun TBMEffectsTabScreen() {
    TBMPendingTabScreen(
        title = "Effects",
        note = "A curated tour of Phase 6's glass, blur, gradient and animation effects lands later in Phase 7.",
    )
}

@Composable
fun TBMPlaygroundTabScreen() {
    TBMPendingTabScreen(
        title = "Playground",
        note = "Live property editors generating real Kotlin code land later in Phase 7.",
    )
}
