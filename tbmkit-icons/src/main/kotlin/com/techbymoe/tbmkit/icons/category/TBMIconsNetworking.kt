package com.techbymoe.tbmkit.icons.category

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.rotate
import com.techbymoe.tbmkit.icons.TBMIconDrawer
import com.techbymoe.tbmkit.icons.tbmIconStroke

/** Networking-category icons: wifi, globe, link, cloud up/down. */
object TBMNetworkingIcons {
    val Wifi = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val center = Offset(w * 0.5f, h * 0.72f)
        drawArc(color, 215f, 110f, false, Offset(w * 0.14f, h * 0.18f), Size(w * 0.72f, h * 0.72f), style = tbmIconStroke(strokeWidthPx))
        drawArc(color, 215f, 110f, false, Offset(w * 0.26f, h * 0.32f), Size(w * 0.48f, h * 0.48f), style = tbmIconStroke(strokeWidthPx))
        drawCircle(color, w * 0.05f, center, style = Fill)
    }

    val Globe = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        val center = Offset(w * 0.5f, h * 0.5f)
        val radius = w * 0.34f
        drawCircle(color, radius, center, style = tbmIconStroke(strokeWidthPx))
        drawLine(color, Offset(center.x - radius, center.y), Offset(center.x + radius, center.y), strokeWidthPx * 0.8f)
        drawOval(color, Offset(center.x - radius * 0.46f, center.y - radius), Size(radius * 0.92f, radius * 2f), style = tbmIconStroke(strokeWidthPx * 0.8f))
    }

    val Link = TBMIconDrawer { color, strokeWidthPx, _ ->
        val w = size.width; val h = size.height
        drawRoundedRectRotatedLink(color, strokeWidthPx, w, h, this)
    }

    val CloudUpload = TBMIconDrawer { color, strokeWidthPx, _ ->
        drawCloudBase(color, strokeWidthPx, this)
        val w = size.width; val h = size.height
        drawLine(color, Offset(w * 0.5f, h * 0.76f), Offset(w * 0.5f, h * 0.5f), strokeWidthPx, cap = StrokeCap.Round)
        val arrow = Path().apply {
            moveTo(w * 0.38f, h * 0.6f)
            lineTo(w * 0.5f, h * 0.46f)
            lineTo(w * 0.62f, h * 0.6f)
        }
        drawPath(arrow, color = color, style = tbmIconStroke(strokeWidthPx))
    }

    val CloudDownload = TBMIconDrawer { color, strokeWidthPx, _ ->
        drawCloudBase(color, strokeWidthPx, this)
        val w = size.width; val h = size.height
        drawLine(color, Offset(w * 0.5f, h * 0.48f), Offset(w * 0.5f, h * 0.76f), strokeWidthPx, cap = StrokeCap.Round)
        val arrow = Path().apply {
            moveTo(w * 0.38f, h * 0.64f)
            lineTo(w * 0.5f, h * 0.78f)
            lineTo(w * 0.62f, h * 0.64f)
        }
        drawPath(arrow, color = color, style = tbmIconStroke(strokeWidthPx))
    }
}

private fun drawCloudBase(color: androidx.compose.ui.graphics.Color, strokeWidthPx: Float, scope: androidx.compose.ui.graphics.drawscope.DrawScope) = with(scope) {
    val w = size.width; val h = size.height
    // One continuous outline tracing the cloud's silhouette, not three
    // separately-stroked overlapping circles — stroking those left every
    // internal intersection line visible too, turning the glyph into an
    // illegible tangle instead of a clean cloud shape. Caught by actually
    // rendering it, not by this compiling (see TASKS.md).
    val path = Path().apply {
        moveTo(w * 0.30f, h * 0.58f)
        cubicTo(w * 0.16f, h * 0.58f, w * 0.14f, h * 0.40f, w * 0.27f, h * 0.36f)
        cubicTo(w * 0.27f, h * 0.22f, w * 0.47f, h * 0.18f, w * 0.53f, h * 0.30f)
        cubicTo(w * 0.62f, h * 0.20f, w * 0.80f, h * 0.26f, w * 0.78f, h * 0.40f)
        cubicTo(w * 0.90f, h * 0.42f, w * 0.88f, h * 0.58f, w * 0.76f, h * 0.58f)
        close()
    }
    drawPath(path, color = color, style = tbmIconStroke(strokeWidthPx))
}

private fun drawRoundedRectRotatedLink(color: androidx.compose.ui.graphics.Color, strokeWidthPx: Float, w: Float, h: Float, scope: androidx.compose.ui.graphics.drawscope.DrawScope) = with(scope) {
    rotate(degrees = -45f) {
        drawRoundRect(
            color = color,
            topLeft = Offset(w * 0.18f, h * 0.42f),
            size = Size(w * 0.3f, h * 0.16f),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(h * 0.08f),
            style = tbmIconStroke(strokeWidthPx),
        )
        drawRoundRect(
            color = color,
            topLeft = Offset(w * 0.52f, h * 0.42f),
            size = Size(w * 0.3f, h * 0.16f),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(h * 0.08f),
            style = tbmIconStroke(strokeWidthPx),
        )
        drawLine(color, Offset(w * 0.46f, h * 0.5f), Offset(w * 0.54f, h * 0.5f), strokeWidthPx)
    }
}
