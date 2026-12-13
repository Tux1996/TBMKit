package com.techbymoe.tbmkit.icons.category

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Fill
import com.techbymoe.tbmkit.icons.TBMIconDrawer
import com.techbymoe.tbmkit.icons.tbmIconStroke

/** Files-category icons: folder, document, download, upload, trash, copy. */
object TBMFilesIcons {
    val Folder = TBMIconDrawer { color, strokeWidthPx, filled ->
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(w * 0.14f, h * 0.3f)
            lineTo(w * 0.4f, h * 0.3f)
            lineTo(w * 0.48f, h * 0.4f)
            lineTo(w * 0.86f, h * 0.4f)
            lineTo(w * 0.86f, h * 0.76f)
            lineTo(w * 0.14f, h * 0.76f)
            close()
        }
        drawPath(path, color = color, style = if (filled) Fill else tbmIconStroke(strokeWidthPx))
    }

    val Document = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(w * 0.26f, h * 0.14f)
            lineTo(w * 0.6f, h * 0.14f)
            lineTo(w * 0.74f, h * 0.28f)
            lineTo(w * 0.74f, h * 0.86f)
            lineTo(w * 0.26f, h * 0.86f)
            close()
        }
        drawPath(path, color = color, style = tbmIconStroke(strokeWidthPx))
        listOf(0.44f, 0.58f, 0.72f).forEach { y ->
            drawLine(color, Offset(w * 0.36f, h * y), Offset(w * 0.64f, h * y), strokeWidthPx * 0.8f, cap = StrokeCap.Round)
        }
    }

    val Download = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawLine(color, Offset(w * 0.5f, h * 0.16f), Offset(w * 0.5f, h * 0.6f), strokeWidthPx, cap = StrokeCap.Round)
        val arrow = Path().apply {
            moveTo(w * 0.3f, h * 0.42f)
            lineTo(w * 0.5f, h * 0.64f)
            lineTo(w * 0.7f, h * 0.42f)
        }
        drawPath(arrow, color = color, style = tbmIconStroke(strokeWidthPx))
        drawLine(color, Offset(w * 0.2f, h * 0.82f), Offset(w * 0.8f, h * 0.82f), strokeWidthPx, cap = StrokeCap.Round)
    }

    val Upload = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawLine(color, Offset(w * 0.5f, h * 0.2f), Offset(w * 0.5f, h * 0.64f), strokeWidthPx, cap = StrokeCap.Round)
        val arrow = Path().apply {
            moveTo(w * 0.3f, h * 0.42f)
            lineTo(w * 0.5f, h * 0.2f)
            lineTo(w * 0.7f, h * 0.42f)
        }
        drawPath(arrow, color = color, style = tbmIconStroke(strokeWidthPx))
        drawLine(color, Offset(w * 0.2f, h * 0.82f), Offset(w * 0.8f, h * 0.82f), strokeWidthPx, cap = StrokeCap.Round)
    }

    val Trash = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawLine(color, Offset(w * 0.22f, h * 0.3f), Offset(w * 0.78f, h * 0.3f), strokeWidthPx, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.4f, h * 0.3f), Offset(w * 0.42f, h * 0.2f), strokeWidthPx * 0.8f, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.6f, h * 0.3f), Offset(w * 0.58f, h * 0.2f), strokeWidthPx * 0.8f, cap = StrokeCap.Round)
        val body = Path().apply {
            moveTo(w * 0.28f, h * 0.34f)
            lineTo(w * 0.32f, h * 0.84f)
            lineTo(w * 0.68f, h * 0.84f)
            lineTo(w * 0.72f, h * 0.34f)
        }
        drawPath(body, color = color, style = tbmIconStroke(strokeWidthPx))
    }

    val Copy = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawRoundRect(color, Offset(w * 0.3f, h * 0.3f), Size(w * 0.5f, h * 0.5f), CornerRadius(w * 0.06f), style = tbmIconStroke(strokeWidthPx))
        val back = Path().apply {
            moveTo(w * 0.22f, h * 0.58f)
            lineTo(w * 0.22f, h * 0.2f)
            lineTo(w * 0.62f, h * 0.2f)
        }
        drawPath(back, color = color, style = tbmIconStroke(strokeWidthPx))
    }
}
