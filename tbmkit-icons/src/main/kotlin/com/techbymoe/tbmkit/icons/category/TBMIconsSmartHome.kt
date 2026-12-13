package com.techbymoe.tbmkit.icons.category

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Fill
import com.techbymoe.tbmkit.icons.TBMIconDrawer
import com.techbymoe.tbmkit.icons.tbmIconStroke

/** Smart-home-category icons: lightbulb, thermostat, lock, speaker. */
object TBMSmartHomeIcons {
    val Lightbulb = TBMIconDrawer { color, strokeWidthPx, filled ->
        val w = size.width; val h = size.height
        val center = Offset(w * 0.5f, h * 0.42f)
        val radius = w * 0.26f
        drawCircle(color, radius, center, style = if (filled) Fill else tbmIconStroke(strokeWidthPx))
        drawRoundRect(color, Offset(w * 0.4f, h * 0.68f), Size(w * 0.2f, h * 0.14f), CornerRadius(w * 0.02f), style = tbmIconStroke(strokeWidthPx))
        drawLine(color, Offset(w * 0.42f, h * 0.84f), Offset(w * 0.58f, h * 0.84f), strokeWidthPx * 0.8f, cap = StrokeCap.Round)
    }

    val Thermostat = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val center = Offset(w * 0.5f, h * 0.5f)
        drawCircle(color, w * 0.32f, center, style = tbmIconStroke(strokeWidthPx))
        drawCircle(color, w * 0.05f, center, style = Fill)
        drawLine(color, center, Offset(w * 0.5f, h * 0.26f), strokeWidthPx * 0.8f, cap = StrokeCap.Round)
    }

    val Lock = TBMIconDrawer { color, strokeWidthPx, filled ->
        val w = size.width; val h = size.height
        drawArc(color, 180f, 180f, false, Offset(w * 0.3f, h * 0.18f), Size(w * 0.4f, h * 0.4f), style = tbmIconStroke(strokeWidthPx))
        drawRoundRect(color, Offset(w * 0.2f, h * 0.44f), Size(w * 0.6f, h * 0.42f), CornerRadius(w * 0.06f), style = if (filled) Fill else tbmIconStroke(strokeWidthPx))
    }

    val Speaker = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawRoundRect(color, Offset(w * 0.28f, h * 0.14f), Size(w * 0.44f, h * 0.72f), CornerRadius(w * 0.08f), style = tbmIconStroke(strokeWidthPx))
        drawCircle(color, w * 0.06f, Offset(w * 0.5f, h * 0.26f), style = Fill)
        drawCircle(color, w * 0.14f, Offset(w * 0.5f, h * 0.58f), style = tbmIconStroke(strokeWidthPx))
    }

    val Bolt = TBMIconDrawer { color, _, _ ->
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(w * 0.56f, h * 0.08f)
            lineTo(w * 0.28f, h * 0.58f)
            lineTo(w * 0.48f, h * 0.58f)
            lineTo(w * 0.42f, h * 0.92f)
            lineTo(w * 0.74f, h * 0.4f)
            lineTo(w * 0.54f, h * 0.4f)
            close()
        }
        drawPath(path, color, style = Fill)
    }
}
