package com.upsjb.sesion07.vistasUI

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.upsjb.sesion07.componentes.BotonAtras
import com.upsjb.sesion07.componentes.BotonMenuInfantil

@Composable
fun PrincipalUI(
    navegarColores: () -> Unit,
    navegarFormas: () -> Unit,
    navegarNumeros: () -> Unit,
    navegarRegistro: () -> Unit,
    navegarLista: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE0F7FA)) // Celeste claro
    ) {
        // Decoración de Nubes
        Cloud(Modifier.align(Alignment.TopStart).padding(start = 40.dp, top = 60.dp))
        Cloud(Modifier.align(Alignment.TopEnd).padding(end = 20.dp, top = 100.dp))

        // Pasto Verde
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(Color(0xFF81C784))
                .align(Alignment.BottomCenter)
        )

        // Barra Superior
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BotonAtras { /* No-op */ }
            
            // Botón para ver Lista de Usuarios
            IconButton(
                onClick = navegarLista,
                modifier = Modifier
                    .size(48.dp)
                    .background(Color.White, CircleShape)
            ) {
                Icon(Icons.Default.AccountCircle, contentDescription = "Lista de Usuarios", tint = Color(0xFF9C27B0))
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 80.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "MUNDO DE COLORES,\nFORMAS Y NÚMEROS",
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF0288D1),
                textAlign = TextAlign.Center,
                lineHeight = 34.sp
            )

            Spacer(modifier = Modifier.height(30.dp))

            BotonMenuInfantil(
                texto = "¡COLORES!",
                colorFondo = Color(0xFFFF9800),
                onClick = navegarColores
            )
            
            Spacer(modifier = Modifier.height(12.dp))

            BotonMenuInfantil(
                texto = "¡FORMAS!",
                colorFondo = Color(0xFF2196F3),
                onClick = navegarFormas
            )

            Spacer(modifier = Modifier.height(12.dp))

            BotonMenuInfantil(
                texto = "¡NÚMEROS!",
                colorFondo = Color(0xFF4CAF50),
                onClick = navegarNumeros
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Botón llamativo para Registrarse
            Button(
                onClick = navegarRegistro,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE91E63)),
                shape = RoundedCornerShape(15.dp)
            ) {
                Icon(Icons.Default.Person, contentDescription = null, tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text("CREAR CUENTA", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }

        // Ilustraciones Inferiores
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(bottom = 30.dp, start = 20.dp, end = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Text("🦊", fontSize = 80.sp)
            Text("🐰", fontSize = 80.sp)
        }
    }
}

@Composable
fun Cloud(modifier: Modifier = Modifier) {
    Text("☁️", modifier = modifier, fontSize = 60.sp)
}
