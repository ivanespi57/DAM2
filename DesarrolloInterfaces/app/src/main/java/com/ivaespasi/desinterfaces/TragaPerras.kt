package com.ivaespasi.desinterfaces

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun tragaPerras(modifier: Modifier){
    var resultado1 by remember { mutableStateOf(1) }
    var resultado2 by remember { mutableStateOf(2) }
    var resultado3 by remember { mutableStateOf(3) }
    val image1 = when(resultado1){
        1 -> R.drawable.limon
        2 -> R.drawable.naranja
        3 -> R.drawable.cereza
        4 -> R.drawable.estrella
        else -> R.drawable.siete
    }
    val image2 = when(resultado2){
        1 -> R.drawable.limon
        2 -> R.drawable.naranja
        3 -> R.drawable.cereza
        4 -> R.drawable.estrella
        else -> R.drawable.siete
    }
    val image3 = when(resultado3){
        1 -> R.drawable.limon
        2 -> R.drawable.naranja
        3 -> R.drawable.cereza
        4 -> R.drawable.estrella
        else -> R.drawable.siete
    }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(image1),
                contentDescription = "dado 1",
                modifier = Modifier.size(100.dp)
            )
            Spacer(modifier = Modifier.width(20.dp))
            Image(
                painter = painterResource(image2),
                contentDescription = "dado 1",
                modifier = Modifier.size(100.dp)
            )
            Spacer(modifier = Modifier.width(20.dp))
            Image(
                painter = painterResource(image3),
                contentDescription = "dado 1",
                modifier = Modifier.size(100.dp)
            )
        }

        Button(onClick = {
            resultado1 = (1 .. 5).random()
            resultado2 = (1 .. 5).random()
            resultado3 = (1 .. 5).random()
        }) {
            Text("Tirar")
        }
        Spacer(modifier = Modifier.height(25.dp))
        if (resultado1 == resultado2 && resultado2 == resultado3){
            Text("¡PREMIO!", fontWeight = FontWeight.Bold, fontSize = 40.sp)
        }else{
            Text("Tira otra vez")
        }
    }
}