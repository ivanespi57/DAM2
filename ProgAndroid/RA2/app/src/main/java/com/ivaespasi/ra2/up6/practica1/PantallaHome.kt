package com.ivaespasi.ra2.up6.practica1

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun PantallaHome(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Bienvenido al inicio")
        Spacer(Modifier.height(16.dp))

        Button(onClick = { navController.navigate(Pantalla.Perfil.ruta) }) {
            Text("Ir al perfil")
        }
    }
}