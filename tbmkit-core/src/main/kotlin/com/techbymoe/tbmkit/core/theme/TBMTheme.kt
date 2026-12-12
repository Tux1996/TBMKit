package com.techbymoe.tbmkit.core.theme

import android.provider.Settings
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.techbymoe.tbmkit.core.colors.LocalTBMColorScheme
import com.techbymoe.tbmkit.core.colors.TBMColor
import com.techbymoe.tbmkit.core.colors.TBMColorScheme
import com.techbymoe.tbmkit.core.colors.TBMDynamicColor
import com.techbymoe.tbmkit.core.colors.tbmColorScheme
import com.techbymoe.tbmkit.core.accessibility.LocalTBMBoldTextEnabled
import com.techbymoe.tbmkit.core.accessibility.LocalTBMReducedMotion
import com.techbymoe.tbmkit.core.accessibility.LocalTBMReducedTransparency
import com.techbymoe.tbmkit.core.shapes.LocalTBMShapes
import com.techbymoe.tbmkit.core.shapes.TBMShapes
import com.techbymoe.tbmkit.core.spacing.LocalTBMSpacing
import com.techbymoe.tbmkit.core.spacing.TBMSpacing
import com.techbymoe.tbmkit.core.typography.LocalTBMFontFamily
import com.techbymoe.tbmkit.core.typography.LocalTBMTypography
import com.techbymoe.tbmkit.core.typography.TBMInterFontFamily
import com.techbymoe.tbmkit.core.typography.TBMTypography
import com.techbymoe.tbmkit.core.typography.tbmTypography

/**
 * The root of every TBMKit screen, analogous to SwiftUI's environment
 * plus a design-system root: resolves [appearance] and [accentColor] into
 * a [TBMColorScheme], builds [TBMTypography] (honoring [boldTextEnabled]),
 * and provides all of it — plus [spacing], [shapes], [designStyle],
 * [hapticsEnabled] and [animationsEnabled] — down the composition via
 * `CompositionLocalProvider`. Components read these back through
 * [TBMTheme] (the object below), never by hardcoding a value.
 *
 * [reducedMotion] and [reducedTransparency] default to reading the
 * platform's actual accessibility state (the system animator-duration
 * scale for motion; Android has no system-wide reduced-transparency flag,
 * so that one defaults to `false`) — pass an explicit value only to
 * override what the system reports, e.g. in the Settings tab's own toggle.
 */
@Composable
fun TBMTheme(
    appearance: TBMAppearance = TBMAppearance.System,
    designStyle: TBMDesignStyle = TBMDesignStyle.Classic,
    accentColor: TBMDynamicColor = TBMColor.SystemBlue,
    typography: TBMTypography? = null,
    spacing: TBMSpacing = TBMSpacing(),
    shapes: TBMShapes = TBMShapes(),
    hapticsEnabled: Boolean = true,
    animationsEnabled: Boolean = true,
    reducedMotion: Boolean? = null,
    reducedTransparency: Boolean? = null,
    boldTextEnabled: Boolean = false,
    content: @Composable () -> Unit,
) {
    val isDark = when (appearance) {
        TBMAppearance.System -> isSystemInDarkTheme()
        TBMAppearance.Light -> false
        TBMAppearance.Dark -> true
    }

    val colorScheme = remember(isDark, accentColor) { tbmColorScheme(isDark, accentColor) }
    val resolvedTypography = remember(typography, boldTextEnabled) {
        typography ?: tbmTypography(boldTextEnabled = boldTextEnabled)
    }

    val context = LocalContext.current
    val resolvedReducedMotion = reducedMotion ?: remember(context) {
        Settings.Global.getFloat(context.contentResolver, Settings.Global.ANIMATOR_DURATION_SCALE, 1f) == 0f
    }
    val resolvedReducedTransparency = reducedTransparency ?: false

    CompositionLocalProvider(
        LocalTBMColorScheme provides colorScheme,
        LocalTBMTypography provides resolvedTypography,
        LocalTBMFontFamily provides TBMInterFontFamily,
        LocalTBMSpacing provides spacing,
        LocalTBMShapes provides shapes,
        LocalTBMDesignStyle provides designStyle,
        LocalTBMAccentColor provides accentColor,
        LocalTBMHapticsEnabled provides hapticsEnabled,
        LocalTBMAnimationsEnabled provides animationsEnabled,
        LocalTBMReducedMotion provides resolvedReducedMotion,
        LocalTBMReducedTransparency provides resolvedReducedTransparency,
        LocalTBMBoldTextEnabled provides boldTextEnabled,
    ) {
        content()
    }
}

/**
 * Read-only access to the theme values the nearest [TBMTheme] provided —
 * `TBMTheme.colors.label`, `TBMTheme.typography.body`, `TBMTheme.spacing.md`.
 * Mirrors Compose Material's `MaterialTheme` object/function pair: the
 * function above sets the theme up, this object reads it back.
 */
object TBMTheme {
    val colors: TBMColorScheme
        @Composable
        @ReadOnlyComposable
        get() = LocalTBMColorScheme.current

    val typography: TBMTypography
        @Composable
        @ReadOnlyComposable
        get() = LocalTBMTypography.current

    val spacing: TBMSpacing
        @Composable
        @ReadOnlyComposable
        get() = LocalTBMSpacing.current

    val shapes: TBMShapes
        @Composable
        @ReadOnlyComposable
        get() = LocalTBMShapes.current

    val designStyle: TBMDesignStyle
        @Composable
        @ReadOnlyComposable
        get() = LocalTBMDesignStyle.current

    val hapticsEnabled: Boolean
        @Composable
        @ReadOnlyComposable
        get() = LocalTBMHapticsEnabled.current

    val animationsEnabled: Boolean
        @Composable
        @ReadOnlyComposable
        get() = LocalTBMAnimationsEnabled.current
}
