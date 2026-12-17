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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ivaespasi.desinterfaces.ui.theme.DesInterfacesTheme
import com.ivaespasi.desinterfaces.ui.theme.Gris
import com.ivaespasi.desinterfaces.ui.theme.Texto

@Composable
fun FilaCarrusel(fotos: List<Int>, haciaIzquierda: Boolean) {
    val ancho = fotos.size * 192f // 180+12 = 192f

    val animacion = rememberInfiniteTransition(label = "fila")

    val x by animacion.animateFloat(
        initialValue = if (haciaIzquierda) 0f else -ancho,
        targetValue = if (haciaIzquierda) -ancho else 0f,
        animationSpec = infiniteRepeatable(
            tween(15000, easing = LinearEasing)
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
                .offset(x = x.dp)
        ) {
            (fotos + fotos + fotos).forEach { foto ->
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
fun FondoCarrusel(fotos: List<Int>) {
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
    var verContrasena by remember { mutableStateOf(false) }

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
            Image(
                painter = painterResource(id = R.drawable.logo_tribu),
                contentDescription = "Logo de Tribu",
                modifier = Modifier.size(90.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "TRIBU",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Texto
            )

            Spacer(modifier = Modifier.height(20.dp))

            TextField(
                value = email,
                onValueChange = { email = it },
                placeholder = { Text("Email") },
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

            TextField(
                value = contrasena,
                onValueChange = { contrasena = it },
                placeholder = { Text("Contraseña") },
                singleLine = true,
                visualTransformation = if (verContrasena) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },
                trailingIcon = {
                    IconButton(onClick = { verContrasena = !verContrasena }) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_ojo),
                            contentDescription = "Ver contraseña",
                            Modifier.size(24.dp)
                        )
                    }
                },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Gris,
                    unfocusedContainerColor = Gris,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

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
                    fontWeight = FontWeight.Bold,
                    color = Texto
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(text = "¿No tienes cuenta? Regístrate", fontSize = 14.sp, color = Texto)

            Spacer(modifier = Modifier.height(12.dp))

            Text(text = "o continua con:", fontSize = 14.sp, color = Texto)

            Spacer(modifier = Modifier.height(14.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(40.dp)) {
                Box(modifier = Modifier.size(55.dp).background(Gris, CircleShape))
                Box(modifier = Modifier.size(55.dp).background(Gris, CircleShape))
            }
        }
    }
}

@Composable
fun PantallaLogin() {
    val fotos = listOf(
        R.drawable.valencia,
        R.drawable.roma,
        R.drawable.paris,
        R.drawable.madrid
    )

    Box(modifier = Modifier.fillMaxSize()) {
        FondoCarrusel(fotos)
        CajaLogin(modifier = Modifier)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FilaCarruselPreview() {
    FilaCarrusel(
        listOf(
            R.drawable.valencia,
            R.drawable.roma,
            R.drawable.paris,
            R.drawable.madrid
        ),
        haciaIzquierda = true
    )
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaLoginPreview() {
    DesInterfacesTheme(darkTheme = false) {
        PantallaLogin()
    }
}