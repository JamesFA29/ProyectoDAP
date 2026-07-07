package com.upsjb.sesion07.vistasUI

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.upsjb.sesion07.componentes.*
import com.upsjb.sesion07.datos.ListaUsuarios
import com.upsjb.sesion07.estilos.*

@Composable
fun ListaUsuariosUI(navegarDetalle: (String) -> Unit, navegarAtras: () -> Unit) {
    ColumnaGN(estilo = estiloPrincipal) {
        BarraApp(titulo = "CUENTAS CREADAS", estilo = estiloBarra)
        
        Spacer(modifier = alto10)

        Box(modifier = estiloGrid) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = estiloGrid,
                contentPadding = PaddingValues(10.dp),
                verticalArrangement = Arrangement.spacedBy(15.dp),
                horizontalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                items(ListaUsuarios.toList(), key = { it.id }) { usuario ->
                    Card(
                        modifier = Modifier.fillMaxWidth().height(150.dp),
                        onClick = { navegarDetalle(usuario.id) },
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.8f))
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Box(modifier = Modifier.size(80.dp)) {
                                AvatarImagen(url = usuario.avatar)
                            }
                            Text(text = usuario.nombre, fontWeight = FontWeight.Bold, maxLines = 1)
                            Text(text = "@${usuario.usuario}", fontSize = 12.sp, color = Color.Gray)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))
        
        BotonGN(texto = "Volver", color = colorBotonSecundario, evento = navegarAtras)
        Spacer(modifier = Modifier.height(20.dp))
    }
}
