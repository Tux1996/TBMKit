package com.techbymoe.tbmkit.icons

import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke

/** The round-cap, round-join stroke every icon in [TBMIcons] draws with, matching SF Symbols' own line rendering. */
internal fun tbmIconStroke(widthPx: Float, dashed: Boolean = false): Stroke = Stroke(
    width = widthPx,
    cap = StrokeCap.Round,
    join = StrokeJoin.Round,
    pathEffect = if (dashed) PathEffect.dashPathEffect(floatArrayOf(widthPx * 1.6f, widthPx * 1.6f)) else null,
)
