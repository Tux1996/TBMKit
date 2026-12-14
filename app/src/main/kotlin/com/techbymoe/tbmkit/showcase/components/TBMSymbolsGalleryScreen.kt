package com.techbymoe.tbmkit.showcase.components

import androidx.compose.foundation.background
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.clickable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.containers.divider.TBMDivider
import com.techbymoe.tbmkit.controls.button.TBMButton
import com.techbymoe.tbmkit.controls.button.TBMButtonStyle
import com.techbymoe.tbmkit.controls.slider.TBMSlider
import com.techbymoe.tbmkit.controls.toggle.TBMToggle
import com.techbymoe.tbmkit.core.shapes.TBMContinuousRoundedCornerShape
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.icons.TBMIcon
import com.techbymoe.tbmkit.icons.TBMIconWeight
import com.techbymoe.tbmkit.icons.TBMSymbols
import com.techbymoe.tbmkit.icons.TBMVectorIcon
import com.techbymoe.tbmkit.inputs.searchbar.TBMSearchBar
import com.techbymoe.tbmkit.navigation.bar.TBMLargeTitleNavigationBar
import com.techbymoe.tbmkit.presentation.sheet.TBMBottomSheet
import com.techbymoe.tbmkit.presentation.sheet.TBMPresentationDetent

/**
 * Lets a deeply-nested catalog preview (TBMSymbols' own entry) trigger
 * the real Components-tab navigation stack to push the full gallery,
 * without threading a dedicated callback through the generic
 * [TBMComponentCatalogEntry] plumbing every other entry also uses.
 */
val LocalTBMSymbolsGalleryOpener = compositionLocalOf<() -> Unit> { {} }

/**
 * Spec section 21's "searchable icon gallery with live customization and
 * copyable Kotlin examples" for [TBMSymbols]. Every icon is a real
 * [TBMVectorIcon] from the generated Tabler Icons catalog (see
 * `icons/symbols/generated/`) — this screen is also the most direct way
 * to actually look at a broad, diverse slice of that catalog at once,
 * not just the handful spot-checked in TBMSymbols' own catalog entry.
 */
@Composable
fun TBMSymbolsGalleryScreen(onBack: () -> Unit) {
    val colors = TBMTheme.colors
    var query by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf<TBMVectorIcon?>(null) }

    // TBMVectorIcon doesn't expose `name` publicly (it's internal to
    // tbmkit-icons), so filtering and display both go through the public
    // byName map's own keys instead of reading icon.name from this module.
    val entries = remember { TBMSymbols.byName.entries.sortedBy { it.key } }
    val filtered = remember(query) {
        if (query.isBlank()) entries else entries.filter { it.key.contains(query, ignoreCase = true) }
    }

    Column(modifier = Modifier.fillMaxSize().background(colors.groupedBackground)) {
        TBMLargeTitleNavigationBar(title = "Symbols", collapseFraction = 0f, onBack = onBack)
        Box(modifier = Modifier.padding(horizontal = TBMTheme.spacing.lg, vertical = TBMTheme.spacing.sm)) {
            TBMSearchBar(query = query, onQueryChange = { query = it }, modifier = Modifier.fillMaxWidth())
        }
        TBMText(
            "${filtered.size} of ${entries.size} icons",
            style = TBMTheme.typography.footnote,
            color = colors.secondaryLabel,
            modifier = Modifier.padding(horizontal = TBMTheme.spacing.lg),
        )
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 72.dp),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(TBMTheme.spacing.md),
            horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm),
            verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm),
        ) {
            items(filtered, key = { it.key }) { (name, icon) ->
                Column(
                    modifier = Modifier
                        .aspectRatio(1f)
                        .clip(TBMContinuousRoundedCornerShape(12.dp))
                        .background(colors.secondaryGroupedBackground)
                        .clickable { selected = icon }
                        .padding(TBMTheme.spacing.xs),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    TBMIcon(icon, size = 26.dp, tint = colors.label)
                }
            }
        }
    }

    val icon = selected
    TBMBottomSheet(
        isPresented = icon != null,
        onDismissRequest = { selected = null },
        detent = TBMPresentationDetent.Medium,
    ) {
        if (icon != null) {
            TBMSymbolDetailSheet(icon = icon, name = entries.first { it.value === icon }.key)
        }
    }
}

@Composable
private fun TBMSymbolDetailSheet(icon: TBMVectorIcon, name: String) {
    val colors = TBMTheme.colors
    val clipboard = LocalClipboardManager.current
    var sizeDp by remember { mutableFloatStateOf(48f) }
    var weightIndex by remember { mutableFloatStateOf(TBMIconWeight.Regular.ordinal.toFloat()) }
    var filled by remember { mutableStateOf(false) }
    var copied by remember { mutableStateOf(false) }

    val weight = TBMIconWeight.entries[weightIndex.toInt().coerceIn(0, TBMIconWeight.entries.lastIndex)]

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(TBMTheme.spacing.lg),
        verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.lg),
    ) {
        TBMText(name, style = TBMTheme.typography.title2)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(TBMContinuousRoundedCornerShape(16.dp))
                .background(colors.tertiaryGroupedBackground)
                .padding(TBMTheme.spacing.xl),
            contentAlignment = Alignment.Center,
        ) {
            TBMIcon(icon, size = sizeDp.dp, weight = weight, filled = filled, tint = colors.accent)
        }

        TBMText("Size: ${sizeDp.toInt()}dp", style = TBMTheme.typography.footnote, color = colors.secondaryLabel)
        TBMSlider(value = sizeDp, onValueChange = { sizeDp = it }, valueRange = 16f..96f)

        TBMText("Weight: ${weight.name}", style = TBMTheme.typography.footnote, color = colors.secondaryLabel)
        TBMSlider(
            value = weightIndex,
            onValueChange = { weightIndex = it },
            valueRange = 0f..(TBMIconWeight.entries.size - 1).toFloat(),
            steps = TBMIconWeight.entries.size - 2,
        )

        Row(horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm), verticalAlignment = Alignment.CenterVertically) {
            TBMText("Filled", style = TBMTheme.typography.body, modifier = Modifier.weight(1f))
            TBMToggle(checked = filled, onCheckedChange = { filled = it })
        }

        TBMDivider()

        val code = buildString {
            append("TBMIcon(\n")
            append("    TBMSymbols.").append(pascalCaseFromKebab(name)).append(",\n")
            if (sizeDp.toInt() != 24) append("    size = ").append(sizeDp.toInt()).append(".dp,\n")
            if (weight != TBMIconWeight.Regular) append("    weight = TBMIconWeight.").append(weight.name).append(",\n")
            if (filled) append("    filled = true,\n")
            append(")")
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(TBMContinuousRoundedCornerShape(12.dp))
                .background(colors.tertiaryGroupedBackground)
                .padding(TBMTheme.spacing.md),
        ) {
            TBMText(code, style = TBMTheme.typography.footnote.copy(fontFamily = FontFamily.Monospace), color = colors.label)
        }
        TBMButton(
            text = if (copied) "Copied!" else "Copy code",
            style = TBMButtonStyle.Bordered,
            onClick = {
                clipboard.setText(AnnotatedString(code))
                copied = true
            },
        )
    }
}

private fun pascalCaseFromKebab(kebab: String): String =
    kebab.split("-").filter { it.isNotEmpty() }.joinToString("") { it.replaceFirstChar(Char::uppercaseChar) }
