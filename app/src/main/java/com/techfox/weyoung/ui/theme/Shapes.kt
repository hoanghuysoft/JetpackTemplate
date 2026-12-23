package com.techfox.weyoung.ui.theme

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin

data class CookieShape(val rotationDegrees: Float = 0f) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val path = Path()
        val cx = size.width / 2f
        val cy = size.height / 2f
        val r = cx.coerceAtMost(cy)
        val rotationRads = Math.toRadians(rotationDegrees.toDouble())

        val points = 120
        for (i in 0..points) {
            val baseAngle = (i * 2 * Math.PI / points) - (Math.PI / 2)
            val bump = 0.06
            val currentR = r * (1 - bump * sin(6 * baseAngle).pow(2.0))
            val angle = baseAngle + rotationRads
            val px = cx + currentR * cos(angle)
            val py = cy + currentR * sin(angle)

            if (i == 0) path.moveTo(px.toFloat(), py.toFloat())
            else path.lineTo(px.toFloat(), py.toFloat())
        }
        path.close()
        return Outline.Generic(path)
    }
}
