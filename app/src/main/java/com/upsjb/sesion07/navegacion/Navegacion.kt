package com.upsjb.sesion07.navegacion

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.upsjb.sesion07.datos.AppDatabase
import com.upsjb.sesion07.datos.ListaUsuarios
import com.upsjb.sesion07.vistasUI.*

@Composable
fun Navegacion() {
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        AppDatabase.getDatabase(context).usuariosDao().obtenerTodosLosUsuarios().collect { users ->
            ListaUsuarios.clear()
            ListaUsuarios.addAll(users)
        }
    }

    // El flujo inicia en la Pantalla de Entrada (Inicio)
    val listaNav = rememberNavBackStack(RutasNav.Inicio)
    
    NavDisplay(
        backStack = listaNav,
        onBack = { if (listaNav.size > 1) listaNav.removeLastOrNull() },
        entryProvider = entryProvider {
            // Pantalla de Entrada
            entry<RutasNav.Inicio> {
                InicioUI(navegarLogin = { listaNav.add(RutasNav.Login) })
            }
            // Pantalla de Autenticación
            entry<RutasNav.Login> {
                LoginUI(
                    navegarMenu = { 
                        listaNav.removeLastOrNull() // Destruye ventana de Login
                        listaNav.add(RutasNav.Menu) 
                    },
                    navegarRegistro = { listaNav.add(RutasNav.Registro) }
                )
            }
            // Pantalla Principal / Menú
            entry<RutasNav.Menu> {
                PrincipalUI(
                    navegarColores = { listaNav.add(RutasNav.JuegoColores) },
                    navegarFormas = { listaNav.add(RutasNav.JuegoFormas) },
                    navegarNumeros = { listaNav.add(RutasNav.JuegoNumeros) },
                    navegarRegistro = { listaNav.add(RutasNav.Registro) },
                    navegarLista = { listaNav.add(RutasNav.ListaUsuarios) }
                )
            }
            entry<RutasNav.JuegoColores> {
                JuegoColoresUI(navController = { listaNav.removeLastOrNull() })
            }
            entry<RutasNav.JuegoFormas> {
                JuegoFormasUI(onBack = { listaNav.removeLastOrNull() })
            }
            entry<RutasNav.JuegoNumeros> {
                JuegoNumerosUI(onBack = { listaNav.removeLastOrNull() })
            }
            // Pantalla de Registro
            entry<RutasNav.Registro> {
                RegistrosUI(
                    navegarMenu = { listaNav.removeLastOrNull() },
                    navegarInicio = {
                        // Regresa a Pantalla de Entrada (Inicio) reiniciando el flujo
                        while (listaNav.size > 1) {
                            listaNav.removeLastOrNull()
                        }
                    }
                )
            }
            entry<RutasNav.ListaUsuarios> {
                ListaUsuariosUI(
                    navegarDetalle = { id -> listaNav.add(RutasNav.Detalle(id)) },
                    navegarAtras = { listaNav.removeLastOrNull() }
                )
            }
            entry<RutasNav.Detalle> {
                DetalleUI(
                    id = it.id,
                    navegarMenu = { listaNav.removeLastOrNull() },
                    navegarInicio = {
                        while (listaNav.size > 1) {
                            listaNav.removeLastOrNull()
                        }
                    }
                )
            }
        }
    )
}
