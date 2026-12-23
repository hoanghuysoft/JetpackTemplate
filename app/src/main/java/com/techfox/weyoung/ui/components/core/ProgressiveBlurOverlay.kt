package com.techfox.weyoung.ui.components.core

import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.AbsoluteAlignment
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.drawPlainBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.runtimeShaderEffect

/**
 * Reusable progressive blur overlay component using Kyant Backdrop AGSL RuntimeShader.
 * Seamlessly fades and blurs content along the specified [direction] into [tintColor].
 */
enum class ProgressiveBlurOverlayDirection {
    TOP_TO_BOTTOM,
    BOTTOM_TO_TOP,
    LEFT_TO_RIGHT,
    RIGHT_TO_LEFT
}

@Composable
fun ProgressiveBlurOverlay(
    backdrop: Backdrop,
    modifier: Modifier = Modifier,
    tintColor: Color = MaterialTheme.colorScheme.background,
    blurRadius: Dp = 12.dp,
    tintIntensity: Float = 0.9f,
    solidFadeHeight: Dp = 36.dp,
    direction: ProgressiveBlurOverlayDirection = ProgressiveBlurOverlayDirection.TOP_TO_BOTTOM
) {
    val directionValue = when (direction) {
        ProgressiveBlurOverlayDirection.TOP_TO_BOTTOM -> 0f
        ProgressiveBlurOverlayDirection.BOTTOM_TO_TOP -> 1f
        ProgressiveBlurOverlayDirection.LEFT_TO_RIGHT -> 2f
        ProgressiveBlurOverlayDirection.RIGHT_TO_LEFT -> 3f
    }

    Box(modifier = modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .drawPlainBackdrop(
                    backdrop = backdrop,
                    shape = { RectangleShape },
                    effects = {
                        blur(blurRadius.toPx())
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                            runtimeShaderEffect(
                                key = "AlphaMask_${direction.name}",
                                shaderString = """
                                    uniform shader content;

                                    uniform float2 size;
                                    layout(color) uniform half4 tint;
                                    uniform float tintIntensity;
                                    uniform float direction;

                                    half4 main(float2 coord) {
                                        float d = coord.y;
                                        float total = size.y;
                                        if (direction == 1.0) {
                                            d = size.y - coord.y;
                                        } else if (direction == 2.0) {
                                            d = coord.x;
                                            total = size.x;
                                        } else if (direction == 3.0) {
                                            d = size.x - coord.x;
                                            total = size.x;
                                        }

                                        float progress = smoothstep(total * 0.1, total * 0.85, d);
                                        float edgeSolid = smoothstep(total * 0.65, total, d);
                                        float finalTintIntensity = mix(tintIntensity, 1.0, edgeSolid);
                                        return mix(content.eval(coord) * progress, tint, progress * finalTintIntensity);
                                    }
                                """.trimIndent(),
                                uniformShaderName = "content"
                            ) {
                                setFloatUniform("size", size.width, size.height)
                                setColorUniform("tint", tintColor)
                                setFloatUniform("tintIntensity", tintIntensity)
                                setFloatUniform("direction", directionValue)
                            }
                        }
                    }
                )
        )

        // Seamless solid fade strip at the target edge to prevent any cut line
        if (solidFadeHeight > 0.dp) {
            val (stripAlignment, stripModifier, stripBrush) = when (direction) {
                ProgressiveBlurOverlayDirection.TOP_TO_BOTTOM -> Triple(
                    Alignment.BottomCenter,
                    Modifier
                        .fillMaxWidth()
                        .height(solidFadeHeight),
                    Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.0f to Color.Transparent,
                            1.0f to tintColor
                        )
                    )
                )
                ProgressiveBlurOverlayDirection.BOTTOM_TO_TOP -> Triple(
                    Alignment.TopCenter,
                    Modifier
                        .fillMaxWidth()
                        .height(solidFadeHeight),
                    Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.0f to tintColor,
                            1.0f to Color.Transparent
                        )
                    )
                )
                ProgressiveBlurOverlayDirection.LEFT_TO_RIGHT -> Triple(
                    AbsoluteAlignment.CenterRight,
                    Modifier
                        .fillMaxHeight()
                        .width(solidFadeHeight),
                    Brush.horizontalGradient(
                        colorStops = arrayOf(
                            0.0f to Color.Transparent,
                            1.0f to tintColor
                        )
                    )
                )
                ProgressiveBlurOverlayDirection.RIGHT_TO_LEFT -> Triple(
                    AbsoluteAlignment.CenterLeft,
                    Modifier
                        .fillMaxHeight()
                        .width(solidFadeHeight),
                    Brush.horizontalGradient(
                        colorStops = arrayOf(
                            0.0f to tintColor,
                            1.0f to Color.Transparent
                        )
                    )
                )
            }

            Box(
                modifier = Modifier
                    .then(stripModifier)
                    .align(stripAlignment)
                    .background(stripBrush)
            )
        }

        // Fallback for pre-Android 13 (Tiramisu)
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
            val fallbackBrush = when (direction) {
                ProgressiveBlurOverlayDirection.TOP_TO_BOTTOM -> Brush.verticalGradient(
                    colorStops = arrayOf(
                        0.0f to Color.Transparent,
                        0.5f to tintColor.copy(alpha = 0.3f),
                        1.0f to tintColor
                    )
                )
                ProgressiveBlurOverlayDirection.BOTTOM_TO_TOP -> Brush.verticalGradient(
                    colorStops = arrayOf(
                        0.0f to tintColor,
                        0.5f to tintColor.copy(alpha = 0.3f),
                        1.0f to Color.Transparent
                    )
                )
                ProgressiveBlurOverlayDirection.LEFT_TO_RIGHT -> Brush.horizontalGradient(
                    colorStops = arrayOf(
                        0.0f to Color.Transparent,
                        0.5f to tintColor.copy(alpha = 0.3f),
                        1.0f to tintColor
                    )
                )
                ProgressiveBlurOverlayDirection.RIGHT_TO_LEFT -> Brush.horizontalGradient(
                    colorStops = arrayOf(
                        0.0f to tintColor,
                        0.5f to tintColor.copy(alpha = 0.3f),
                        1.0f to Color.Transparent
                    )
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(fallbackBrush)
            )
        }
    }
}
