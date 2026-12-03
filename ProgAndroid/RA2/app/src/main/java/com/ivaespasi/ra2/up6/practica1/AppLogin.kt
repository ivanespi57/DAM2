package com.ivaespasi.ra2.up6.practica1

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

sealed class Pantalla(val ruta: String) {
    object Home : Pantalla("home")
    object Perfil : Pantalla("perfil")
}

@Composable
fun AppNavegacionLogin() {
    val navController = rememberNavController()

    NavHost(navController, startDestination = Pantalla.Home.ruta) {
        composable(Pantalla.Home.ruta) { PantallaHome(navController) }
        composable(Pantalla.Perfil.ruta) { PantallaPerfil(navController) }
    }
}