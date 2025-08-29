package com.example.unilife_kt.ui.components.singleComponents

import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection

/**
 * Un rettangolo la cui parte inferiore è una sinusoide morbida.
 *
 * @param amplitude   altezza dell’onda in dp
 * @param waveLength  quanta “larghezza” copre (1.0 = tutta la larghezza)
 */
class WaveShape(
    private val amplitude: Float = 80f,   // px: verrà convertito in dp da Compose
    private val waveLength: Float = 1.0f
) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        // path in coordinate di canvas (px)
        val path = Path().apply {
            // parte superiore del rettangolo
            lineTo(size.width, 0f)
            lineTo(size.width, size.height * 0.7f)

            // disegna la curva (Bezier cubiche ≈ sinusoide)
            val startX = size.width
            val endX   = 0f
            val waveHeight = amplitude

            cubicTo(
                /* x1  */ size.width * 0.75f,
                /* y1  */ size.height * 0.7f + waveHeight,
                /* x2  */ size.width * 0.25f,
                /* y2  */ size.height * 0.7f - waveHeight,
                /* x3  */ endX,
                /* y3  */ size.height * 0.7f
            )

            // lato sinistro
            lineTo(0f, 0f)
            close()
        }
        return Outline.Generic(path)
    }
}
