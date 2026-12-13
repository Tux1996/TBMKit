package com.techbymoe.tbmkit.icons.category

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Fill
import com.techbymoe.tbmkit.icons.TBMIconDrawer
import com.techbymoe.tbmkit.icons.tbmIconStroke

/** Security-category icons: shield, key, eye, eye-off. */
object TBMSecurityIcons {
    val Shield = TBMIconDrawer { color, strokeWidthPx, filled ->
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(w * 0.5f, h * 0.14f)
            lineTo(w * 0.82f, h * 0.26f)
            lineTo(w * 0.82f, h * 0.52f)
            cubicTo(w * 0.82f, h * 0.72f, w * 0.68f, h * 0.84f, w * 0.5f, h * 0.9f)
            cubicTo(w * 0.32f, h * 0.84f, w * 0.18f, h * 0.72f, w * 0.18f, h * 0.52f)
            lineTo(w * 0.18f, h * 0.26f)
            close()
        }
        drawPath(path, color = color, style = if (filled) Fill else tbmIconStroke(strokeWidthPx))
    }

    val Key = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawCircle(color, w * 0.16f, Offset(w * 0.3f, h * 0.3f), style = tbmIconStroke(strokeWidthPx))
        drawLine(color, Offset(w * 0.42f, h * 0.42f), Offset(w * 0.82f, h * 0.82f), strokeWidthPx, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.64f, h * 0.64f), Offset(w * 0.74f, h * 0.54f), strokeWidthPx * 0.8f, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.72f, h * 0.72f), Offset(w * 0.82f, h * 0.62f), strokeWidthPx * 0.8f, cap = StrokeCap.Round)
    }

    val Eye = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(w * 0.12f, h * 0.5f)
            cubicTo(w * 0.28f, h * 0.26f, w * 0.72f, h * 0.26f, w * 0.88f, h * 0.5f)
            cubicTo(w * 0.72f, h * 0.74f, w * 0.28f, h * 0.74f, w * 0.12f, h * 0.5f)
            close()
        }
        drawPath(path, color = color, style = tbmIconStroke(strokeWidthPx))
        drawCircle(color, w * 0.1f, Offset(w * 0.5f, h * 0.5f), style = tbmIconStroke(strokeWidthPx))
    }

    val EyeOff = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(w * 0.12f, h * 0.5f)
            cubicTo(w * 0.28f, h * 0.26f, w * 0.72f, h * 0.26f, w * 0.88f, h * 0.5f)
            cubicTo(w * 0.72f, h * 0.74f, w * 0.28f, h * 0.74f, w * 0.12f, h * 0.5f)
            close()
        }
        drawPath(path, color = color, style = tbmIconStroke(strokeWidthPx))
        drawLine(color, Offset(w * 0.18f, h * 0.2f), Offset(w * 0.82f, h * 0.8f), strokeWidthPx, cap = StrokeCap.Round)
    }
}
