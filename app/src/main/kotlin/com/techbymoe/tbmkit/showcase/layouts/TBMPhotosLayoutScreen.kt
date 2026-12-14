package com.techbymoe.tbmkit.showcase.layouts

import androidx.compose.foundation.background
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.containers.grid.TBMGridCells
import com.techbymoe.tbmkit.containers.grid.TBMLazyVGrid
import com.techbymoe.tbmkit.controls.button.TBMButton
import com.techbymoe.tbmkit.controls.button.TBMButtonStyle
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import com.techbymoe.tbmkit.graphics.gradient.TBMLinearGradient
import com.techbymoe.tbmkit.icons.TBMIcon
import com.techbymoe.tbmkit.icons.TBMIcons
import com.techbymoe.tbmkit.navigation.bar.TBMLargeTitleNavigationBar

private typealias ColorPicker = (com.techbymoe.tbmkit.core.colors.TBMColorScheme) -> Color

private data class PhotoTile(val id: Int, val section: String, val colors: List<ColorPicker>)

private fun samplePhotos(): List<PhotoTile> {
    val palettes: List<List<ColorPicker>> = listOf(
        listOf({ scheme: com.techbymoe.tbmkit.core.colors.TBMColorScheme -> scheme.systemBlue }, { scheme -> scheme.systemTeal }),
        listOf({ scheme -> scheme.systemPink }, { scheme -> scheme.systemPurple }),
        listOf({ scheme -> scheme.systemOrange }, { scheme -> scheme.systemYellow }),
        listOf({ scheme -> scheme.systemGreen }, { scheme -> scheme.systemTeal }),
        listOf({ scheme -> scheme.systemIndigo }, { scheme -> scheme.systemBlue }),
    )
    var id = 0
    return listOf("Today" to 4, "Yesterday" to 5, "This Week" to 6).flatMap { (section, count) ->
        (0 until count).map { PhotoTile(id++, section, palettes[id % palettes.size]) }
    }
}

/**
 * A full iOS-style "Photos" layout demo (spec section 21): a grid grouped
 * by date with a real multi-select mode — built entirely from TBMKit
 * components (gradient tiles standing in for real photo content).
 */
@Composable
fun TBMPhotosLayoutScreen(onBack: () -> Unit) {
    val colors = TBMTheme.colors
    val photos = remember { samplePhotos() }
    var selectMode by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf(setOf<Int>()) }

    Column(modifier = Modifier.fillMaxSize()) {
        TBMLargeTitleNavigationBar(
            title = "Photos",
            collapseFraction = 0f,
            onBack = onBack,
            trailing = {
                TBMButton(
                    text = if (selectMode) "Done" else "Select",
                    style = TBMButtonStyle.Plain,
                    onClick = { selectMode = !selectMode; if (!selectMode) selected = emptySet() },
                )
            },
        )
        if (selectMode) {
            TBMText(
                "${selected.size} selected",
                style = TBMTheme.typography.footnote,
                color = colors.secondaryLabel,
                modifier = Modifier.padding(horizontal = TBMTheme.spacing.lg, vertical = TBMTheme.spacing.xs),
            )
        }
        TBMLazyVGrid(
            columns = TBMGridCells.Fixed(3),
            modifier = Modifier.fillMaxSize(),
            spacing = 2.dp,
            contentPadding = PaddingValues(2.dp),
        ) {
            photos.groupBy { it.section }.forEach { (section, tiles) ->
                item(span = { GridItemSpan(maxLineSpan) }) {
                    TBMText(section, style = TBMTheme.typography.headline, color = colors.label, modifier = Modifier.padding(TBMTheme.spacing.sm))
                }
                items(tiles.size) { index ->
                    val tile = tiles[index]
                    val isSelected = tile.id in selected
                    Box(
                        modifier = Modifier
                            .aspectRatio(1f)
                            .fillMaxWidth()
                            .background(TBMLinearGradient(tile.colors.map { it(colors) }))
                            .semantics { contentDescription = "Photo ${index + 1}, $section" }
                            .selectable(selected = isSelected, enabled = selectMode) {
                                selected = if (isSelected) selected - tile.id else selected + tile.id
                            },
                    ) {
                        if (selectMode) {
                            Box(
                                modifier = Modifier
                                    .padding(6.dp)
                                    .size(22.dp)
                                    .clip(CircleShape)
                                    .background(if (isSelected) colors.systemBlue else Color.Black.copy(alpha = 0.35f)),
                                contentAlignment = Alignment.Center,
                            ) {
                                if (isSelected) TBMIcon(TBMIcons.Productivity.CheckCircle, tint = Color.White, size = 16.dp, filled = true)
                            }
                        }
                    }
                }
            }
        }
    }
}
