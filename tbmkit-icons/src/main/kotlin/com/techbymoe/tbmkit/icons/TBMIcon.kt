package com.techbymoe.tbmkit.icons

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.theme.TBMTheme

/**
 * SF Symbols' full nine-step weight scale — thicker strokes at heavier
 * weights, same glyph geometry. `Regular`/`Medium`/`Semibold`/`Bold` keep
 * the exact fractions they shipped with before this scale had the other
 * five steps, so no existing icon's rendering shifts by adding them.
 */
enum class TBMIconWeight(internal val strokeFraction: Float) {
    UltraLight(0.040f),
    Thin(0.052f),
    Light(0.062f),
    Regular(0.072f),
    Medium(0.086f),
    Semibold(0.10f),
    Bold(0.118f),
    Heavy(0.136f),
    Black(0.155f),
}

/**
 * A single icon's drawing routine — real vector drawing on [DrawScope]
 * (lines, arcs, paths), not a bitmap asset. The `filled` parameter
 * switches between SF Symbols' "outline" and "fill" variants where a
 * glyph supports both; icons that only make sense one way (most of them)
 * ignore it.
 */
fun interface TBMIconDrawer {
    fun DrawScope.draw(color: Color, strokeWidthPx: Float, filled: Boolean)
}

/**
 * SwiftUI's `Image(systemName:)` — TBMKit's own icon set, drawn as real
 * vector graphics on [androidx.compose.foundation.Canvas] rather than
 * bitmap assets, so every icon is resolution-independent and recolors via
 * [tint] with no asset variants needed. See [TBMIcons] for the catalog.
 */
@Composable
fun TBMIcon(
    icon: TBMIconDrawer,
    modifier: Modifier = Modifier,
    tint: Color = TBMTheme.colors.label,
    size: Dp = 24.dp,
    weight: TBMIconWeight = TBMIconWeight.Regular,
    filled: Boolean = false,
    contentDescription: String? = null,
) {
    Canvas(
        modifier = modifier
            .size(size)
            .let { base ->
                if (contentDescription != null) {
                    base.semantics { this.contentDescription = contentDescription }
                } else {
                    base
                }
            },
    ) {
        val strokeWidthPx = this.size.minDimension * weight.strokeFraction
        with(icon) { draw(tint, strokeWidthPx, filled) }
    }
}

/**
 * SwiftUI's string-literal form — `Image(systemName: "heart.fill")` —
 * for [TBMSymbols]. A trailing `.fill` requests the filled variant, the
 * same suffix convention SF Symbols itself uses; the bare name requests
 * the outline. Looked up against [TBMSymbols.byName] at call time, so a
 * misspelled name fails loudly with the names that *do* exist rather
 * than silently drawing nothing.
 */
@Composable
fun TBMIcon(
    symbolName: String,
    modifier: Modifier = Modifier,
    tint: Color = TBMTheme.colors.label,
    size: Dp = 24.dp,
    weight: TBMIconWeight = TBMIconWeight.Regular,
    contentDescription: String? = null,
) {
    val filled = symbolName.endsWith(".fill")
    val baseName = if (filled) symbolName.removeSuffix(".fill") else symbolName
    val icon = TBMSymbols.byName[baseName]
    requireNotNull(icon) {
        "No TBMSymbols icon named \"$baseName\" (from \"$symbolName\"). " +
            "See TBMSymbols.byName.keys, or the searchable gallery in the showcase app, for valid names."
    }
    TBMIcon(icon = icon, modifier = modifier, tint = tint, size = size, weight = weight, filled = filled, contentDescription = contentDescription)
}
