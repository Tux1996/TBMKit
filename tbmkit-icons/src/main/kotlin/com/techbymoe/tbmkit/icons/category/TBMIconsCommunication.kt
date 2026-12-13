package com.techbymoe.tbmkit.icons.category

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Fill
import com.techbymoe.tbmkit.icons.TBMIconDrawer
import com.techbymoe.tbmkit.icons.tbmIconStroke

/** Communication-category icons: mail, message, phone, video, share, bell. */
object TBMCommunicationIcons {
    val Mail = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawRoundRect(color, Offset(w * 0.12f, h * 0.24f), Size(w * 0.76f, h * 0.52f), CornerRadius(w * 0.05f), style = tbmIconStroke(strokeWidthPx))
        val flap = Path().apply {
            moveTo(w * 0.14f, h * 0.28f)
            lineTo(w * 0.5f, h * 0.56f)
            lineTo(w * 0.86f, h * 0.28f)
        }
        drawPath(flap, color = color, style = tbmIconStroke(strokeWidthPx))
    }

    val MessageBubble = TBMIconDrawer { color, strokeWidthPx, filled ->
        val w = size.width; val h = size.height
        val bubble = Path().apply {
            addRoundRect(androidx.compose.ui.geometry.RoundRect(w * 0.12f, h * 0.18f, w * 0.88f, h * 0.66f, CornerRadius(w * 0.14f)))
            moveTo(w * 0.3f, h * 0.64f)
            lineTo(w * 0.24f, h * 0.84f)
            lineTo(w * 0.46f, h * 0.64f)
            close()
        }
        drawPath(bubble, color = color, style = if (filled) Fill else tbmIconStroke(strokeWidthPx))
    }

    val Phone = TBMIconDrawer { color, strokeWidthPx, filled ->
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(w * 0.26f, h * 0.16f)
            cubicTo(w * 0.18f, h * 0.2f, w * 0.16f, h * 0.3f, w * 0.22f, h * 0.42f)
            cubicTo(w * 0.32f, h * 0.62f, w * 0.42f, h * 0.72f, w * 0.6f, h * 0.8f)
            cubicTo(w * 0.72f, h * 0.86f, w * 0.82f, h * 0.84f, w * 0.86f, h * 0.76f)
            lineTo(w * 0.78f, h * 0.62f)
            cubicTo(w * 0.74f, h * 0.68f, w * 0.68f, h * 0.68f, w * 0.6f, h * 0.6f)
            cubicTo(w * 0.52f, h * 0.52f, w * 0.52f, h * 0.46f, w * 0.58f, h * 0.42f)
            lineTo(w * 0.44f, h * 0.24f)
            cubicTo(w * 0.38f, h * 0.18f, w * 0.32f, h * 0.14f, w * 0.26f, h * 0.16f)
            close()
        }
        drawPath(path, color = color, style = if (filled) Fill else tbmIconStroke(strokeWidthPx))
    }

    val Video = TBMIconDrawer { color, strokeWidthPx, filled ->
        val w = size.width; val h = size.height
        drawRoundRect(color, Offset(w * 0.12f, h * 0.3f), Size(w * 0.48f, h * 0.4f), CornerRadius(w * 0.05f), style = if (filled) Fill else tbmIconStroke(strokeWidthPx))
        val tri = Path().apply {
            moveTo(w * 0.64f, h * 0.38f)
            lineTo(w * 0.88f, h * 0.28f)
            lineTo(w * 0.88f, h * 0.72f)
            lineTo(w * 0.64f, h * 0.62f)
            close()
        }
        drawPath(tri, color = color, style = if (filled) Fill else tbmIconStroke(strokeWidthPx))
    }

    val Share = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val top = Offset(w * 0.5f, h * 0.16f)
        drawCircle(color, w * 0.08f, top, style = Fill)
        drawCircle(color, w * 0.08f, Offset(w * 0.2f, h * 0.68f), style = Fill)
        drawCircle(color, w * 0.08f, Offset(w * 0.8f, h * 0.68f), style = Fill)
        drawLine(color, top, Offset(w * 0.2f, h * 0.68f), strokeWidthPx * 0.8f, cap = StrokeCap.Round)
        drawLine(color, top, Offset(w * 0.8f, h * 0.68f), strokeWidthPx * 0.8f, cap = StrokeCap.Round)
    }

    val Bell = TBMIconDrawer { color, strokeWidthPx, filled ->
        val w = size.width; val h = size.height
        val body = Path().apply {
            moveTo(w * 0.28f, h * 0.62f)
            cubicTo(w * 0.28f, h * 0.36f, w * 0.36f, h * 0.2f, w * 0.5f, h * 0.2f)
            cubicTo(w * 0.64f, h * 0.2f, w * 0.72f, h * 0.36f, w * 0.72f, h * 0.62f)
            lineTo(w * 0.82f, h * 0.74f)
            lineTo(w * 0.18f, h * 0.74f)
            close()
        }
        drawPath(body, color = color, style = if (filled) Fill else tbmIconStroke(strokeWidthPx))
        drawArc(color, 20f, 140f, false, Offset(w * 0.38f, h * 0.78f), Size(w * 0.24f, h * 0.14f), style = tbmIconStroke(strokeWidthPx))
    }

    val People = TBMIconDrawer { color, strokeWidthPx, filled ->
        val w = size.width; val h = size.height
        val style = if (filled) Fill else tbmIconStroke(strokeWidthPx)
        drawCircle(color, w * 0.14f, Offset(w * 0.34f, h * 0.36f), style = style)
        drawArc(color, 180f, 180f, false, Offset(w * 0.1f, h * 0.56f), Size(w * 0.48f, h * 0.3f), style = style)
        drawCircle(color, w * 0.14f, Offset(w * 0.68f, h * 0.3f), style = style)
        drawArc(color, 180f, 180f, false, Offset(w * 0.46f, h * 0.48f), Size(w * 0.44f, h * 0.28f), style = style)
    }
}
