package com.techbymoe.tbmkit.showcase.components

import androidx.compose.foundation.background
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.containers.list.TBMListRow
import com.techbymoe.tbmkit.containers.list.TBMSection
import com.techbymoe.tbmkit.controls.button.TBMButton
import com.techbymoe.tbmkit.controls.button.TBMButtonStyle
import com.techbymoe.tbmkit.core.TBMControlSize
import com.techbymoe.tbmkit.core.shapes.TBMContinuousRoundedCornerShape
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMAppearance
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.navigation.bar.TBMLargeTitleNavigationBar
import com.techbymoe.tbmkit.navigation.bar.TBMNavigationBar
import com.techbymoe.tbmkit.navigation.stack.TBMNavigationStack
import com.techbymoe.tbmkit.navigation.stack.rememberTBMNavigationStackState

private val AllCatalogEntries: List<TBMComponentCatalogEntry> =
    ControlsCatalogEntries + InputsCatalogEntries + ContainersCatalogEntries +
        NavigationCatalogEntries + PresentationCatalogEntries + IndicatorsCatalogEntries +
        GraphicsCatalogEntries + EffectsCatalogEntries + AnimationsCatalogEntries

private sealed interface TBMComponentsRoute {
    data object Catalog : TBMComponentsRoute
    data class Demo(val entryId: String) : TBMComponentsRoute
    data object SymbolsGallery : TBMComponentsRoute
}

/**
 * The real Components tab (spec section 21): a browsable catalog grouped
 * by category, pushing to a per-component demo page via a real
 * [TBMNavigationStack] — the same push/pop mechanism (predictive back
 * included) a consumer app would use, exercised here rather than faked
 * with a plain `when`.
 */
@Composable
fun TBMComponentsTabScreen() {
    val navState = rememberTBMNavigationStackState<TBMComponentsRoute>(TBMComponentsRoute.Catalog)

    CompositionLocalProvider(LocalTBMSymbolsGalleryOpener provides { navState.push(TBMComponentsRoute.SymbolsGallery) }) {
        TBMNavigationStack(state = navState) { route ->
            when (route) {
                TBMComponentsRoute.Catalog -> ComponentsCatalogScreen(onSelect = { navState.push(TBMComponentsRoute.Demo(it)) })
                is TBMComponentsRoute.Demo -> {
                    val entry = AllCatalogEntries.first { it.id == route.entryId }
                    ComponentDemoScreen(entry = entry, onBack = { navState.pop() })
                }
                TBMComponentsRoute.SymbolsGallery -> TBMSymbolsGalleryScreen(onBack = { navState.pop() })
            }
        }
    }
}

@Composable
private fun ComponentsCatalogScreen(onSelect: (String) -> Unit) {
    val colors = TBMTheme.colors
    val byCategory = AllCatalogEntries.groupBy { it.category }

    Column(modifier = Modifier.fillMaxSize()) {
        TBMLargeTitleNavigationBar(title = "Components", collapseFraction = 0f)
        LazyColumn(
            modifier = Modifier.fillMaxSize().background(colors.groupedBackground),
            contentPadding = PaddingValues(vertical = TBMTheme.spacing.lg),
            verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.lg),
        ) {
            byCategory.forEach { (category, entries) ->
                item {
                    TBMSection(
                        header = category,
                        rows = entries.map { entry ->
                            {
                                TBMListRow(
                                    title = entry.name,
                                    showDisclosureChevron = true,
                                    onClick = { onSelect(entry.id) },
                                )
                            }
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun ComponentDemoScreen(entry: TBMComponentCatalogEntry, onBack: () -> Unit) {
    val colors = TBMTheme.colors
    val clipboard = LocalClipboardManager.current
    var previewAppearance by remember { mutableStateOf(TBMAppearance.System) }
    var copied by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize()) {
        TBMNavigationBar(title = entry.name, onBack = onBack)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(TBMTheme.spacing.lg),
            verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.xl),
        ) {
            DemoSectionLabel("Preview")
            TBMTheme(appearance = previewAppearance, designStyle = TBMTheme.designStyle) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(TBMContinuousRoundedCornerShape(16.dp))
                        .background(TBMTheme.colors.secondaryGroupedBackground)
                        .padding(TBMTheme.spacing.lg),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm)) {
                        entry.preview()
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm)) {
                TBMButton(
                    text = "Light",
                    style = if (previewAppearance == TBMAppearance.Light) TBMButtonStyle.BorderedProminent else TBMButtonStyle.Bordered,
                    size = TBMControlSize.Small,
                    onClick = { previewAppearance = TBMAppearance.Light },
                )
                TBMButton(
                    text = "Dark",
                    style = if (previewAppearance == TBMAppearance.Dark) TBMButtonStyle.BorderedProminent else TBMButtonStyle.Bordered,
                    size = TBMControlSize.Small,
                    onClick = { previewAppearance = TBMAppearance.Dark },
                )
                TBMButton(
                    text = "System",
                    style = if (previewAppearance == TBMAppearance.System) TBMButtonStyle.BorderedProminent else TBMButtonStyle.Bordered,
                    size = TBMControlSize.Small,
                    onClick = { previewAppearance = TBMAppearance.System },
                )
            }

            DemoSectionLabel("Description")
            TBMText(entry.description, style = TBMTheme.typography.body, color = colors.label)

            DemoSectionLabel("Usage")
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(TBMContinuousRoundedCornerShape(12.dp))
                    .background(colors.tertiaryBackground)
                    .padding(TBMTheme.spacing.md),
            ) {
                TBMText(entry.usageCode, style = TBMTheme.typography.footnote.copy(fontFamily = FontFamily.Monospace), color = colors.label)
            }
            TBMButton(
                text = if (copied) "Copied!" else "Copy code",
                style = TBMButtonStyle.Bordered,
                onClick = {
                    clipboard.setText(AnnotatedString(entry.usageCode))
                    copied = true
                },
            )

            DemoSectionLabel("Accessibility")
            TBMText(entry.accessibilityNotes, style = TBMTheme.typography.body, color = colors.secondaryLabel)
        }
    }
}

@Composable
private fun DemoSectionLabel(text: String) {
    TBMText(text, style = TBMTheme.typography.headline, color = TBMTheme.colors.label)
}
