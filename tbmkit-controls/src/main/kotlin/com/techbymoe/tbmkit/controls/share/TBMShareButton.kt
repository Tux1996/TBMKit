package com.techbymoe.tbmkit.controls.share

import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.techbymoe.tbmkit.core.TBMControlSize
import com.techbymoe.tbmkit.controls.button.TBMButton
import com.techbymoe.tbmkit.controls.button.TBMButtonStyle

/**
 * SwiftUI's `ShareLink` — launches Android's real system share sheet
 * (`ACTION_SEND` via `Intent.createChooser`) with [content], not a stub
 * callback standing in for it.
 */
@Composable
fun TBMShareButton(
    content: String,
    modifier: Modifier = Modifier,
    label: String = "Share",
    style: TBMButtonStyle = TBMButtonStyle.Bordered,
    size: TBMControlSize = TBMControlSize.Regular,
    enabled: Boolean = true,
) {
    val context = LocalContext.current
    TBMButton(
        text = label,
        modifier = modifier,
        style = style,
        size = size,
        enabled = enabled,
        onClick = {
            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, content)
            }
            context.startActivity(Intent.createChooser(sendIntent, null))
        },
    )
}
