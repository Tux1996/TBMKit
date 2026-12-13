package com.techbymoe.tbmkit.icons.category

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import com.techbymoe.tbmkit.icons.TBMIconDrawer
import com.techbymoe.tbmkit.icons.tbmIconStroke

/** Transportation-category icons: car, bus, bike. */
object TBMTransportationIcons {
    val Car = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val body = Path().apply {
            moveTo(w * 0.14f, h * 0.62f)
            lineTo(w * 0.22f, h * 0.4f)
            lineTo(w * 0.36f, h * 0.32f)
            lineTo(w * 0.64f, h * 0.32f)
            lineTo(w * 0.78f, h * 0.4f)
            lineTo(w * 0.86f, h * 0.62f)
            close()
        }
        drawPath(body, color = color, style = tbmIconStroke(strokeWidthPx))
        drawCircle(color, w * 0.1f, Offset(w * 0.3f, h * 0.68f), style = tbmIconStroke(strokeWidthPx * 0.8f))
        drawCircle(color, w * 0.1f, Offset(w * 0.7f, h * 0.68f), style = tbmIconStroke(strokeWidthPx * 0.8f))
    }

    val Bus = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawRoundRect(color, Offset(w * 0.18f, h * 0.18f), Size(w * 0.64f, h * 0.5f), CornerRadius(w * 0.06f), style = tbmIconStroke(strokeWidthPx))
        drawLine(color, Offset(w * 0.18f, h * 0.4f), Offset(w * 0.82f, h * 0.4f), strokeWidthPx * 0.8f)
        drawCircle(color, w * 0.08f, Offset(w * 0.32f, h * 0.76f), style = tbmIconStroke(strokeWidthPx * 0.8f))
        drawCircle(color, w * 0.08f, Offset(w * 0.68f, h * 0.76f), style = tbmIconStroke(strokeWidthPx * 0.8f))
    }

    val Bike = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawCircle(color, w * 0.16f, Offset(w * 0.26f, h * 0.68f), style = tbmIconStroke(strokeWidthPx))
        drawCircle(color, w * 0.16f, Offset(w * 0.74f, h * 0.68f), style = tbmIconStroke(strokeWidthPx))
        val frame = Path().apply {
            moveTo(w * 0.26f, h * 0.68f)
            lineTo(w * 0.46f, h * 0.36f)
            lineTo(w * 0.68f, h * 0.36f)
            lineTo(w * 0.74f, h * 0.68f)
            moveTo(w * 0.46f, h * 0.36f)
            lineTo(w * 0.58f, h * 0.68f)
            lineTo(w * 0.26f, h * 0.68f)
        }
        drawPath(frame, color = color, style = tbmIconStroke(strokeWidthPx * 0.8f))
    }
}
