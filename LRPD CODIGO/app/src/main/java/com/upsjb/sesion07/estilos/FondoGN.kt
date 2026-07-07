package com.upsjb.sesion07.estilos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path

val colorOnda = Color(0xFFFD6565)
val degradadoOndas = Brush.verticalGradient(listOf(colorOnda, Color(0xFFDA6F6F)))

private fun Path.dibujarOndaLarga(size: androidx.compose.ui.geometry.Size, offset: Float) {
    val h = size.height
    val w = size.width

    moveTo(0f, h * 0.20f + offset)

    cubicTo(
        w * 0.45f, h * 0.15f + offset,
        w * 0.85f, h * 0.30f + offset,
        w, h * 0.25f + offset
    )
}

fun Modifier.fondoOndas() = this.background(degradadoOndas, shape = GenericShape { size, _ ->

    val offset = size.height * 0.60f
    dibujarOndaLarga(size, offset)
    

    lineTo(size.width, size.height)
    lineTo(0f, size.height)
    close()
})

fun Modifier.fondoOndasInvertidas() = this.background(degradadoOndas, shape = GenericShape { size, _ ->

    dibujarOndaLarga(size, 0f)

    lineTo(size.width, 0f)
    lineTo(0f, 0f)
    close()
})

val estiloFondoOndasInv = Modifier.fondoOndasInvertidas().fillMaxSize()
val estiloFondoOndas = Modifier.fondoOndas().fillMaxSize()
val estiloOndas = Modifier.fillMaxSize()
