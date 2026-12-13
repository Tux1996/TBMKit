package com.techbymoe.tbmkit.graphics.image

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.LruCache
import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.InputStream
import java.net.HttpURLConnection
import java.net.URL

/**
 * SwiftUI's `AsyncImagePhase` — the three states a load can be in while
 * [TBMAsyncImage] renders whatever content fits each one, the same shape
 * as SwiftUI's own phase-based `AsyncImage(url:) { phase in ... }`.
 */
sealed interface TBMAsyncImagePhase {
    data object Empty : TBMAsyncImagePhase
    data class Success(val bitmap: androidx.compose.ui.graphics.ImageBitmap) : TBMAsyncImagePhase
    data class Failure(val error: Throwable) : TBMAsyncImagePhase
}

/**
 * An in-memory LRU bitmap cache keyed by URL, sized to an eighth of the
 * app's available memory (the same proportion Android's own guidance
 * suggests for a bitmap memory cache) — so repeatedly showing the same
 * URL (scrolling a list, recomposition) doesn't refetch or redecode it.
 */
internal object TBMImageMemoryCache {
    private val cache = object : LruCache<String, Bitmap>(
        (Runtime.getRuntime().maxMemory() / 1024 / 8).toInt(),
    ) {
        override fun sizeOf(key: String, value: Bitmap): Int = value.byteCount / 1024
    }

    fun get(url: String): Bitmap? = cache.get(url)
    fun put(url: String, bitmap: Bitmap) { cache.put(url, bitmap) }
}

/**
 * Fetches and decodes [url] with `HttpURLConnection`/`BitmapFactory` on
 * `Dispatchers.IO` — no third-party image-loading dependency, consistent
 * with this library building on the native Android SDK and Kotlin
 * coroutines directly. Returns `null` on any failure; callers render
 * [TBMAsyncImagePhase.Failure] instead of crashing.
 */
private suspend fun loadBitmap(url: String): Bitmap? = withContext(Dispatchers.IO) {
    TBMImageMemoryCache.get(url)?.let { return@withContext it }
    var connection: HttpURLConnection? = null
    var stream: InputStream? = null
    try {
        connection = (URL(url).openConnection() as HttpURLConnection).apply {
            connectTimeout = 15_000
            readTimeout = 15_000
            doInput = true
            instanceFollowRedirects = true
        }
        connection.connect()
        if (connection.responseCode !in 200..299) return@withContext null
        stream = connection.inputStream
        BitmapFactory.decodeStream(stream)?.also { TBMImageMemoryCache.put(url, it) }
    } catch (_: Exception) {
        null
    } finally {
        stream?.close()
        connection?.disconnect()
    }
}

/**
 * SwiftUI's `AsyncImage(url:)` with a phase-based `content` slot, for
 * callers that want to distinguish loading/success/failure explicitly
 * (a shimmer, an error icon, etc).
 */
@Composable
fun TBMAsyncImage(
    url: String?,
    modifier: Modifier = Modifier,
    content: @Composable (TBMAsyncImagePhase) -> Unit,
) {
    var phase by remember(url) { mutableStateOf<TBMAsyncImagePhase>(TBMAsyncImagePhase.Empty) }

    LaunchedEffect(url) {
        if (url.isNullOrBlank()) {
            phase = TBMAsyncImagePhase.Empty
            return@LaunchedEffect
        }
        val bitmap = loadBitmap(url)
        phase = if (bitmap != null) {
            TBMAsyncImagePhase.Success(bitmap.asImageBitmap())
        } else {
            TBMAsyncImagePhase.Failure(IllegalStateException("Failed to load $url"))
        }
    }

    content(phase)
}

/**
 * The common-case convenience overload — SwiftUI's simpler
 * `AsyncImage(url:) { image in image } placeholder: { ProgressView() }`
 * shape: draws [placeholder] while loading, the decoded image on success,
 * nothing extra on failure (the placeholder's last frame stays visible).
 */
@Composable
fun TBMAsyncImage(
    url: String?,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    placeholder: @Composable () -> Unit = {},
) {
    TBMAsyncImage(url = url, modifier = modifier) { phase ->
        when (phase) {
            is TBMAsyncImagePhase.Success -> Image(
                bitmap = phase.bitmap,
                contentDescription = contentDescription,
                modifier = modifier,
                contentScale = contentScale,
            )
            TBMAsyncImagePhase.Empty, is TBMAsyncImagePhase.Failure -> placeholder()
        }
    }
}
