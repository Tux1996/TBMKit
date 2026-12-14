package com.techbymoe.tbmkit.controls.button

import androidx.compose.ui.graphics.Color
import com.techbymoe.tbmkit.core.colors.TBMColorScheme

/** The resolved background/content colors one [TBMButtonStyle] renders with. */
data class TBMButtonVisuals(
    val background: Color,
    val content: Color,
)

/**
 * Resolves [style] against the live [colors] scheme. [TBMButtonStyle.Glass] and
 * [TBMButtonStyle.GlassProminent] approximate iOS 26's Liquid Glass with a
 * translucent tint rather than a real backdrop blur/refraction — the
 * sampling engine for that is Phase 6 (`tbmkit-effects`); see
 * docs/limitations.md.
 */
fun tbmButtonVisuals(style: TBMButtonStyle, colors: TBMColorScheme): TBMButtonVisuals = when (style) {
    TBMButtonStyle.Automatic, TBMButtonStyle.Bordered ->
        TBMButtonVisuals(background = colors.systemFill, content = colors.accent)

    TBMButtonStyle.Plain, TBMButtonStyle.Borderless ->
        TBMButtonVisuals(background = Color.Transparent, content = colors.accent)

    TBMButtonStyle.BorderedProminent ->
        TBMButtonVisuals(background = colors.accent, content = Color.White)

    TBMButtonStyle.Tinted ->
        TBMButtonVisuals(background = colors.accent.copy(alpha = 0.15f), content = colors.accent)

    TBMButtonStyle.Destructive ->
        TBMButtonVisuals(background = colors.systemRed.copy(alpha = 0.15f), content = colors.systemRed)

    TBMButtonStyle.Glass ->
        TBMButtonVisuals(
            background = (if (colors.isDark) Color.White else Color.Black).copy(alpha = 0.10f),
            content = colors.label,
        )

    TBMButtonStyle.GlassProminent ->
        TBMButtonVisuals(background = colors.accent.copy(alpha = 0.55f), content = Color.White)
}
