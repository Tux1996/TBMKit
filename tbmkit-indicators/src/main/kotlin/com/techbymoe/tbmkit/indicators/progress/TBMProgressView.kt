package com.techbymoe.tbmkit.indicators.progress

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.techbymoe.tbmkit.core.text.TBMText
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** SwiftUI's `ProgressView` style switch — `.linear` (the default) or `.circular`. */
enum class TBMProgressViewStyle { Linear, Circular }

/**
 * SwiftUI's `ProgressView(value:total:) { label }` — picks [TBMLinearProgress]
 * or [TBMCircularProgress] by [style], with an optional [label] above a
 * linear track (matching SwiftUI's own layout) or beside a circular one.
 */
@Composable
fun TBMProgressView(
    progress: Float?,
    modifier: Modifier = Modifier,
    style: TBMProgressViewStyle = TBMProgressViewStyle.Linear,
    label: String? = null,
) {
    when (style) {
        TBMProgressViewStyle.Linear -> Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(TBMTheme.spacing.xs)) {
            if (label != null) TBMText(label, style = TBMTheme.typography.footnote)
            TBMLinearProgress(progress = progress)
        }
        TBMProgressViewStyle.Circular -> Row(
            modifier = modifier,
            horizontalArrangement = Arrangement.spacedBy(TBMTheme.spacing.sm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            TBMCircularProgress(progress = progress)
            if (label != null) TBMText(label, style = TBMTheme.typography.footnote)
        }
    }
}

/** UIKit's `UIActivityIndicatorView`-free modern equivalent — a named convenience over [TBMCircularProgress]'s indeterminate mode. */
@Composable
fun TBMSpinner(modifier: Modifier = Modifier) {
    TBMCircularProgress(progress = null, modifier = modifier)
}
