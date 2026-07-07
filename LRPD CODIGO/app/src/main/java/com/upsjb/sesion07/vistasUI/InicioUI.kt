package com.upsjb.sesion07.vistasUI

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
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
    val jungleGradient = Brush.verticalGradient(
        colors = listOf(Color(0xFF1B5E20), Color(0xFF4CAF50), Color(0xFFDCEDC8))
    )

    Box(modifier = Modifier.fillMaxSize().background(jungleGradient)) {

        // --- ANIMALES DINÁMICOS (JUNGLA) ---
        
        // Monos balanceándose en la parte superior
        AnimalAnimado(emoji = "🐒", initialX = 40f, initialY = 50f, rangeX = 40f, rangeY = 20f, duration = 3000)
        AnimalAnimado(emoji = "🐒", initialX = 280f, initialY = 80f, rangeX = 30f, rangeY = 25f, duration = 3500)
        
        // Animales que se asoman por los lados
        AnimalAnimado(emoji = "🦁", initialX = -20f, initialY = 300f, rangeX = 50f, rangeY = 0f, duration = 4000)
        AnimalAnimado(emoji = "🐯", initialX = 320f, initialY = 450f, rangeX = -60f, rangeY = 0f, duration = 4500)
        
        // Animales en la parte inferior
        AnimalAnimado(emoji = "🐘", initialX = 20f, initialY = 650f, rangeX = 30f, rangeY = 10f, duration = 5000)
        AnimalAnimado(emoji = "🦒", initialX = 250f, initialY = 600f, rangeX = 20f, rangeY = 30f, duration = 6000)
        
        // Otros elementos
        AnimalAnimado(emoji = "🐍", initialX = 150f, initialY = 200f, rangeX = 100f, rangeY = 10f, duration = 7000)
        AnimalAnimado(emoji = "🦜", initialX = 200f, initialY = 120f, rangeX = 150f, rangeY = 50f, duration = 2000)

        // Ondas decorativas con transparencia
        Box(modifier = estiloFondoOndasInv.background(Color(0xFF2E7D32).copy(alpha = 0.3f)))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 120.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Universidad Privada\nSan Juan Bautista",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center,
                lineHeight = 34.sp,
                modifier = Modifier.graphicsLayer(shadowElevation = 8f)
            )
            Text(
                text = "¡Aventura en la Selva!",
                color = Color(0xFFFFD600),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 10.dp)
            )
        }

        CajaGN(estilo = estiloOndas) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(modifier = Modifier.height(30.dp))

                BotonIconoGN(
                    icono = Icons.Default.PlayArrow,
                    color = Color(0xFFFF6F00),
                    evento = { navegarLogin() }
                )
                
                Spacer(modifier = Modifier.height(15.dp))
                
                Text(
                    text = "¡INICIAR AVENTURA!", 
                    fontWeight = FontWeight.ExtraBold, 
                    fontSize = 22.sp,
                    color = Color.White,
                    modifier = Modifier.graphicsLayer(shadowElevation = 4f)
                )
            }
        }

        Box(modifier = estiloFondoOndas.align(Alignment.BottomCenter).background(Color(0xFF1B5E20).copy(alpha = 0.5f)))

        Text(
            text = "2026",
            color = Color.White.copy(alpha = 0.8f),
            fontSize = 26.sp,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 30.dp, bottom = 30.dp)
        )
        
        Text(
            text = "🌿",
            fontSize = 50.sp,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 30.dp, bottom = 30.dp)
        )
    }
}

@Composable
fun AnimalAnimado(
    emoji: String, 
    initialX: Float, 
    initialY: Float, 
    rangeX: Float = 0f, 
    rangeY: Float = 0f, 
    duration: Int = 3000
) {
    val infiniteTransition = rememberInfiniteTransition(label = "animal")
    
    val x by infiniteTransition.animateFloat(
        initialValue = initialX,
        targetValue = initialX + rangeX,
        animationSpec = infiniteRepeatable(
            animation = tween(duration, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "x"
    )
    
    val y by infiniteTransition.animateFloat(
        initialValue = initialY,
        targetValue = initialY + rangeY,
        animationSpec = infiniteRepeatable(
            animation = tween(duration + 500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "y"
    )

    val rotation by infiniteTransition.animateFloat(
        initialValue = -10f,
        targetValue = 10f,
        animationSpec = infiniteRepeatable(
            animation = tween(duration / 2, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "rotation"
    )

    Text(
        text = emoji,
        fontSize = 65.sp,
        modifier = Modifier
            .offset(x = x.dp, y = y.dp)
            .graphicsLayer(rotationZ = rotation)
    )
}
