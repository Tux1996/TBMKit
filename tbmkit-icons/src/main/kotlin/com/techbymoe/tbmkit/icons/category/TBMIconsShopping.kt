package com.techbymoe.tbmkit.icons.category

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Fill
import com.techbymoe.tbmkit.icons.TBMIconDrawer
import com.techbymoe.tbmkit.icons.tbmIconStroke

/** Shopping-category icons: cart, bag, tag, gift. */
object TBMShoppingIcons {
    val Cart = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(w * 0.14f, h * 0.2f)
            lineTo(w * 0.26f, h * 0.2f)
            lineTo(w * 0.36f, h * 0.62f)
            lineTo(w * 0.78f, h * 0.62f)
            lineTo(w * 0.86f, h * 0.32f)
            lineTo(w * 0.3f, h * 0.32f)
        }
        drawPath(path, color = color, style = tbmIconStroke(strokeWidthPx))
        drawCircle(color, w * 0.05f, Offset(w * 0.42f, h * 0.76f), style = Fill)
        drawCircle(color, w * 0.05f, Offset(w * 0.72f, h * 0.76f), style = Fill)
    }

    val Bag = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(w * 0.22f, h * 0.32f)
            lineTo(w * 0.78f, h * 0.32f)
            lineTo(w * 0.84f, h * 0.84f)
            lineTo(w * 0.16f, h * 0.84f)
            close()
        }
        drawPath(path, color = color, style = tbmIconStroke(strokeWidthPx))
        drawArc(color, 180f, 180f, false, Offset(w * 0.34f, h * 0.14f), Size(w * 0.32f, h * 0.32f), style = tbmIconStroke(strokeWidthPx))
    }

    val Tag = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val path = Path().apply {
            moveTo(w * 0.18f, h * 0.18f)
            lineTo(w * 0.52f, h * 0.18f)
            lineTo(w * 0.84f, h * 0.5f)
            lineTo(w * 0.5f, h * 0.84f)
            lineTo(w * 0.18f, h * 0.52f)
            close()
        }
        drawPath(path, color = color, style = tbmIconStroke(strokeWidthPx))
        drawCircle(color, w * 0.05f, Offset(w * 0.32f, h * 0.32f), style = Fill)
    }

    val Gift = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawRoundRect(color, Offset(w * 0.18f, h * 0.4f), Size(w * 0.64f, h * 0.46f), CornerRadius(w * 0.04f), style = tbmIconStroke(strokeWidthPx))
        drawLine(color, Offset(w * 0.5f, h * 0.4f), Offset(w * 0.5f, h * 0.86f), strokeWidthPx, cap = StrokeCap.Round)
        drawLine(color, Offset(w * 0.18f, h * 0.56f), Offset(w * 0.82f, h * 0.56f), strokeWidthPx, cap = StrokeCap.Round)
        drawArc(color, 180f, 180f, false, Offset(w * 0.28f, h * 0.2f), Size(w * 0.2f, h * 0.2f), style = tbmIconStroke(strokeWidthPx * 0.8f))
        drawArc(color, 0f, 180f, false, Offset(w * 0.52f, h * 0.2f), Size(w * 0.2f, h * 0.2f), style = tbmIconStroke(strokeWidthPx * 0.8f))
    }
}
