package com.techbymoe.tbmkit.presentation.alert

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** How an [TBMAlertAction] renders — SwiftUI's `ButtonRole`. */
enum class TBMAlertActionStyle { Default, Cancel, Destructive }

/** One button of a [com.techbymoe.tbmkit.presentation.alert.TBMAlert]/`TBMActionSheet` — SwiftUI's `Alert.Button`. */
data class TBMAlertAction(
    val label: String,
    val style: TBMAlertActionStyle = TBMAlertActionStyle.Default,
    val onClick: () -> Unit,
)

/** The shared row/column button both [TBMAlert] and `TBMActionSheet` render one [TBMAlertAction] as. */
@Composable
internal fun TBMAlertActionButton(action: TBMAlertAction, modifier: Modifier = Modifier) {
    val colors = TBMTheme.colors
    Box(
        modifier = modifier.tbmPressable(contentDescription = action.label, onClick = action.onClick),
        contentAlignment = Alignment.Center,
    ) {
        TBMText(
            text = action.label,
            style = if (action.style == TBMAlertActionStyle.Cancel) {
                TBMTheme.typography.body.copy(fontWeight = FontWeight.SemiBold)
            } else {
                TBMTheme.typography.body
            },
            color = if (action.style == TBMAlertActionStyle.Destructive) colors.systemRed else colors.accent,
        )
    }
}
