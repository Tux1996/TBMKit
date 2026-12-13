package com.techbymoe.tbmkit.icons.category

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Fill
import com.techbymoe.tbmkit.icons.TBMIconDrawer
import com.techbymoe.tbmkit.icons.tbmIconStroke

/** Productivity-category icons: calendar, clock, check circle, list, pencil, star. */
object TBMProductivityIcons {
    val Calendar = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawRoundRect(color, Offset(w * 0.14f, h * 0.22f), Size(w * 0.72f, h * 0.62f), CornerRadius(w * 0.06f), style = tbmIconStroke(strokeWidthPx))
        drawLine(color, Offset(w * 0.14f, h * 0.38f), Offset(w * 0.86f, h * 0.38f), strokeWidthPx)
        drawLine(color, Offset(w * 0.32f, h * 0.14f), Offset(w * 0.32f, h * 0.28f), strokeWidthPx, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.68f, h * 0.14f), Offset(w * 0.68f, h * 0.28f), strokeWidthPx, cap = StrokeCap.Round)
    }

    val Clock = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val center = Offset(w * 0.5f, h * 0.5f)
        drawCircle(color, w * 0.34f, center, style = tbmIconStroke(strokeWidthPx))
        drawLine(color, center, Offset(w * 0.5f, h * 0.3f), strokeWidthPx * 0.8f, cap = StrokeCap.Round)
        drawLine(color, center, Offset(w * 0.64f, h * 0.56f), strokeWidthPx * 0.8f, cap = StrokeCap.Round)
    }

    val CheckCircle = TBMIconDrawer { color, strokeWidthPx, filled ->
        val w = size.width; val h = size.height
        drawCircle(color, w * 0.34f, Offset(w * 0.5f, h * 0.5f), style = if (filled) Fill else tbmIconStroke(strokeWidthPx))
        val check = Path().apply {
            moveTo(w * 0.34f, h * 0.5f)
            lineTo(w * 0.46f, h * 0.62f)
            lineTo(w * 0.68f, h * 0.38f)
        }
        drawPath(check, color = if (filled) androidx.compose.ui.graphics.Color.White else color, style = tbmIconStroke(strokeWidthPx))
    }

    val ListBullet = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        listOf(0.3f, 0.5f, 0.7f).forEach { y ->
            drawCircle(color, w * 0.03f, Offset(w * 0.18f, h * y), style = Fill)
            drawLine(color, Offset(w * 0.3f, h * y), Offset(w * 0.84f, h * y), strokeWidthPx * 0.8f, cap = StrokeCap.Round)
        }
    }

    val Pencil = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(w * 0.2f, h * 0.68f)
            lineTo(w * 0.58f, h * 0.3f)
            lineTo(w * 0.7f, h * 0.42f)
            lineTo(w * 0.32f, h * 0.8f)
            lineTo(w * 0.16f, h * 0.84f)
            close()
        }
        drawPath(path, color = color, style = tbmIconStroke(strokeWidthPx))
        drawLine(color, Offset(w * 0.64f, h * 0.24f), Offset(w * 0.76f, h * 0.36f), strokeWidthPx, cap = StrokeCap.Round)
    }

    val Star = TBMIconDrawer { color, strokeWidthPx, filled ->
        val w = size.width; val h = size.height
        val cx = w * 0.5f; val cy = h * 0.5f
        val outerR = w * 0.38f; val innerR = w * 0.16f
        val path = Path()
        for (i in 0 until 10) {
            val angle = Math.toRadians((i * 36 - 90).toDouble())
            val r = if (i % 2 == 0) outerR else innerR
            val x = cx + r * kotlin.math.cos(angle).toFloat()
            val y = cy + r * kotlin.math.sin(angle).toFloat()
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        path.close()
        drawPath(path, color = color, style = if (filled) Fill else tbmIconStroke(strokeWidthPx))
    }

    val Pin = TBMIconDrawer { color, strokeWidthPx, filled ->
        val w = size.width; val h = size.height
        val head = Path().apply {
            addRect(androidx.compose.ui.geometry.Rect(w * 0.3f, h * 0.14f, w * 0.7f, h * 0.2f))
            moveTo(w * 0.3f, h * 0.2f)
            lineTo(w * 0.7f, h * 0.2f)
            cubicTo(w * 0.72f, h * 0.4f, w * 0.64f, h * 0.48f, w * 0.56f, h * 0.5f)
            lineTo(w * 0.56f, h * 0.68f)
            lineTo(w * 0.44f, h * 0.68f)
            lineTo(w * 0.44f, h * 0.5f)
            cubicTo(w * 0.36f, h * 0.48f, w * 0.28f, h * 0.4f, w * 0.3f, h * 0.2f)
            close()
        }
        drawPath(head, color = color, style = if (filled) Fill else tbmIconStroke(strokeWidthPx))
        drawLine(color, Offset(w * 0.5f, h * 0.68f), Offset(w * 0.5f, h * 0.9f), strokeWidthPx, cap = StrokeCap.Round)
    }
}
