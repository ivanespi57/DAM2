package com.ivaespasi.ra2.up7

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.ivaespasi.ra2.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MiTopAppBar(modifier: Modifier = Modifier) {
    TopAppBar(
        title = { Text("Mi App") },
        navigationIcon = {
            Icon(painter = painterResource(R.drawable.emoji_persona_saludando),
                contentDescription = null
            )
        }
        ,
        actions = {
            Icon(
                painter = painterResource(R.drawable.emoji_persona_saludando),
                contentDescription = null
            )
            Icon(
                painter = painterResource(R.drawable.emoji_persona_saludando),
                contentDescription = null,
                tint = Color.White
            )
            Icon(
                painter = painterResource(R.drawable.emoji_persona_saludando),
                contentDescription = null
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.Gray,
            titleContentColor = Color.White,
            navigationIconContentColor = Color.White,
            actionIconContentColor = Color.White,
            scrolledContainerColor = Color.Black
        )
    )
}