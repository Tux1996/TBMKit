package com.techbymoe.tbmkit.containers.card

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** An elevated, rounded content card — the surface behind most of the showcase's own sections. */
@Composable
fun TBMCard(
    modifier: Modifier = Modifier,
    shape: Shape = TBMTheme.shapes.large,
    backgroundColor: Color = TBMTheme.colors.secondaryGroupedBackground,
    elevation: Dp = 2.dp,
    contentPadding: PaddingValues = PaddingValues(TBMTheme.spacing.lg),
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier
            .shadow(elevation = elevation, shape = shape, clip = false)
            .clip(shape)
            .background(backgroundColor)
            .padding(contentPadding),
        content = content,
    )
}
