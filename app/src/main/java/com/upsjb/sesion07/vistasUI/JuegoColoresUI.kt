package com.upsjb.sesion07.vistasUI

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.upsjb.sesion07.componentes.BannerExcelente
import com.upsjb.sesion07.componentes.BotonAtras

@Composable
fun JuegoColoresUI(navController: () -> Unit) {
    val coloresBuckets = listOf(Color.Red, Color.Blue, Color.Green, Color.Yellow, Color(0xFFFF9800))
    // Los objetivos que el niño debe llenar (según la imagen: Rojo, nada, Verde, nada, Naranja)
    // Para que el juego sea funcional, definiremos que el niño debe llenar el 1, 3 y 5 con sus colores.
    val targets = listOf(Color.Red, Color.Transparent, Color.Green, Color.Transparent, Color(0xFFFF9800))
    
    var colorSeleccionado by remember { mutableStateOf<Color?>(null) }
    val slotsLlenos = remember { mutableStateListOf(Color.Transparent, Color.Transparent, Color.Transparent, Color.Transparent, Color.Transparent) }
    
    val aciertos = slotsLlenos.zip(targets).count { it.first == it.second && it.second != Color.Transparent }
    val maxAciertos = 3

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE1F5FE))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .background(Color(0xFF81C784))
                .align(Alignment.BottomCenter)
        )

        BotonAtras { navController() }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "MUNDO DE COLORES",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0288D1)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = { 
                    colorSeleccionado = null
                    for (i in slotsLlenos.indices) slotsLlenos[i] = Color.Transparent 
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFC107)),
                shape = RoundedCornerShape(20.dp)
            ) {
                Text("¡REINTENTAR!", fontSize = 20.sp, fontWeight = FontWeight.Black, color = Color.White)
            }

            Spacer(modifier = Modifier.height(30.dp))

            // Cubetas
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                coloresBuckets.forEach { color ->
                    PaintBucket(
                        color = color, 
                        seleccionado = colorSeleccionado == color,
                        onClick = { colorSeleccionado = color }
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Espacios para unir
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                for (i in 0 until 5) {
                    SplatPlaceholder(
                        colorMostrado = slotsLlenos[i],
                        onClick = {
                            if (colorSeleccionado != null && targets[i] == colorSeleccionado) {
                                slotsLlenos[i] = colorSeleccionado!!
                            }
                        }
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(20.dp))
            Text("¡Selecciona una cubeta y pinta!", fontSize = 20.sp, fontWeight = FontWeight.Medium)
        }

        if (aciertos >= maxAciertos) {
            Column(
                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.Center) {
                    Text("🐰", fontSize = 80.sp)
                    BannerExcelente(aciertos = 3)
                }
            }
        } else {
             Row(
                modifier = Modifier.fillMaxWidth().align(Alignment.BottomCenter).padding(start = 20.dp, end = 20.dp, bottom = 30.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("🦊", fontSize = 70.sp)
                Text("🐰", fontSize = 70.sp)
            }
        }
    }
}

@Composable
fun PaintBucket(color: Color, seleccionado: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(60.dp)
            .border(if (seleccionado) 4.dp else 0.dp, Color.White, RoundedCornerShape(10.dp))
            .background(color, RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp, bottomStart = 15.dp, bottomEnd = 15.dp))
            .clickable { onClick() }
    )
}

@Composable
fun SplatPlaceholder(colorMostrado: Color, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(60.dp)
            .background(Color.White, RoundedCornerShape(10.dp))
            .border(2.dp, Color.LightGray, RoundedCornerShape(10.dp))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        if (colorMostrado != Color.Transparent) {
            Text("🎨", fontSize = 40.sp, color = colorMostrado)
        }
    }
}
