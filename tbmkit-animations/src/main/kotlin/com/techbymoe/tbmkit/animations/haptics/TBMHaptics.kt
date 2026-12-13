package com.techbymoe.tbmkit.animations.haptics

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.techbymoe.tbmkit.core.theme.TBMTheme

/** SwiftUI's `UIImpactFeedbackGenerator`/`UINotificationFeedbackGenerator` styles. */
enum class TBMHapticStyle { Selection, Light, Medium, Heavy, Soft, Rigid, Success, Warning, Error }

/**
 * TBMKit's haptics engine, built on [VibrationEffect] (not the Compose UI
 * `HapticFeedback` abstraction, which only exposes two generic constants) —
 * real per-style amplitude/duration control, closer to iOS's distinct
 * impact styles than Android's own `HapticFeedbackConstants` offers.
 * `createPredefined` effects (API 29+) are used where a close iOS-style
 * match exists; every style still has an amplitude/duration fallback for
 * API 26–28, so nothing silently no-ops on older devices.
 */
class TBMHaptics internal constructor(private val vibrator: Vibrator?) {

    /**
     * No-ops when the device has no vibrator, the session's
     * `TBMTheme(hapticsEnabled = false)`, or — unlike iOS, where haptics
     * need no permission declaration at all — the host app forgot to
     * declare `android.permission.VIBRATE` in its manifest (a real
     * platform requirement TBMKit can't satisfy on the app's behalf).
     * That last case is caught rather than left to crash the whole app
     * over what is a non-essential UX touch; see docs/limitations.md.
     */
    fun perform(style: TBMHapticStyle, enabled: Boolean = true) {
        if (!enabled) return
        val v = vibrator ?: return
        if (!v.hasVibrator()) return
        try {
            v.vibrate(effectFor(style))
        } catch (_: SecurityException) {
            // Missing android.permission.VIBRATE in the host app's manifest.
        }
    }

    private fun effectFor(style: TBMHapticStyle): VibrationEffect = when (style) {
        TBMHapticStyle.Selection -> oneShot(8, 80)
        TBMHapticStyle.Light -> predefinedOr(VibrationEffectCompat.TICK) { oneShot(15, 110) }
        TBMHapticStyle.Medium -> predefinedOr(VibrationEffectCompat.CLICK) { oneShot(25, 160) }
        TBMHapticStyle.Heavy -> predefinedOr(VibrationEffectCompat.HEAVY_CLICK) { oneShot(35, 220) }
        TBMHapticStyle.Soft -> oneShot(20, 90)
        TBMHapticStyle.Rigid -> oneShot(12, 255)
        TBMHapticStyle.Success -> pattern(longArrayOf(0, 20, 60, 20), intArrayOf(0, 160, 0, 220))
        TBMHapticStyle.Warning -> pattern(longArrayOf(0, 30, 50, 30), intArrayOf(0, 200, 0, 200))
        TBMHapticStyle.Error -> pattern(longArrayOf(0, 40, 40, 40, 40, 40), intArrayOf(0, 255, 0, 255, 0, 255))
    }

    private fun oneShot(durationMs: Long, amplitude: Int): VibrationEffect =
        VibrationEffect.createOneShot(durationMs, amplitude.coerceIn(1, 255))

    private fun pattern(timings: LongArray, amplitudes: IntArray): VibrationEffect =
        VibrationEffect.createWaveform(timings, amplitudes, -1)

    private inline fun predefinedOr(id: Int, fallback: () -> VibrationEffect): VibrationEffect =
        if (Build.VERSION.SDK_INT >= 29) VibrationEffect.createPredefined(id) else fallback()
}

/** Mirrors the handful of `VibrationEffect.EFFECT_*` ids used above, to avoid an API-level-gated import at every call site. */
private object VibrationEffectCompat {
    val TICK get() = VibrationEffect.EFFECT_TICK
    val CLICK get() = VibrationEffect.EFFECT_CLICK
    val HEAVY_CLICK get() = VibrationEffect.EFFECT_HEAVY_CLICK
}

/** Resolves the platform [Vibrator] (via [VibratorManager] on API 31+) and respects `TBMTheme`'s `hapticsEnabled` flag automatically. */
@Composable
fun rememberTBMHaptics(): TBMHapticsController {
    val context = LocalContext.current
    val hapticsEnabled = TBMTheme.hapticsEnabled
    val haptics = remember(context) {
        val vibrator = if (Build.VERSION.SDK_INT >= 31) {
            (context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager)?.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
        }
        TBMHaptics(vibrator)
    }
    return remember(haptics, hapticsEnabled) { TBMHapticsController(haptics, hapticsEnabled) }
}

/** The composable-facing handle [rememberTBMHaptics] returns — already bound to the current `hapticsEnabled` setting. */
class TBMHapticsController internal constructor(
    private val haptics: TBMHaptics,
    private val enabled: Boolean,
) {
    fun perform(style: TBMHapticStyle) = haptics.perform(style, enabled)
}
