package com.upsjb.sesion07.vistasUI

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.upsjb.sesion07.componentes.*
import com.upsjb.sesion07.datos.ListaUsuarios
import kotlinx.coroutines.delay
import kotlin.system.exitProcess

@Composable
fun LoginUI(navegarMenu: () -> Unit, navegarRegistro: () -> Unit) {
    var usuarioInput by remember { mutableStateOf("") }
    var passwordInput by remember { mutableStateOf("") }
    var intentos by remember { mutableIntStateOf(0) }
    var mensajeError by remember { mutableStateOf("") }
    var loginBloqueado by remember { mutableStateOf(false) }
    var segundosRestantes by remember { mutableIntStateOf(60) }
    val contexto = LocalContext.current

    val degradadoCuadro = Brush.linearGradient(
        colors = listOf(
            Color(0xFFFFF59D),
            Color(0xFF81D4FA),
            Color(0xFFF48FB1)
        )
    )

    LaunchedEffect(loginBloqueado) {
        if (loginBloqueado) {
            while (segundosRestantes > 0) {
                delay(1000)
                segundosRestantes--
            }
            val activity = (contexto as? Activity)
            activity?.finishAffinity() 
            exitProcess(0)
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFFE3F2FD))) {

        Text(text = "🌈", fontSize = 100.sp, modifier = Modifier.align(Alignment.TopCenter).padding(top = 10.dp))
        Text(text = "🐶", fontSize = 45.sp, modifier = Modifier.align(Alignment.TopStart).padding(25.dp))
        Text(text = "🐱", fontSize = 45.sp, modifier = Modifier.align(Alignment.TopEnd).padding(25.dp))

        Text(text = "🚀", fontSize = 50.sp, modifier = Modifier.align(Alignment.BottomStart).padding(start = 10.dp, bottom = 100.dp))
        Text(text = "🐘", fontSize = 50.sp, modifier = Modifier.align(Alignment.BottomEnd).padding(end = 10.dp, bottom = 100.dp))
        
        Text(text = "🎁", fontSize = 45.sp, modifier = Modifier.align(Alignment.BottomStart).padding(25.dp))
        Text(text = "🎈", fontSize = 45.sp, modifier = Modifier.align(Alignment.BottomEnd).padding(25.dp))

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Card(
                shape = RoundedCornerShape(30.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 15.dp),
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth(0.92f)
            ) {

                Box(modifier = Modifier.background(degradadoCuadro).padding(24.dp)) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        AsyncImage(
                            model = "https://robohash.org/divertido.png?set=set4",
                            contentDescription = "Animalito",
                            modifier = Modifier.size(80.dp)
                        )

                        Text(
                            text = "¡INGRESA A JUGAR!",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF880E4F)
                        )
                        
                        Spacer(modifier = Modifier.height(15.dp))


                        CajaTextoGN(
                            valor = usuarioInput,
                            etiqueta = "Tu Nombre de Usuario",
                            evento = { if (!loginBloqueado) usuarioInput = it }
                        )


                        CajaPasswordGN(
                            valor = passwordInput,
                            etiqueta = "Tu Clave Secreta",
                            evento = { if (!loginBloqueado) passwordInput = it }
                        )

                        if (mensajeError.isNotEmpty()) {
                            Text(
                                text = mensajeError,
                                color = if (loginBloqueado) Color.Black else Color.Red,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }

                        if (loginBloqueado) {
                            Text(
                                text = "Cerrando app en: $segundosRestantes",
                                color = Color.Red,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier.padding(top = 10.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(20.dp))


                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            BotonGN(
                                texto = "¡ENTRAR!",
                                color = if (loginBloqueado) Color.Gray else Color(0xFF43A047),
                                evento = {
                                    if (loginBloqueado) return@BotonGN

                                    if (usuarioInput.isBlank() || passwordInput.isBlank()) {
                                        mensajeError = "¡Faltan tus datos! 🖍️"
                                    } else {
                                        val usuarioEncontrado = ListaUsuarios.find { 
                                            it.usuario == usuarioInput && it.contrasena == passwordInput 
                                        }

                                        if (usuarioEncontrado != null) {
                                            navegarMenu()
                                        } else {
                                            intentos++
                                            if (intentos >= 2) {
                                                loginBloqueado = true
                                                mensajeError = "¡INTENTOS AGOTADOS! 🛑"
                                            } else {
                                                mensajeError = "¡Datos incorrectos! 1 oportunidad 🤔"
                                            }
                                        }
                                    }
                                }
                            )

                            BotonGN(
                                texto = "REGISTRO",
                                color = Color(0xFFD81B60),
                                evento = { if (!loginBloqueado) navegarRegistro() }
                            )
                        }
                    }
                }
            }
        }
    }
}
