package com.techbymoe.tbmkit.showcase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.core.colors.TBMColor
import com.techbymoe.tbmkit.core.colors.TBMDynamicColor
import com.techbymoe.tbmkit.core.theme.TBMAppearance
import com.techbymoe.tbmkit.core.theme.TBMDesignStyle
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * Every setting the Settings tab (Phase 7) controls live, hoisted above
 * `TBMTheme` itself so toggling one actually re-themes the whole app —
 * not a cosmetic switch that only affects the Settings screen's own look.
 */
class TBMShowcasePreferences {
    var appearance by mutableStateOf(TBMAppearance.System)
    var designStyle by mutableStateOf(TBMDesignStyle.Classic)
    var accentColor by mutableStateOf<TBMDynamicColor>(TBMColor.SystemBlue)
    var hapticsEnabled by mutableStateOf(true)
    var animationsEnabled by mutableStateOf(true)
    var reducedTransparency by mutableStateOf(false)
    var boldTextEnabled by mutableStateOf(false)

    /** Not a real `TBMTheme` setting — a debug-only escape hatch back to the per-phase verification screens built up over Phases 1-6. */
    var showDevHarness by mutableStateOf(false)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val prefs = remember { TBMShowcasePreferences() }
            TBMTheme(
                appearance = prefs.appearance,
                designStyle = prefs.designStyle,
                accentColor = prefs.accentColor,
                hapticsEnabled = prefs.hapticsEnabled,
                animationsEnabled = prefs.animationsEnabled,
                reducedTransparency = prefs.reducedTransparency,
                boldTextEnabled = prefs.boldTextEnabled,
            ) {
                TBMShowcaseRoot(prefs)
            }
        }
    }
}

@Composable
private fun TBMShowcaseRoot(prefs: TBMShowcasePreferences) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(TBMTheme.colors.background)
            .windowInsetsPadding(WindowInsets.safeDrawing),
    ) {
        if (prefs.showDevHarness) {
            TBMDevHarnessRoot()
        } else {
            TBMShowcaseApp(prefs)
        }
    }
}
