package com.upsjb.sesion07.vistasUI

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.upsjb.sesion07.componentes.BannerExcelente
import com.upsjb.sesion07.componentes.BotonAtras

@Composable
fun JuegoFormasUI(onBack: () -> Unit) {
    val formas = listOf(
        Triple("■", Color.Red, "1"),
        Triple("●", Color(0xFF03A9F4), "2"),
        Triple("▲", Color(0xFF4CAF50), "3"),
        Triple("★", Color(0xFFFFC107), "4"),
        Triple("⬭", Color(0xFF9C27B0), "5")
    )

    val aciertosList = remember { mutableStateListOf(false, false, false, false, false) }
    val aciertos = aciertosList.count { it }
    val maxAciertos = 5

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE1F5FE))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(Color(0xFF81C784))
                .align(Alignment.BottomCenter)
        )

        BotonAtras { onBack() }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "MUNDO DE FORMAS\nGEOMÉTRICAS Y NÚMEROS",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0288D1),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = { for (i in aciertosList.indices) aciertosList[i] = false },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFC107)),
                shape = RoundedCornerShape(20.dp)
            ) {
                Text("¡JUGAR DE NUEVO!", fontSize = 18.sp, fontWeight = FontWeight.Black, color = Color.White)
            }

            Spacer(modifier = Modifier.height(30.dp))

            // Fila de Números (se iluminan cuando se acierta la forma)
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                formas.forEachIndexed { index, item ->
                    NumberBox(item.third, if (aciertosList[index]) item.second else Color.Gray)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Fila de Formas
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                formas.forEachIndexed { index, item ->
                    ShapeBox(
                        shape = item.first, 
                        color = if (aciertosList[index]) item.second else item.second.copy(alpha = 0.3f),
                        onClick = { aciertosList[index] = true }
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))
            Text("¡Toca las formas para unirlas!", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        if (aciertos >= maxAciertos) {
             Box(
                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 20.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("🐰", fontSize = 60.sp)
                    BannerExcelente(aciertos = 5)
                    Text("🦊", fontSize = 60.sp)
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
fun NumberBox(num: String, color: Color) {
    Box(
        modifier = Modifier
            .size(45.dp)
            .background(color, RoundedCornerShape(8.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text(num, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 24.sp)
    }
}

@Composable
fun ShapeBox(shape: String, color: Color, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(55.dp)
            .background(Color.White, RoundedCornerShape(10.dp))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(shape, color = color, fontSize = 45.sp)
    }
}
