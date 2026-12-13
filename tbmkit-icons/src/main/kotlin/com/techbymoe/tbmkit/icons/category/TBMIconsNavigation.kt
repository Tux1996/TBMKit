package com.techbymoe.tbmkit.icons.category

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Fill
import com.techbymoe.tbmkit.icons.TBMIconDrawer
import com.techbymoe.tbmkit.icons.tbmIconStroke

/** Navigation-category icons: chevrons, arrows, menu, search, home, close. */
object TBMNavigationIcons {
    val ChevronRight = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(w * 0.38f, h * 0.22f)
            lineTo(w * 0.68f, h * 0.5f)
            lineTo(w * 0.38f, h * 0.78f)
        }
        drawPath(path, color = color, style = tbmIconStroke(strokeWidthPx))
    }

    val ChevronLeft = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(w * 0.62f, h * 0.22f)
            lineTo(w * 0.32f, h * 0.5f)
            lineTo(w * 0.62f, h * 0.78f)
        }
        drawPath(path, color = color, style = tbmIconStroke(strokeWidthPx))
    }

    val ChevronUp = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(w * 0.22f, h * 0.62f)
            lineTo(w * 0.5f, h * 0.32f)
            lineTo(w * 0.78f, h * 0.62f)
        }
        drawPath(path, color = color, style = tbmIconStroke(strokeWidthPx))
    }

    val ChevronDown = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(w * 0.22f, h * 0.38f)
            lineTo(w * 0.5f, h * 0.68f)
            lineTo(w * 0.78f, h * 0.38f)
        }
        drawPath(path, color = color, style = tbmIconStroke(strokeWidthPx))
    }

    val ArrowRight = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawLine(color, Offset(w * 0.18f, h * 0.5f), Offset(w * 0.78f, h * 0.5f), strokeWidthPx, cap = androidx.compose.ui.graphics.StrokeCap.Round)
        val head = Path().apply {
            moveTo(w * 0.52f, h * 0.26f)
            lineTo(w * 0.80f, h * 0.5f)
            lineTo(w * 0.52f, h * 0.74f)
        }
        drawPath(head, color = color, style = tbmIconStroke(strokeWidthPx))
    }

    val ArrowLeft = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawLine(color, Offset(w * 0.22f, h * 0.5f), Offset(w * 0.82f, h * 0.5f), strokeWidthPx, cap = androidx.compose.ui.graphics.StrokeCap.Round)
        val head = Path().apply {
            moveTo(w * 0.48f, h * 0.26f)
            lineTo(w * 0.20f, h * 0.5f)
            lineTo(w * 0.48f, h * 0.74f)
        }
        drawPath(head, color = color, style = tbmIconStroke(strokeWidthPx))
    }

    val Menu = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        listOf(0.28f, 0.5f, 0.72f).forEach { y ->
            drawLine(color, Offset(w * 0.18f, h * y), Offset(w * 0.82f, h * y), strokeWidthPx, cap = androidx.compose.ui.graphics.StrokeCap.Round)
        }
    }

    val Close = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawLine(color, Offset(w * 0.26f, h * 0.26f), Offset(w * 0.74f, h * 0.74f), strokeWidthPx, cap = androidx.compose.ui.graphics.StrokeCap.Round)
        drawLine(color, Offset(w * 0.74f, h * 0.26f), Offset(w * 0.26f, h * 0.74f), strokeWidthPx, cap = androidx.compose.ui.graphics.StrokeCap.Round)
    }

    val Search = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val center = Offset(w * 0.42f, h * 0.42f)
        val radius = w * 0.22f
        drawCircle(color, radius, center, style = tbmIconStroke(strokeWidthPx))
        val angle = Math.toRadians(45.0)
        val start = Offset(center.x + radius * kotlin.math.cos(angle).toFloat(), center.y + radius * kotlin.math.sin(angle).toFloat())
        drawLine(color, start, Offset(w * 0.82f, h * 0.82f), strokeWidthPx, cap = androidx.compose.ui.graphics.StrokeCap.Round)
    }

    val Home = TBMIconDrawer { color, strokeWidthPx, filled ->
        val w = size.width; val h = size.height
        val roof = Path().apply {
            moveTo(w * 0.5f, h * 0.18f)
            lineTo(w * 0.86f, h * 0.46f)
            lineTo(w * 0.14f, h * 0.46f)
            close()
        }
        val body = Path().apply {
            moveTo(w * 0.24f, h * 0.44f)
            lineTo(w * 0.24f, h * 0.84f)
            lineTo(w * 0.76f, h * 0.84f)
            lineTo(w * 0.76f, h * 0.44f)
        }
        if (filled) {
            drawPath(roof, color = color, style = Fill)
            drawPath(body, color = color, style = Fill)
        } else {
            drawPath(roof, color = color, style = tbmIconStroke(strokeWidthPx))
            drawPath(body, color = color, style = tbmIconStroke(strokeWidthPx))
        }
    }
}
