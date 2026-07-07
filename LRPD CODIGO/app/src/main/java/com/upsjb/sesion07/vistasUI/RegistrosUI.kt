package com.upsjb.sesion07.vistasUI

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.upsjb.sesion07.componentes.*
import com.upsjb.sesion07.datos.Usuarios
import com.upsjb.sesion07.datos.ListaUsuarios
import com.upsjb.sesion07.estilos.*
import net.datafaker.Faker
import java.util.Locale

@Composable
fun RegistrosUI(navegarMenu: () -> Unit, navegarInicio: () -> Unit) {
    var nombre by remember { mutableStateOf("") }
    var dni by remember { mutableStateOf("") }
    var usuario by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var confirmarContrasena by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf("") }
    var avatar by remember { mutableStateOf("") }
    var mensajeError by remember { mutableStateOf("") }

    var mostrarConfirmacion by remember { mutableStateOf(false) }
    var mostrarConfirmacionInicio by remember { mutableStateOf(false) }
    var mostrarErrorLimite by remember { mutableStateOf(false) }

    val datoFaker = Faker(Locale.of("es-PE"))

    ColumnaGN(estilo = estiloPrincipal) {
        BarraApp(titulo = "Registro de Usuario", estilo = estiloBarra)

        ColumnaGN(estilo = estiloColumnaRegistro) {
            Spacer(modifier = alto10)
            
            CajaGN(estilo = estiloAvatarRegistro) {
                if (avatar.isNotEmpty()) {
                    AvatarImagen(url = avatar)
                }
            }

            Spacer(modifier = alto15)

            CajaTextoGN(valor = nombre, etiqueta = "Nombre Completo", evento = { nombre = it })
            CajaNumericaGN(valor = dni, etiqueta = "DNI", evento = { dni = it })
            CajaTextoGN(valor = usuario, etiqueta = "Nombre de Usuario", evento = { usuario = it })
            CajaPasswordGN(valor = contrasena, etiqueta = "Contraseña", evento = { contrasena = it })
            CajaPasswordGN(valor = confirmarContrasena, etiqueta = "Confirmar Contraseña", evento = { confirmarContrasena = it })
            CajaNumericaGN(valor = edad, etiqueta = "Edad", evento = { edad = it })

            if (mensajeError.isNotEmpty()) {
                Text(
                    text = mensajeError,
                    color = Color.Red,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 10.dp)
                )
            }

            Spacer(modifier = alto20)

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                BotonGN(
                    texto = "Aleatorio", 
                    color = colorBotonPrimario,
                    evento = {
                        nombre = datoFaker.name().fullName()
                        dni = datoFaker.number().digits(8)
                        usuario = datoFaker.name().username()
                        contrasena = "123456"
                        confirmarContrasena = "123456"
                        edad = datoFaker.number().numberBetween(3, 10).toString()
                        avatar = "https://robohash.org/${datoFaker.number().digits(5)}.png?set=set1"
                        mensajeError = ""
                    }
                )
                BotonGN(
                    texto = "Registrar",
                    color = colorBotonPrimario,
                    evento = { 
                        if (ListaUsuarios.size >= 10) {
                            mostrarErrorLimite = true
                        } else if (nombre.isEmpty() || dni.isEmpty() || usuario.isEmpty() || contrasena.isEmpty() || edad.isEmpty()) {
                            mensajeError = "Todos los campos son obligatorios"
                        } else if (edad.toIntOrNull() == null || edad.toInt() <= 0) {
                            mensajeError = "La edad debe ser mayor a cero"
                        } else if (contrasena != confirmarContrasena) {
                            mensajeError = "Las contraseñas no coinciden"
                        } else {
                            mensajeError = ""
                            mostrarConfirmacion = true
                        }
                    }
                )
            }
            Spacer(modifier = alto15)
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { mostrarConfirmacionInicio = true },
            colors = ButtonDefaults.buttonColors(containerColor = colorBotonSecundario),
            shape = RoundedCornerShape(25.dp),
            modifier = estiloBotonInicio
        ) {
            Text(text = "Inicio", color = Color.White, fontWeight = FontWeight.Bold)
        }
    }

    DialogoGN(
        verDialogo = mostrarConfirmacionInicio,
        titulo = "Confirmación",
        mensaje = "¿Desea volver al inicio?",
        textoConfirmar = "Confirmar",
        textoCancelar = "Cancelar",
        eventoCancelar = { mostrarConfirmacionInicio = false },
        eventoConfirmar = {
            mostrarConfirmacionInicio = false
            navegarInicio()
        }
    )

    DialogoGN(
        verDialogo = mostrarErrorLimite,
        titulo = "Límite Alcanzado",
        mensaje = "No se puede exceder el máximo de 10 usuarios.",
        textoConfirmar = "Entendido",
        textoCancelar = "Cerrar",
        eventoCancelar = { mostrarErrorLimite = false },
        eventoConfirmar = { mostrarErrorLimite = false }
    )

    DialogoGN(
        verDialogo = mostrarConfirmacion,
        titulo = "Confirmación",
        mensaje = "¿Seguro de registrar este usuario?",
        textoConfirmar = "Confirmar",
        textoCancelar = "Cancelar",
        eventoCancelar = { mostrarConfirmacion = false },
        eventoConfirmar = {
            mostrarConfirmacion = false
            try {
                val edadInt = edad.toIntOrNull() ?: 0
                if (edadInt > 0) {
                    val nuevo = Usuarios(
                        nombre = nombre,
                        dni = dni,
                        usuario = usuario,
                        contrasena = contrasena,
                        edad = edadInt,
                        avatar = avatar 
                    )
                    ListaUsuarios.add(nuevo)
                    navegarInicio()
                } else {
                    mensajeError = "La edad debe ser mayor a cero"
                }
            } catch (e: Exception) { }
        }
    )
}
