package com.upsjb.sesion07.vistasUI

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.upsjb.sesion07.componentes.BarraApp
import com.upsjb.sesion07.componentes.BotonGN
import com.upsjb.sesion07.componentes.ColumnaGN
import com.upsjb.sesion07.componentes.DialogoGN
import com.upsjb.sesion07.datos.ListaUsuarios
import com.upsjb.sesion07.estilos.*

@Composable
fun DetalleUI(id: String, navegarMenu: () -> Unit, navegarInicio: () -> Unit) {
    val elemento = ListaUsuarios.find { ele -> ele.id == id }
    var mostrarConfirmacion by remember { mutableStateOf(false) }

    ColumnaGN(estilo = estiloPrincipal) {
        BarraApp(titulo = "Detalle del Usuario", estilo = estiloBarra)

        ColumnaGN(estilo = estiloColumnaRegistro) {
            Spacer(modifier = Modifier.height(20.dp))

            Box(
                modifier = Modifier
                    .size(140.dp)
                    .clip(CircleShape)
                    .border(4.dp, bordecolor, CircleShape)
                    .background(Color.White.copy(alpha = 0.3f)),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = elemento?.avatar,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize().clip(CircleShape)
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                DetalleSeparator()
                TextDetalle("Nombre: ${elemento?.nombre}")
                
                DetalleSeparator()
                TextDetalle("Usuario: ${elemento?.usuario}")
                
                DetalleSeparator()
                TextDetalle("Edad: ${elemento?.edad} años")
                
                DetalleSeparator()
                TextDetalle("ID: ${elemento?.id}")

                Spacer(modifier = Modifier
                    .fillMaxWidth()
                    .height(14.dp)
                    .background(Color(0xFF6A1B9A))
                )
            }

            Spacer(modifier = Modifier.height(30.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                BotonGN(
                    texto = "Regresar",
                    color = Color(0xFF32556E),
                    evento = { navegarMenu() }
                )
                BotonGN(
                    texto = "Inicio",
                    color = Color(0xFF32556E),
                    evento = { mostrarConfirmacion = true }
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }

    DialogoGN(
        verDialogo = mostrarConfirmacion,
        titulo = "Confirmación",
        mensaje = "Desea volver al inicio?",
        textoConfirmar = "Confirmar",
        textoCancelar = "Cancelar",
        eventoCancelar = { mostrarConfirmacion = false },
        eventoConfirmar = {
            mostrarConfirmacion = false
            navegarInicio()
        }
    )
}

@Composable
fun TextDetalle(texto: String) {
    Text(
        text = texto,
        fontSize = 18.sp,
        color = Color.Black,
        modifier = Modifier.padding(vertical = 12.dp),
        textAlign = TextAlign.Center,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun DetalleSeparator() {
    HorizontalDivider(
        modifier = Modifier.fillMaxWidth(),
        thickness = 2.dp,
        color = Color(0xFF6A1B9A).copy(alpha = 0.5f)
    )
}
