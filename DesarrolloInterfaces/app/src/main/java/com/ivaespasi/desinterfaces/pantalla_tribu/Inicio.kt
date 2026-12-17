package com.ivaespasi.desinterfaces.pantalla_tribu

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import com.ivaespasi.desinterfaces.CajaLogin
import com.ivaespasi.desinterfaces.FilaCarrusel
import com.ivaespasi.desinterfaces.FondoCarrusel
import com.ivaespasi.desinterfaces.R
import com.ivaespasi.desinterfaces.ui.theme.DesInterfacesTheme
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
fun PantallaLogin(){
    var email by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var verContrasena by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 56.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(112.dp))

        Image(
            painter = painterResource(id = R.drawable.logo_tribu),
            contentDescription = "Logo de Tribu",
            modifier = Modifier.size(129.dp)
        )
        Spacer(modifier = Modifier.height(10.dp))

        Text("TRIBU", fontSize = 24.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(55.dp))

        TextField(
            value = email,
            onValueChange = { email = it },
            placeholder = { Text("Email") },
            singleLine = true,
            shape = RoundedCornerShape(15.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Gris,
                unfocusedContainerColor = Gris,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            modifier = Modifier.fillMaxWidth().height(57.dp)
        )

        Spacer(modifier = Modifier.height(33.dp))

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
                        contentDescription = "Ver contraseña"
                    )
                }
            },
            shape = RoundedCornerShape(15.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Gris,
                unfocusedContainerColor = Gris,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            modifier = Modifier.fillMaxWidth().height(57.dp)
        )

        Spacer(modifier = Modifier.height(33.dp))

        Button(
            onClick = {},
            shape = RoundedCornerShape(15.dp),
        ) { }
    }
}

@Preview(showBackground = true, widthDp = 440, heightDp = 956)
@Composable
fun PantallaLoginPreview() {
    DesInterfacesTheme(darkTheme = false) {
        PantallaLogin()
    }
}

