package org.maplibre.compose.style

import androidx.compose.ui.graphics.GraphicsContext
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection

/**
 * Draws [block] into a new bitmap of [size] pixels. Android records it in a graphics layer from
 * this context; Skia platforms draw straight into the bitmap and create no layer.
 */
internal expect suspend fun GraphicsContext.drawToImage(
  density: Density,
  layoutDirection: LayoutDirection,
  size: IntSize,
  block: DrawScope.() -> Unit,
): ImageBitmap
