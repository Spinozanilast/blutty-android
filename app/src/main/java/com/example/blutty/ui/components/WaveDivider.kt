package com.example.blutty.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.ceil

@Composable
fun WaveDivider(
    modifier: Modifier = Modifier,
    wavelength: Dp = 20.dp,
    amplitude: Dp = 4.dp,
    thickness: Dp = 2.dp,
    color: Color = Color.Gray
) {
    val totalHeight = (amplitude * 2) + thickness

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(totalHeight)
    ) {
        val waveLengthPx = wavelength.toPx()
        val amplitudePx = amplitude.toPx()
        val thicknessPx = thickness.toPx()

        val halfWavelength = waveLengthPx / 2
        val segmentsCount = ceil(size.width / halfWavelength).toInt() + 1

        val path = Path().apply {
            val centerY = size.height / 2
            moveTo(0f, centerY)

            for (i in 0 until segmentsCount) {
                val nextX = (i + 1) * halfWavelength
                val controlX = i * halfWavelength + (halfWavelength / 2)

                val controlY = if (i % 2 == 0) {
                    centerY - amplitudePx
                } else {
                    centerY + amplitudePx
                }

                quadraticTo(
                    x1 = controlX,
                    y1 = controlY,
                    x2 = nextX,
                    y2 = centerY
                )
            }
        }

        drawPath(
            path = path,
            color = color,
            style = Stroke(width = thicknessPx)
        )
    }
}
