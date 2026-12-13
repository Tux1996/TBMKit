package com.techbymoe.tbmkit.icons.category

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Fill
import com.techbymoe.tbmkit.icons.TBMIconDrawer
import com.techbymoe.tbmkit.icons.tbmIconStroke

/** Development-category icons: code brackets, terminal, bug, git branch. */
object TBMDevelopmentIcons {
    val Code = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val left = Path().apply {
            moveTo(w * 0.38f, h * 0.24f)
            lineTo(w * 0.14f, h * 0.5f)
            lineTo(w * 0.38f, h * 0.76f)
        }
        val right = Path().apply {
            moveTo(w * 0.62f, h * 0.24f)
            lineTo(w * 0.86f, h * 0.5f)
            lineTo(w * 0.62f, h * 0.76f)
        }
        drawPath(left, color = color, style = tbmIconStroke(strokeWidthPx))
        drawPath(right, color = color, style = tbmIconStroke(strokeWidthPx))
    }

    val Terminal = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawRoundRect(color, Offset(w * 0.12f, h * 0.2f), Size(w * 0.76f, h * 0.6f), CornerRadius(w * 0.06f), style = tbmIconStroke(strokeWidthPx))
        val chevron = Path().apply {
            moveTo(w * 0.26f, h * 0.38f)
            lineTo(w * 0.4f, h * 0.5f)
            lineTo(w * 0.26f, h * 0.62f)
        }
        drawPath(chevron, color = color, style = tbmIconStroke(strokeWidthPx * 0.8f))
        drawLine(color, Offset(w * 0.46f, h * 0.62f), Offset(w * 0.64f, h * 0.62f), strokeWidthPx * 0.8f, cap = StrokeCap.Round)
    }

    val Bug = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawOval(color, Offset(w * 0.3f, h * 0.32f), Size(w * 0.4f, h * 0.5f), style = tbmIconStroke(strokeWidthPx))
        drawLine(color, Offset(w * 0.4f, h * 0.2f), Offset(w * 0.34f, h * 0.1f), strokeWidthPx * 0.7f, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.6f, h * 0.2f), Offset(w * 0.66f, h * 0.1f), strokeWidthPx * 0.7f, cap = StrokeCap.Round)
        listOf(0.4f, 0.55f, 0.7f).forEach { y ->
            drawLine(color, Offset(w * 0.3f, h * y), Offset(w * 0.14f, h * y), strokeWidthPx * 0.6f, cap = StrokeCap.Round)
            drawLine(color, Offset(w * 0.7f, h * y), Offset(w * 0.86f, h * y), strokeWidthPx * 0.6f, cap = StrokeCap.Round)
        }
    }

    val GitBranch = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawCircle(color, w * 0.08f, Offset(w * 0.3f, h * 0.2f), style = Fill)
        drawCircle(color, w * 0.08f, Offset(w * 0.3f, h * 0.8f), style = Fill)
        drawCircle(color, w * 0.08f, Offset(w * 0.72f, h * 0.4f), style = Fill)
        drawLine(color, Offset(w * 0.3f, h * 0.28f), Offset(w * 0.3f, h * 0.72f), strokeWidthPx * 0.8f, cap = StrokeCap.Round)
        val curve = Path().apply {
            moveTo(w * 0.3f, h * 0.5f)
            cubicTo(w * 0.3f, h * 0.4f, w * 0.5f, h * 0.4f, w * 0.72f, h * 0.4f)
        }
        drawPath(curve, color = color, style = tbmIconStroke(strokeWidthPx * 0.8f))
    }
}
