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
fun JuegoNumerosUI(onBack: () -> Unit) {
    val numeros = listOf(
        Pair("1", Color.Red),
        Pair("2", Color.Blue),
        Pair("3", Color.Green),
        Pair("4", Color(0xFFFFC107)),
        Pair("5", Color.Magenta)
    )
    
    val grupos = listOf(
        Pair("🍎", 1),
        Pair("🚗", 2),
        Pair("⭐️", 3),
        Pair("🍦", 4),
        Pair("🎈", 5)
    ).shuffled() // Barajamos para que sea un reto

    var numeroSeleccionado by remember { mutableStateOf<String?>(null) }
    val aciertosSet = remember { mutableStateSetOf<Int>() }
    val maxAciertos = 5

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

        BotonAtras { onBack() }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 40.dp, bottom = 150.dp), // Espacio para el pasto
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "MUNDO DE NÚMEROS",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF0288D1)
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Números para seleccionar
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                numeros.forEach { (num, color) ->
                    Box(
                        modifier = Modifier
                            .size(55.dp)
                            .border(if (numeroSeleccionado == num) 4.dp else 0.dp, Color.Black, RoundedCornerShape(8.dp))
                            .background(if (aciertosSet.contains(num.toInt())) Color.Gray else color, RoundedCornerShape(8.dp))
                            .clickable { if (!aciertosSet.contains(num.toInt())) numeroSeleccionado = num },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(num, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 28.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Grupos de Objetos para emparejar
            Column(
                modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.SpaceEvenly
            ) {
                grupos.forEach { (emoji, cantidad) ->
                    val esCorrecto = aciertosSet.contains(cantidad)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                            .background(if (esCorrecto) Color(0xFFC8E6C9) else Color.White.copy(alpha = 0.6f), RoundedCornerShape(15.dp))
                            .border(if (esCorrecto) 2.dp else 1.dp, if (esCorrecto) Color.Green else Color.LightGray, RoundedCornerShape(15.dp))
                            .clickable {
                                if (numeroSeleccionado != null && numeroSeleccionado!!.toInt() == cantidad) {
                                    aciertosSet.add(cantidad)
                                    numeroSeleccionado = null
                                }
                            }
                            .padding(horizontal = 15.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        repeat(cantidad) {
                            Text(emoji, fontSize = 32.sp, modifier = Modifier.padding(horizontal = 2.dp))
                        }
                    }
                }
            }
        }

        if (aciertosSet.size >= maxAciertos) {
             Box(
                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 20.dp)
            ) {
                Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.Center) {
                    Text("🐰", fontSize = 70.sp)
                    BannerExcelente(aciertos = 5)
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
