package com.upsjb.sesion07.navegacion

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class RutasNav : NavKey {

    @Serializable
    data object Login : RutasNav()

    @Serializable
    data object Menu : RutasNav()

    @Serializable
    data object JuegoColores : RutasNav()

    @Serializable
    data object JuegoFormas : RutasNav()

    @Serializable
    data object JuegoNumeros : RutasNav()

    @Serializable
    data object Inicio : RutasNav()

    @Serializable
    data object Registro : RutasNav()

    @Serializable
    data object ListaUsuarios : RutasNav()

    @Serializable
    data class Detalle(val id: String) : RutasNav()
}
