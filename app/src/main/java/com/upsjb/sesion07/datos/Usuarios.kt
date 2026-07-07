package com.upsjb.sesion07.datos

import androidx.compose.runtime.mutableStateListOf
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "usuarios")
data class Usuarios(
    @PrimaryKey
    var id: String = UUID.randomUUID().toString(),
    var nombre: String,
    var dni: String,
    var usuario: String,
    var contrasena: String,
    var edad: Int,
    var avatar: String,
)

var ListaUsuarios = mutableStateListOf<Usuarios>()
