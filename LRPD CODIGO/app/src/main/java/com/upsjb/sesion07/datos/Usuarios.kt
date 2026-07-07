package com.upsjb.sesion07.datos

import androidx.compose.runtime.mutableStateListOf
import java.util.UUID

data class Usuarios(
    var id: String = UUID.randomUUID().toString(),
    var nombre: String,
    var dni: String,
    var usuario: String,
    var contrasena: String,
    var edad: Int,
    var avatar: String,
)

var ListaUsuarios = mutableStateListOf<Usuarios>()
