package com.techbymoe.tbmkit.showcase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.colors.TBMColor
import com.techbymoe.tbmkit.core.colors.TBMColorScheme
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.shapes.TBMContinuousRoundedCornerShape
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMAppearance
import com.techbymoe.tbmkit.core.theme.TBMDesignStyle
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.core.typography.TBMTypography

private enum class ShowcasePhase { Phase1, Phase2, Phase2b, Phase3, Phase4, Phase4b, Phase5, Phase6a, Phase6b, Phase6c, Phase6d, Phase6e, Phase6f }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TBMTheme(appearance = TBMAppearance.System, designStyle = TBMDesignStyle.Classic) {
                ShowcaseRoot()
            }
        }
    }
}

@Composable
private fun ShowcaseRoot() {
    val colors = TBMTheme.colors
    val spacing = TBMTheme.spacing
    var phase by remember { mutableStateOf(ShowcasePhase.Phase6f) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .windowInsetsPadding(WindowInsets.safeDrawing),
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = spacing.lg, vertical = spacing.sm),
                horizontalArrangement = Arrangement.spacedBy(spacing.sm),
            ) {
                ShowcasePhase.entries.forEach { item ->
                    PhaseChip(
                        label = when (item) {
                            ShowcasePhase.Phase1 -> "Phase 1"
                            ShowcasePhase.Phase2 -> "Phase 2"
                            ShowcasePhase.Phase2b -> "Phase 2b"
                            ShowcasePhase.Phase3 -> "Phase 3"
                            ShowcasePhase.Phase4 -> "Phase 4"
                            ShowcasePhase.Phase4b -> "Phase 4b"
                            ShowcasePhase.Phase5 -> "Phase 5"
                            ShowcasePhase.Phase6a -> "Phase 6a"
                            ShowcasePhase.Phase6b -> "Phase 6b"
                            ShowcasePhase.Phase6c -> "Phase 6c"
                            ShowcasePhase.Phase6d -> "Phase 6d"
                            ShowcasePhase.Phase6e -> "Phase 6e"
                            ShowcasePhase.Phase6f -> "Phase 6f"
                        },
                        selected = item == phase,
                        colors = colors,
                        onClick = { phase = item },
                    )
                }
            }
            when (phase) {
                ShowcasePhase.Phase1 -> Phase1ShowcaseScreen()
                ShowcasePhase.Phase2 -> Phase2ShowcaseScreen()
                ShowcasePhase.Phase2b -> Phase2bShowcaseScreen()
                ShowcasePhase.Phase3 -> Phase3ShowcaseScreen()
                ShowcasePhase.Phase4 -> Phase4ShowcaseScreen()
                ShowcasePhase.Phase4b -> Phase4bShowcaseScreen()
                ShowcasePhase.Phase5 -> Phase5ShowcaseScreen()
                ShowcasePhase.Phase6a -> Phase6aShowcaseScreen()
                ShowcasePhase.Phase6b -> Phase6bShowcaseScreen()
                ShowcasePhase.Phase6c -> Phase6cShowcaseScreen()
                ShowcasePhase.Phase6d -> Phase6dShowcaseScreen()
                ShowcasePhase.Phase6e -> Phase6eShowcaseScreen()
                ShowcasePhase.Phase6f -> Phase6fShowcaseScreen()
            }
        }
    }
}

/**
 * A Phase 1 proof-of-concept screen. It exercises everything this phase
 * shipped — `TBMTheme`, the semantic color scheme, `TBMTypography`,
 * `TBMSpacing`, the continuous-corner shape and `Modifier.tbmPressable` —
 * using `BasicText` (plain Compose Foundation, no Material) as a stand-in
 * for `TBMText`, which lands in Phase 2. The full Components tab replaces
 * this screen in Phase 7.
 */
@Composable
private fun Phase1ShowcaseScreen() {
    val colors = TBMTheme.colors
    val typography = TBMTheme.typography
    val spacing = TBMTheme.spacing
    var tapCount by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = spacing.lg, vertical = spacing.xl),
        verticalArrangement = Arrangement.spacedBy(spacing.xl),
    ) {
        BasicText(text = "TBMKit", style = typography.largeTitle.copy(color = colors.label))
        BasicText(
            text = "Apple-inspired design. Native Android performance.",
            style = typography.subheadline.copy(color = colors.secondaryLabel),
        )

        SectionCard(title = "Phase 1 — Foundation", colors = colors, typography = typography) {
            BasicText(
                "Theme, colors, typography, spacing, shapes and accessibility " +
                    "foundations are in place. Tap the swatch below — it uses " +
                    "Modifier.tbmPressable, the shared press-feedback modifier " +
                    "every future control will build on.",
                style = typography.body.copy(color = colors.label),
            )
        }

        SectionCard(title = "Color scheme", colors = colors, typography = typography) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(spacing.sm),
            ) {
                listOf(
                    TBMColor.SystemBlue.resolve(colors.isDark),
                    TBMColor.SystemGreen.resolve(colors.isDark),
                    TBMColor.SystemRed.resolve(colors.isDark),
                    TBMColor.SystemOrange.resolve(colors.isDark),
                    TBMColor.SystemPurple.resolve(colors.isDark),
                ).forEach { swatch ->
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(swatch, TBMContinuousRoundedCornerShape(10.dp)),
                    )
                }
            }
        }

        SectionCard(title = "Continuous corner + press feedback", colors = colors, typography = typography) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .background(colors.accent, TBMContinuousRoundedCornerShape(16.dp))
                    .tbmPressable(contentDescription = "Tap counter") { tapCount++ },
                contentAlignment = androidx.compose.ui.Alignment.Center,
            ) {
                BasicText(
                    text = "Tapped $tapCount times",
                    style = typography.headline.copy(color = androidx.compose.ui.graphics.Color.White),
                )
            }
        }
    }
}

/**
 * Dev-only phase switcher chip. Deliberately not `TBMSegmentedControl`:
 * that component renders equal-width segments sized to fill its container,
 * which is correct for its real use (2-5 short options, as in Phase 2's
 * showcase) but overlapped and wrapped once this list grew to 7 "Phase Nb"
 * labels squeezed into 1/7 of the screen each. A horizontally scrolling
 * row of intrinsically-sized chips scales to any number of phases instead.
 */
@Composable
private fun PhaseChip(
    label: String,
    selected: Boolean,
    colors: TBMColorScheme,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .background(
                if (selected) colors.accent else colors.systemFill,
                TBMContinuousRoundedCornerShape(8.dp),
            )
            .tbmPressable(contentDescription = label, onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 6.dp),
    ) {
        TBMText(
            text = label,
            style = TBMTheme.typography.footnote,
            color = if (selected) androidx.compose.ui.graphics.Color.White else androidx.compose.ui.graphics.Color.Unspecified,
        )
    }
}

@Composable
private fun SectionCard(
    title: String,
    colors: TBMColorScheme,
    typography: TBMTypography,
    content: @Composable () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(colors.secondaryGroupedBackground, TBMContinuousRoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        BasicText(text = title, style = typography.headline.copy(color = colors.label))
        content()
    }
}
