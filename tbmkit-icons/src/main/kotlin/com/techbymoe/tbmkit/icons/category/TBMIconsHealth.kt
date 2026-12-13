package com.techbymoe.tbmkit.icons.category

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.rotate
import com.techbymoe.tbmkit.icons.TBMIconDrawer
import com.techbymoe.tbmkit.icons.tbmIconStroke

/** Health-category icons: heart, pulse, pill, thermometer. */
object TBMHealthIcons {
    val Heart = TBMIconDrawer { color, strokeWidthPx, filled ->
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(w * 0.5f, h * 0.78f)
            cubicTo(w * 0.2f, h * 0.56f, w * 0.1f, h * 0.36f, w * 0.26f, h * 0.22f)
            cubicTo(w * 0.38f, h * 0.12f, w * 0.5f, h * 0.2f, w * 0.5f, h * 0.32f)
            cubicTo(w * 0.5f, h * 0.2f, w * 0.62f, h * 0.12f, w * 0.74f, h * 0.22f)
            cubicTo(w * 0.9f, h * 0.36f, w * 0.8f, h * 0.56f, w * 0.5f, h * 0.78f)
            close()
        }
        drawPath(path, color = color, style = if (filled) Fill else tbmIconStroke(strokeWidthPx))
    }

    val Pulse = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(w * 0.1f, h * 0.5f)
            lineTo(w * 0.32f, h * 0.5f)
            lineTo(w * 0.42f, h * 0.26f)
            lineTo(w * 0.58f, h * 0.74f)
            lineTo(w * 0.68f, h * 0.5f)
            lineTo(w * 0.9f, h * 0.5f)
        }
        drawPath(path, color = color, style = tbmIconStroke(strokeWidthPx))
    }

    val Pill = TBMIconDrawer { color, strokeWidthPx, filled ->
        val w = size.width; val h = size.height
        rotate(degrees = -45f) {
            drawRoundRect(
                color = color,
                topLeft = Offset(w * 0.2f, h * 0.38f),
                size = Size(w * 0.6f, h * 0.24f),
                cornerRadius = CornerRadius(h * 0.12f),
                style = if (filled) Fill else tbmIconStroke(strokeWidthPx),
            )
            drawLine(color, Offset(w * 0.5f, h * 0.38f), Offset(w * 0.5f, h * 0.62f), strokeWidthPx * 0.7f)
        }
    }

    val Thermometer = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawLine(color, Offset(w * 0.5f, h * 0.16f), Offset(w * 0.5f, h * 0.62f), strokeWidthPx, cap = StrokeCap.Round)
        drawCircle(color, w * 0.12f, Offset(w * 0.5f, h * 0.74f), style = Fill)
    }
}
