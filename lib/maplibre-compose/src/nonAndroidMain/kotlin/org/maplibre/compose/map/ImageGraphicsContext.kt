package org.maplibre.compose.map

import androidx.compose.ui.graphics.GraphicsContext
import androidx.compose.ui.graphics.layer.GraphicsLayer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

private val imageDispatcher = Dispatchers.Default.limitedParallelism(1)

internal actual suspend fun <T> withImageGraphicsContext(block: suspend (GraphicsContext) -> T): T =
  // Keep composition effects and image capture serialized even when the caller uses a thread pool.
  withContext(imageDispatcher) { block(LayerlessGraphicsContext) }

// Skia platforms draw style images without graphics layers, and Compose has no public way to
// create a layer outside a UI host.
private object LayerlessGraphicsContext : GraphicsContext {
  override fun createGraphicsLayer(): GraphicsLayer =
    throw UnsupportedOperationException("Graphics layers need a Compose UI host on this platform.")

  override fun releaseGraphicsLayer(layer: GraphicsLayer) = Unit
}
