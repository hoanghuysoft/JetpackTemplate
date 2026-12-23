package com.techfox.weyoung.ui.components.core

import androidx.compose.foundation.background
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.isSpecified
import com.valentinilk.shimmer.shimmer

/**
 * Applies a shimmering placeholder effect using the Valentinilk Shimmer library.
 */
@Composable
fun Modifier.shimmer(): Modifier = this.shimmer(RectangleShape)

/**
 * Applies a shimmering placeholder effect with a specific shape using the Valentinilk Shimmer library.
 */
@Composable
fun Modifier.shimmer(
    shape: Shape = RectangleShape,
    color: Color = Color.Unspecified,
): Modifier {
    val baseColor = if (color.isSpecified) color else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.15f)
    return this.shimmer().background(color = baseColor, shape = shape)
}

