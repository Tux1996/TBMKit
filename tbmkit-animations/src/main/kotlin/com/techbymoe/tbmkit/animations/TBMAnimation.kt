package com.techbymoe.tbmkit.animations

import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween

/**
 * SwiftUI's named animation curves (`.spring()`, `.interactiveSpring()`,
 * `.bouncy`, `.smooth`, `.snappy`, `.easeIn`, `.easeOut`, `.easeInOut`,
 * `.linear`) as reusable [FiniteAnimationSpec] factories over Compose
 * Animation's own `spring`/`tween` — not a new animation runtime, since
 * Compose's already is the real thing SwiftUI's curves are.
 *
 * These are plain factories, unaware of "Reduce Motion" — callers apply
 * [com.techbymoe.tbmkit.core.accessibility.LocalTBMReducedMotion] (or
 * `TBMTheme.animationsEnabled`) at the point of use, the same way every
 * other TBMKit component already does (see `TBMPressableModifier`), rather
 * than baking accessibility state into a spec factory.
 */
object TBMAnimation {
    fun <T> spring(): FiniteAnimationSpec<T> =
        androidx.compose.animation.core.spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessMedium)

    fun <T> interactiveSpring(): FiniteAnimationSpec<T> =
        androidx.compose.animation.core.spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessHigh)

    fun <T> bouncySpring(): FiniteAnimationSpec<T> =
        androidx.compose.animation.core.spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium)

    fun <T> smoothSpring(): FiniteAnimationSpec<T> =
        androidx.compose.animation.core.spring(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessLow)

    fun <T> snappySpring(): FiniteAnimationSpec<T> =
        androidx.compose.animation.core.spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessHigh)

    fun <T> easeIn(durationMillis: Int = 300): FiniteAnimationSpec<T> =
        tween(durationMillis, easing = FastOutLinearInEasing)

    fun <T> easeOut(durationMillis: Int = 300): FiniteAnimationSpec<T> =
        tween(durationMillis, easing = LinearOutSlowInEasing)

    fun <T> easeInOut(durationMillis: Int = 300): FiniteAnimationSpec<T> =
        tween(durationMillis, easing = FastOutSlowInEasing)

    fun <T> linear(durationMillis: Int = 300): FiniteAnimationSpec<T> =
        tween(durationMillis, easing = LinearEasing)
}
