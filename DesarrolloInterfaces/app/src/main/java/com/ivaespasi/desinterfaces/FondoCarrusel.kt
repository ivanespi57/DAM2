package com.ivaespasi.desinterfaces

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ivaespasi.desinterfaces.ui.theme.Gris

@Composable
fun FilaCarrusel(fotos: List<Int>, haciaIzquierda: Boolean){
    val ancho = fotos.size * 192f // 180+12 = 192f

    val animacion = rememberInfiniteTransition(label = "fila")

    val x by animacion.animateFloat(
        initialValue = if (haciaIzquierda) 0f else -ancho,
        targetValue = if (haciaIzquierda) -ancho else 0f,
        animationSpec = infiniteRepeatable(
            tween( 15000, easing = LinearEasing )
        ),
        label = "x"
    )
    Column(
        verticalArrangement = Arrangement.Center
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .wrapContentWidth(Alignment.Start, unbounded = true)
                .offset(x=x.dp)
        ) {
            val car1 = (fotos + fotos + fotos).forEach { foto ->
                Image(
                    painter = painterResource(foto),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(180.dp)
                        .clip(RoundedCornerShape(16.dp))
                )
            }

        }
    }
}

@Composable
fun FondoCarrusel(fotos: List<Int>){
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        modifier = Modifier
            .fillMaxSize()
            .rotate(-20f)
            .scale(1.4f)
            .background(Color.Black)
    ) {
        FilaCarrusel(fotos, haciaIzquierda = true)
        FilaCarrusel(fotos, haciaIzquierda = false)
        FilaCarrusel(fotos, haciaIzquierda = true)
    }
}


@Composable
fun CajaLogin(modifier: Modifier) {
    var email by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .width(320.dp)
                .padding(15.dp)
                .background(
                    color = Color.White.copy(alpha = 0.94f),
                    shape = RoundedCornerShape(20.dp)
                )
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Inicia sesión",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(25.dp))

            Text(
                text = "Email",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 7.dp)
            )

            TextField(
                value = email,
                onValueChange = { email = it },
                placeholder = { Text("Introduce tu email") },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Gris,
                    unfocusedContainerColor = Gris,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "Contraseña",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 7.dp)
            )

            TextField(
                value = contrasena,
                onValueChange = { contrasena = it },
                placeholder = { Text("Introduce tu contraseña") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Gris,
                    unfocusedContainerColor = Gris,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(25.dp))

            Button(
                onClick = { },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Iniciar sesión",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FilaCarruselPreview(){
    FilaCarrusel(listOf(R.drawable.valencia,R.drawable.roma, R.drawable.paris, R.drawable.madrid), haciaIzquierda = true)
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FondoCarruselPreview(){
    FondoCarrusel(
        listOf(
            R.drawable.valencia,
            R.drawable.roma,
            R.drawable.paris,
            R.drawable.madrid
        )
    )
    CajaLogin(modifier = Modifier)
}