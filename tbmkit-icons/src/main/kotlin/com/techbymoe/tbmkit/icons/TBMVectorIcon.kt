package com.techbymoe.tbmkit.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.geometry.Offset

/**
 * One [TBMSymbols] glyph: real vector path data in a 24x24 coordinate
 * space (Tabler Icons' own artboard), not a bitmap or a hand-drawn
 * [TBMIconDrawer]. [outlinePathData] and [filledPathData] use the exact
 * SVG/Android-`pathData` command grammar (M/L/H/V/C/S/Q/T/A/Z, absolute
 * or relative) — [PathParser], a public Compose UI primitive, parses it
 * at first use and the result is cached, so every icon is only parsed
 * once no matter how many times it's drawn.
 *
 * Not every Tabler icon ships a distinct filled artwork (Tabler's filled
 * set is a smaller, newer subset of its outline set) — [filledPathData]
 * is `null` for those, and requesting `filled = true` on one of them
 * honestly falls back to the outline stroke rather than guessing at a
 * filled shape Tabler itself never drew.
 */
class TBMVectorIcon internal constructor(
    internal val name: String,
    internal val outlinePathData: String,
    internal val filledPathData: String?,
) : TBMIconDrawer {
    override fun DrawScope.draw(color: Color, strokeWidthPx: Float, filled: Boolean) {
        val pathData = if (filled) filledPathData ?: outlinePathData else outlinePathData
        val useFill = filled && filledPathData != null
        drawTablerPath(pathData, color, strokeWidthPx, useFill)
    }
}

/** Parsed-[Path] cache, keyed by raw path-data string, so repeat draws of the same glyph never re-parse it. */
private val tablerPathCache = HashMap<String, Path>()

private fun parsedTablerPath(pathData: String): Path =
    tablerPathCache.getOrPut(pathData) { PathParser().parsePathString(pathData).toPath() }

/** Tabler's artboard is always a 24x24 viewBox; every path's coordinates are authored in that space. */
private const val TablerArtboardSize = 24f

private fun DrawScope.drawTablerPath(pathData: String, color: Color, strokeWidthPx: Float, fill: Boolean) {
    val path = parsedTablerPath(pathData)
    val scaleFactor = size.minDimension / TablerArtboardSize
    if (scaleFactor <= 0f) return
    scale(scaleFactor, scaleFactor, pivot = Offset.Zero) {
        if (fill) {
            drawPath(path, color = color, style = Fill)
        } else {
            // strokeWidthPx is sized for the *final* on-screen pixels; the
            // canvas itself is scaled up by scaleFactor here, so the stroke
            // width fed into the (now-scaled) coordinate space has to be
            // shrunk by the same factor to come out the intended width.
            drawPath(path, color = color, style = tbmIconStroke(strokeWidthPx / scaleFactor))
        }
    }
}
