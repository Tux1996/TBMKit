package com.techbymoe.tbmkit.navigation.stack

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

/** Which way [TBMNavigationStack] last moved — drives its slide-transition direction. */
internal enum class TBMNavigationAction { None, Push, Pop }

/**
 * The push/pop back stack behind [TBMNavigationStack] — SwiftUI's
 * `NavigationPath`, as a plain Kotlin object rather than a type-erased
 * path value, since Compose has no equivalent to SwiftUI's
 * `NavigationDestination` type-based routing table.
 */
class TBMNavigationStackState<T> internal constructor(root: T) {
    internal val backStack = mutableStateListOf(root)
    internal var lastAction: TBMNavigationAction = TBMNavigationAction.None
    internal var predictiveBackProgress by mutableFloatStateOf(0f)

    /** The screen currently on top of the stack. */
    val current: T get() = backStack.last()

    /** Whether there is anything to pop back to. */
    val canGoBack: Boolean get() = backStack.size > 1

    /** How many screens are on the stack, root included. */
    val depth: Int get() = backStack.size

    /** Pushes [route] onto the stack — SwiftUI's `navigationDestination`/`NavigationLink` push. */
    fun push(route: T) {
        lastAction = TBMNavigationAction.Push
        backStack.add(route)
    }

    /** Pops the top of the stack. Returns `false` (and does nothing) if already at the root. */
    fun pop(): Boolean {
        if (!canGoBack) return false
        lastAction = TBMNavigationAction.Pop
        backStack.removeAt(backStack.lastIndex)
        return true
    }

    /** Pops every pushed screen, back to the root. */
    fun popToRoot() {
        if (!canGoBack) return
        lastAction = TBMNavigationAction.Pop
        while (backStack.size > 1) backStack.removeAt(backStack.lastIndex)
    }
}

/** Creates and remembers a [TBMNavigationStackState] starting at [root]. */
@Composable
fun <T> rememberTBMNavigationStackState(root: T): TBMNavigationStackState<T> =
    remember { TBMNavigationStackState(root) }
