package org.maplibre.compose.style

import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.GraphicsContext
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.toSize

// Skia captures a graphics layer by replaying it into a raster ImageBitmap, so drawing into the
// bitmap directly gives the same pixels without a layer.
internal actual suspend fun GraphicsContext.drawToImage(
  density: Density,
  layoutDirection: LayoutDirection,
  size: IntSize,
  block: DrawScope.() -> Unit,
): ImageBitmap =
  ImageBitmap(size.width, size.height).also {
    CanvasDrawScope().draw(density, layoutDirection, Canvas(it), size.toSize(), block)
  }
