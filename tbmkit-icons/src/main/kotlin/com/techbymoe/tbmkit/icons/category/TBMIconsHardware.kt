package com.techbymoe.tbmkit.icons.category

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import com.techbymoe.tbmkit.icons.TBMIconDrawer
import com.techbymoe.tbmkit.icons.tbmIconStroke

/** Hardware-category icons: laptop, desktop, keyboard, printer. */
object TBMHardwareIcons {
    val Laptop = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawRoundRect(color, Offset(w * 0.2f, h * 0.2f), Size(w * 0.6f, h * 0.4f), CornerRadius(w * 0.04f), style = tbmIconStroke(strokeWidthPx))
        drawLine(color, Offset(w * 0.1f, h * 0.72f), Offset(w * 0.9f, h * 0.72f), strokeWidthPx, cap = StrokeCap.Round)
        val tray = Path().apply {
            moveTo(w * 0.1f, h * 0.72f)
            lineTo(w * 0.2f, h * 0.84f)
            lineTo(w * 0.8f, h * 0.84f)
            lineTo(w * 0.9f, h * 0.72f)
        }
        drawPath(tray, color = color, style = tbmIconStroke(strokeWidthPx))
    }

    val Desktop = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawRoundRect(color, Offset(w * 0.16f, h * 0.16f), Size(w * 0.68f, h * 0.48f), CornerRadius(w * 0.04f), style = tbmIconStroke(strokeWidthPx))
        drawLine(color, Offset(w * 0.5f, h * 0.64f), Offset(w * 0.5f, h * 0.76f), strokeWidthPx, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.32f, h * 0.84f), Offset(w * 0.68f, h * 0.84f), strokeWidthPx, cap = StrokeCap.Round)
    }

    val Keyboard = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawRoundRect(color, Offset(w * 0.1f, h * 0.3f), Size(w * 0.8f, h * 0.4f), CornerRadius(w * 0.05f), style = tbmIconStroke(strokeWidthPx))
        val keyY = listOf(0.42f, 0.56f)
        keyY.forEach { y ->
            listOf(0.22f, 0.36f, 0.5f, 0.64f, 0.78f).forEach { x ->
                drawCircle(color, w * 0.02f, Offset(w * x, h * y))
            }
        }
    }

    val Printer = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawRoundRect(color, Offset(w * 0.16f, h * 0.36f), Size(w * 0.68f, h * 0.32f), CornerRadius(w * 0.04f), style = tbmIconStroke(strokeWidthPx))
        drawRoundRect(color, Offset(w * 0.3f, h * 0.16f), Size(w * 0.4f, h * 0.22f), CornerRadius(w * 0.02f), style = tbmIconStroke(strokeWidthPx * 0.8f))
        drawRoundRect(color, Offset(w * 0.3f, h * 0.64f), Size(w * 0.4f, h * 0.22f), CornerRadius(w * 0.02f), style = tbmIconStroke(strokeWidthPx * 0.8f))
    }
}
