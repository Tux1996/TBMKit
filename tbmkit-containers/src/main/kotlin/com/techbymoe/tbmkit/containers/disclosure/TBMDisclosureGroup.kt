package com.techbymoe.tbmkit.containers.disclosure

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import com.techbymoe.tbmkit.core.accessibility.LocalTBMReducedMotion
import com.techbymoe.tbmkit.core.modifiers.tbmPressable
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme
import androidx.compose.foundation.layout.Row

/** SwiftUI's `DisclosureGroup` — a tap-to-expand header with a rotating chevron, revealing [content] below it. */
@Composable
fun TBMDisclosureGroup(
    title: String,
    modifier: Modifier = Modifier,
    initiallyExpanded: Boolean = false,
    content: @Composable () -> Unit,
) {
    var expanded by remember { mutableStateOf(initiallyExpanded) }
    val reducedMotion = LocalTBMReducedMotion.current
    val rotation by animateFloatAsState(
        targetValue = if (expanded) 90f else 0f,
        animationSpec = if (reducedMotion) snap() else spring(),
        label = "tbmDisclosureChevron",
    )

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .tbmPressable(contentDescription = title, onClick = { expanded = !expanded })
                .padding(vertical = TBMTheme.spacing.sm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            TBMText(text = title, modifier = Modifier.weight(1f), style = TBMTheme.typography.body)
            TBMText(
                text = "›",
                modifier = Modifier.graphicsLayer { rotationZ = rotation },
                color = TBMTheme.colors.tertiaryLabel,
            )
        }
        AnimatedVisibility(visible = expanded) {
            Column(modifier = Modifier.padding(start = TBMTheme.spacing.lg)) { content() }
        }
    }
}
