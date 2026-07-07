package com.upsjb.sesion07.componentes

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.upsjb.sesion07.datos.Usuarios
import com.upsjb.sesion07.estilos.*

@Composable
fun CajaTextoGN(valor:String, etiqueta:String, evento:(String)->Unit) {
    OutlinedTextField(
        label={ Text(text = etiqueta) }, 
        value = valor,
        onValueChange = evento,
        modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 4.dp),
        shape = RoundedCornerShape(8.dp)
    )
}

@Composable
fun CajaNumericaGN(valor:String, etiqueta:String, evento:(String)->Unit) {
    OutlinedTextField(
        label={ Text(text = etiqueta) }, 
        value = valor,
        onValueChange = { if (it.all { char -> char.isDigit() }) evento(it) },
        modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 4.dp),
        shape = RoundedCornerShape(8.dp),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
    )
}

@Composable
fun CajaPasswordGN(valor:String, etiqueta:String, evento:(String)->Unit) {
    var visible by remember { mutableStateOf(false) }
    OutlinedTextField(
        label={ Text(text = etiqueta) }, 
        value = valor,
        onValueChange = evento,
        visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
        trailingIcon = {
            IconButton(onClick = { visible = !visible }, modifier = Modifier.size(30.dp)) {
                Text(text = if (visible) "👁️" else "🐻", fontSize = 18.sp)
            }
        },
        modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp, vertical = 4.dp),
        shape = RoundedCornerShape(8.dp)
    )
}

@Composable
fun BotonGN(texto:String, color: Color = MaterialTheme.colorScheme.primary, evento:() -> Unit) {
    Button(
        onClick = evento,
        colors = ButtonDefaults.buttonColors(containerColor = color),
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier.padding(horizontal = 10.dp).width(120.dp)
    ) {
        Text(text = texto, color = Color.White)
    }
}

@Composable
fun ColumnaGN(estilo: Modifier=Modifier,
              alineacionHorizontal: Alignment.Horizontal= Alignment.CenterHorizontally,
              contenido: @Composable ColumnScope.() -> Unit) {
    Column(modifier=estilo, content = contenido,
        horizontalAlignment = alineacionHorizontal)
}

@Composable
fun CajaGN(estilo: Modifier=Modifier,
           alineacion: Alignment= Alignment.Center,
           contenido: @Composable BoxScope.() -> Unit) {
    Box(modifier=estilo, content = contenido,
        contentAlignment = alineacion)
}

@Composable
fun FilaGN(estilo: Modifier=Modifier,
           alineacionVertical: Alignment.Vertical= Alignment.CenterVertically,
           alineacionHorizontal: Arrangement.Horizontal= Arrangement.Center,
           contenido: @Composable RowScope.() -> Unit) {
    Row (modifier=estilo, content = contenido,
        verticalAlignment = alineacionVertical,
        horizontalArrangement = alineacionHorizontal)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraApp(estilo: Modifier = Modifier, titulo:String) {
    CenterAlignedTopAppBar(title = { Text(text = titulo) },
        colors = TopAppBarDefaults.
        topAppBarColors(containerColor = Color.Transparent),
        modifier = estilo
    )
}

@Composable
fun BotonIconoGN(icono: ImageVector, color: Color, evento: () -> Unit) {
    Box(
        modifier = Modifier
            .size(50.dp) 
            .clip(CircleShape)
            .background(color)
            .clickable { evento() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icono,
            contentDescription = null,
            modifier = Modifier.size(30.dp), 
            tint = Color.White
        )
    }
}

@Composable
fun DialogoGN(
    verDialogo: Boolean,
    titulo: String,
    mensaje: String,
    textoConfirmar: String = "Confirmar",
    textoCancelar: String = "Cancelar",
    eventoCancelar: () -> Unit,
    eventoConfirmar: () -> Unit
) {
    if (verDialogo) {
        AlertDialog(
            title = { Text(text = titulo) },
            text = { Text(text = mensaje) },
            onDismissRequest = { eventoCancelar() },
            confirmButton = {
                TextButton(onClick = eventoConfirmar) {
                    Text(text = textoConfirmar)
                }
            },
            dismissButton = {
                TextButton(onClick = eventoCancelar) {
                    Text(text = textoCancelar, color = Color.Red)
                }
            }
        )
    }
}

@Composable
fun BotonFlotanteGN(
    estilo: Modifier = Modifier, 
    icono: ImageVector, 
    colorFondo: Color, 
    colorIcono: Color = Color.Black,
    evento: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ), label = "pulse"
    )

    FloatingActionButton(
        onClick = evento, 
        modifier = estilo.scale(scale), 
        containerColor = colorFondo,
        contentColor = colorIcono,
        shape = RoundedCornerShape(16.dp),
        elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 12.dp)
    ) {
        Icon(imageVector = icono, contentDescription = null, modifier = Modifier.size(32.dp))
    }
}

@Composable
fun ListaImagenesGN(elemento: Usuarios, evento: (String)-> Unit) {
    Box(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        AsyncImage(
            model = elemento.avatar, 
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = estiloImagenLista.clickable { evento(elemento.id) }
        )
    }
}

@Composable
fun AvatarImagen(url: String) {
    AsyncImage(
        model = url,
        contentDescription = null,
        modifier = Modifier.fillMaxSize().clip(CircleShape),
        contentScale = ContentScale.Crop
    )
}

@Composable
fun InfoRow(label: String, value: String) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            fontSize = 12.sp,
            color = colorGris,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = value,
            fontSize = 16.sp,
            color = colorTextoNegro,
            fontWeight = FontWeight.Normal
        )
    }
}

@Composable
fun BotonMenuInfantil(
    texto: String,
    colorFondo: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = colorFondo),
        shape = RoundedCornerShape(30.dp),
        modifier = modifier
            .fillMaxWidth()
            .height(80.dp)
            .padding(horizontal = 20.dp, vertical = 8.dp),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
    ) {
        Text(
            text = texto,
            fontSize = 28.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White
        )
    }
}

@Composable
fun BannerExcelente(aciertos: Int) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF4CAF50)),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Box(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "¡EXCELENTE! ¡$aciertos ACIERTOS!",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun BotonAtras(onClick: () -> Unit) {
    IconButton(
        onClick = onClick,
        modifier = Modifier
            .padding(16.dp)
            .size(48.dp)
            .background(Color.White.copy(alpha = 0.5f), CircleShape)
    ) {
        Icon(
            imageVector = androidx.compose.material.icons.Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Atrás",
            tint = Color(0xFF9C27B0)
        )
    }
}

@Composable
fun SeparadorGN(grosor: Int = 4, color: Color = Color(0xFFC2185B)) {
    HorizontalDivider(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 0.dp),
        thickness = grosor.dp,
        color = color
    )
}
