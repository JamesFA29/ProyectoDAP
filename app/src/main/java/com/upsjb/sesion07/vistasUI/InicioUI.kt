package com.upsjb.sesion07.vistasUI

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.upsjb.sesion07.componentes.BotonIconoGN
import com.upsjb.sesion07.componentes.CajaGN
import com.upsjb.sesion07.estilos.estiloFondoOndas
import com.upsjb.sesion07.estilos.estiloFondoOndasInv
import com.upsjb.sesion07.estilos.estiloOndas

@Composable
fun InicioUI(navegarLogin: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize().background(Color(0xFFE3F2FD))) {

        // --- DECORACIONES PARA NIÑOS ---
        Text(text = "🌈", fontSize = 120.sp, modifier = Modifier.align(Alignment.TopCenter).padding(top = 40.dp))
        
        Text(text = "🦁", fontSize = 60.sp, modifier = Modifier.align(Alignment.TopStart).padding(30.dp))
        Text(text = "🐯", fontSize = 60.sp, modifier = Modifier.align(Alignment.TopEnd).padding(30.dp))
        
        Text(text = "🐘", fontSize = 70.sp, modifier = Modifier.align(Alignment.BottomStart).padding(start = 20.dp, bottom = 100.dp))
        Text(text = "🦒", fontSize = 70.sp, modifier = Modifier.align(Alignment.BottomEnd).padding(end = 20.dp, bottom = 100.dp))
        
        Text(text = "🐢", fontSize = 50.sp, modifier = Modifier.align(Alignment.CenterStart).padding(start = 10.dp))
        Text(text = "🐰", fontSize = 50.sp, modifier = Modifier.align(Alignment.CenterEnd).padding(end = 10.dp))

        Box(modifier = estiloFondoOndasInv.background(Color(0xFF81D4FA).copy(alpha = 0.5f)))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 100.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Universidad Privada\nSan Juan Bautista",
                color = Color(0xFF0D47A1),
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center,
                lineHeight = 32.sp
            )
            Text(
                text = "¡Mundo de Diversión!",
                color = Color(0xFFC2185B),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp)
            )
        }


        CajaGN(estilo = estiloOndas) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                
                Spacer(modifier = Modifier.height(30.dp))

                BotonIconoGN(
                    icono = Icons.Default.PlayArrow,
                    color = Color(0xFF4CAF50),
                    evento = { navegarLogin() }
                )
                
                Spacer(modifier = Modifier.height(10.dp))
                
                Text(
                    text = "¡TOCA PARA JUGAR!", 
                    fontWeight = FontWeight.ExtraBold, 
                    fontSize = 20.sp,
                    color = Color(0xFF2E7D32)
                )
            }
        }


        Box(modifier = estiloFondoOndas.align(Alignment.BottomCenter).background(Color(0xFFF5F3F0).copy(alpha = 0.4f)))

        Text(
            text = "2026",
            color = Color(0xFF0D47A1).copy(alpha = 0.6f),
            fontSize = 26.sp,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 30.dp, bottom = 30.dp)
        )
        
        Text(
            text = "⭐",
            fontSize = 40.sp,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 30.dp, bottom = 30.dp)
        )
    }
}
