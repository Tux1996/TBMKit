package com.techbymoe.tbmkit.icons.category

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Fill
import com.techbymoe.tbmkit.icons.TBMIconDrawer
import com.techbymoe.tbmkit.icons.tbmIconStroke

/** Media-category icons: play, pause, stop, skip, volume, camera, image, music. */
object TBMMediaIcons {
    val Play = TBMIconDrawer { color, _, _ ->
        val w = size.width; val h = size.height
        val tri = Path().apply {
            moveTo(w * 0.3f, h * 0.2f)
            lineTo(w * 0.8f, h * 0.5f)
            lineTo(w * 0.3f, h * 0.8f)
            close()
        }
        drawPath(tri, color = color, style = Fill)
    }

    val Pause = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawLine(color, Offset(w * 0.36f, h * 0.2f), Offset(w * 0.36f, h * 0.8f), strokeWidthPx * 1.6f, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.64f, h * 0.2f), Offset(w * 0.64f, h * 0.8f), strokeWidthPx * 1.6f, cap = StrokeCap.Round)
    }

    val Stop = TBMIconDrawer { color, _, _ ->
        val w = size.width; val h = size.height
        drawRoundRect(color, Offset(w * 0.24f, h * 0.24f), Size(w * 0.52f, h * 0.52f), CornerRadius(w * 0.06f), style = Fill)
    }

    val SkipForward = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val tri = Path().apply {
            moveTo(w * 0.22f, h * 0.22f)
            lineTo(w * 0.62f, h * 0.5f)
            lineTo(w * 0.22f, h * 0.78f)
            close()
        }
        drawPath(tri, color = color, style = Fill)
        drawLine(color, Offset(w * 0.74f, h * 0.22f), Offset(w * 0.74f, h * 0.78f), strokeWidthPx, cap = StrokeCap.Round)
    }

    val SkipBackward = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val tri = Path().apply {
            moveTo(w * 0.78f, h * 0.22f)
            lineTo(w * 0.38f, h * 0.5f)
            lineTo(w * 0.78f, h * 0.78f)
            close()
        }
        drawPath(tri, color = color, style = Fill)
        drawLine(color, Offset(w * 0.26f, h * 0.22f), Offset(w * 0.26f, h * 0.78f), strokeWidthPx, cap = StrokeCap.Round)
    }

    val Volume = TBMIconDrawer { color, strokeWidthPx, filled ->
        val w = size.width; val h = size.height
        val body = Path().apply {
            moveTo(w * 0.18f, h * 0.4f)
            lineTo(w * 0.34f, h * 0.4f)
            lineTo(w * 0.52f, h * 0.24f)
            lineTo(w * 0.52f, h * 0.76f)
            lineTo(w * 0.34f, h * 0.6f)
            lineTo(w * 0.18f, h * 0.6f)
            close()
        }
        drawPath(body, color = color, style = if (filled) Fill else tbmIconStroke(strokeWidthPx))
        drawArc(color, -40f, 80f, false, Offset(w * 0.56f, h * 0.3f), Size(w * 0.26f, h * 0.4f), style = tbmIconStroke(strokeWidthPx))
    }

    val Camera = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawRoundRect(color, Offset(w * 0.12f, h * 0.3f), Size(w * 0.76f, h * 0.48f), CornerRadius(w * 0.06f), style = tbmIconStroke(strokeWidthPx))
        val bump = Path().apply {
            moveTo(w * 0.38f, h * 0.3f)
            lineTo(w * 0.44f, h * 0.2f)
            lineTo(w * 0.56f, h * 0.2f)
            lineTo(w * 0.62f, h * 0.3f)
        }
        drawPath(bump, color = color, style = tbmIconStroke(strokeWidthPx))
        drawCircle(color, w * 0.14f, Offset(w * 0.5f, h * 0.54f), style = tbmIconStroke(strokeWidthPx))
    }

    val Image = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawRoundRect(color, Offset(w * 0.14f, h * 0.2f), Size(w * 0.72f, h * 0.6f), CornerRadius(w * 0.06f), style = tbmIconStroke(strokeWidthPx))
        drawCircle(color, w * 0.07f, Offset(w * 0.32f, h * 0.4f), style = Fill)
        val mountains = Path().apply {
            moveTo(w * 0.2f, h * 0.72f)
            lineTo(w * 0.4f, h * 0.5f)
            lineTo(w * 0.56f, h * 0.64f)
            lineTo(w * 0.68f, h * 0.48f)
            lineTo(w * 0.82f, h * 0.72f)
            close()
        }
        drawPath(mountains, color = color, style = Fill)
    }

    val Music = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawLine(color, Offset(w * 0.4f, h * 0.2f), Offset(w * 0.4f, h * 0.68f), strokeWidthPx, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.4f, h * 0.2f), Offset(w * 0.74f, h * 0.28f), strokeWidthPx, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.74f, h * 0.28f), Offset(w * 0.74f, h * 0.56f), strokeWidthPx, cap = StrokeCap.Round)
        drawCircle(color, w * 0.1f, Offset(w * 0.3f, h * 0.7f), style = Fill)
        drawCircle(color, w * 0.1f, Offset(w * 0.64f, h * 0.58f), style = Fill)
    }
}
