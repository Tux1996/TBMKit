package com.techbymoe.tbmkit.presentation.toast

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/** One toast a [TBMToastHostState] is currently showing. */
data class TBMToastMessage(val id: Long, val text: String, val icon: (@Composable () -> Unit)? = null)

/**
 * Drives a [TBMToastHost]. Toasts queue up (via a real [Mutex], so a
 * second `show` call waits for the first to finish rather than clobbering
 * it) and auto-dismiss after [TBMToastHostState.show]'s `durationMillis`.
 */
class TBMToastHostState internal constructor() {
    var current by mutableStateOf<TBMToastMessage?>(null)
        private set

    private val mutex = Mutex()
    private var nextId = 0L

    suspend fun show(text: String, icon: (@Composable () -> Unit)? = null, durationMillis: Long = 2500) {
        mutex.withLock {
            current = TBMToastMessage(id = nextId++, text = text, icon = icon)
            delay(durationMillis)
            current = null
        }
    }
}

@Composable
fun rememberTBMToastHostState(): TBMToastHostState = remember { TBMToastHostState() }
