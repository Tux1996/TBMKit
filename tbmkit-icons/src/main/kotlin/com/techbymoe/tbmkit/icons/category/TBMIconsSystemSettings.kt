package com.techbymoe.tbmkit.icons.category

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Fill
import com.techbymoe.tbmkit.icons.TBMIconDrawer
import com.techbymoe.tbmkit.icons.tbmIconStroke
import kotlin.math.cos
import kotlin.math.sin

/** System-settings-category icons: gear, sliders, toggle, info. */
object TBMSystemSettingsIcons {
    val Gear = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val center = Offset(w * 0.5f, h * 0.5f)
        val outerR = w * 0.34f
        val innerR = w * 0.22f
        repeat(8) { i ->
            val angle = Math.toRadians((i * 45).toDouble())
            val start = Offset(center.x + innerR * cos(angle).toFloat(), center.y + innerR * sin(angle).toFloat())
            val end = Offset(center.x + outerR * cos(angle).toFloat(), center.y + outerR * sin(angle).toFloat())
            drawLine(color, start, end, strokeWidthPx * 1.3f, cap = StrokeCap.Round)
        }
        drawCircle(color, innerR * 0.75f, center, style = tbmIconStroke(strokeWidthPx))
    }

    val Sliders = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        listOf(0.3f, 0.5f, 0.7f).forEachIndexed { i, y ->
            drawLine(color, Offset(w * 0.16f, h * y), Offset(w * 0.84f, h * y), strokeWidthPx * 0.7f, cap = StrokeCap.Round)
            val knobX = w * (0.35f + i * 0.15f)
            drawCircle(color, w * 0.06f, Offset(knobX, h * y), style = Fill)
        }
    }

    val Toggle = TBMIconDrawer { color, strokeWidthPx, filled ->
        val w = size.width; val h = size.height
        drawRoundRect(
            color = color,
            topLeft = Offset(w * 0.14f, h * 0.34f),
            size = Size(w * 0.72f, h * 0.32f),
            cornerRadius = CornerRadius(h * 0.16f),
            style = if (filled) Fill else tbmIconStroke(strokeWidthPx),
        )
        drawCircle(color, w * 0.12f, Offset(w * 0.68f, h * 0.5f), style = Fill)
    }

    val Info = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawCircle(color, w * 0.34f, Offset(w * 0.5f, h * 0.5f), style = tbmIconStroke(strokeWidthPx))
        drawCircle(color, strokeWidthPx * 0.6f, Offset(w * 0.5f, h * 0.32f), style = Fill)
        drawLine(color, Offset(w * 0.5f, h * 0.44f), Offset(w * 0.5f, h * 0.68f), strokeWidthPx, cap = StrokeCap.Round)
    }
}
