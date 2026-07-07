package com.upsjb.sesion07.estilos

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

val colorImagen = Color(0xFFA696D7)
val colorBotonPrimario = Color(0xFF43697E)
val colorBotonSecundario = Color(0xFFBA68C8)
val colorBotonFlotante = Color.Cyan
val colorTextoNegro = Color.Black
val colorTextoBlanco = Color.White
val colorGris = Color.Gray

val degradado = Brush.verticalGradient(listOf(Color(0xFFDACEF3), Color(0xFF91C7E5)))
val degradadoBarra = Brush.linearGradient(listOf(Color(0xFFDACEF3), Color(0xFF91C7E5)))
val bordecolor = Brush.linearGradient(listOf(Color(0xFFFF006E), Color(0xFF00B4D8), Color(0xFF3A86FF)))
val degradadoConteo = Brush.horizontalGradient(listOf(Color(0xFFB39DDB), Color(0xFF80DEEA)))

fun Modifier.fondoDegradado() = this.background(degradado)
fun Modifier.fondoDegradadoBarra() = this.background(degradadoBarra)
fun Modifier.bordeDegradado() = this.border(3.dp, bordecolor, shape = RoundedCornerShape(10.dp))

val estiloPrincipal = Modifier
    .fondoDegradado()
    .systemBarsPadding()
    .padding(4.dp)
    .fillMaxSize()

val estiloBarra = Modifier
    .padding(2.dp)
    .fondoDegradadoBarra()
    .bordeDegradado()

val estiloColumnaRegistro = Modifier
    .padding(7.dp)
    .fillMaxWidth()
    .bordeDegradado()

val estiloFila = Modifier
    .padding(7.dp)
    .fillMaxWidth()

val estiloImagenLista = Modifier
    .size(130.dp)
    .clip(CircleShape)
    .border(4.dp, bordecolor, CircleShape)
    .background(colorImagen)

// --- ESTILOS ESPECÍFICOS PARA PRINCIPAL ---
val estiloGrid = Modifier.fillMaxSize()
val estiloContenedorFooter = Modifier.fillMaxWidth().padding(top = 10.dp, end = 10.dp)
val estiloBarraConteo = Modifier
    .fillMaxWidth()
    .padding(end = 45.dp)
    .bordeDegradado()
    .background(brush = degradadoConteo, shape = RoundedCornerShape(8.dp))
    .padding(vertical = 12.dp)

val iconoFlotante = Icons.Default.Add
val estiloBotonMas = Modifier.size(55.dp).offset(x = 10.dp)
val maxLineSpan = 2

val estiloAvatarRegistro = Modifier
    .size(110.dp)
    .clip(CircleShape)
    .border(4.dp, bordecolor, CircleShape)
    .background(Color.White.copy(alpha = 0.3f))

val estiloBotonInicio = Modifier.padding(bottom = 20.dp).width(130.dp)
val estiloCardInfo = Modifier.fillMaxWidth().padding(horizontal = 15.dp)
val estiloCardDetalle = Modifier.fillMaxWidth().padding(horizontal = 10.dp)

val alto10 = Modifier.height(10.dp)
val alto15 = Modifier.height(15.dp)
val alto20 = Modifier.height(20.dp)
val alto25 = Modifier.height(25.dp)
