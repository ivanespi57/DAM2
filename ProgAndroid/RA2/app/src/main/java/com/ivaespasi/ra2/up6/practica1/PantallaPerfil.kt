package com.ivaespasi.ra2.up6.practica1

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

private val regexTexto = Regex("""^[A-Za-zÁÉÍÓÚÜáéíóúüÑñ]+( [A-Za-zÁÉÍÓÚÜáéíóúüÑñ]+)*$""")

// Correo: algo@dominio.ext
private val regexEmail = Regex("""^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$""")

// Teléfono español: 9 dígitos y empieza por 6, 7, 8 o 9
private val regexTelefono = Regex("""^[6-9][0-9]{8}$""")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaPerfil(navController: NavController) {
    var nombre by rememberSaveable { mutableStateOf("") }
    var apellidos by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var telefono by rememberSaveable { mutableStateOf("") }
    var mostrarErrores by rememberSaveable { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val errorNombre: String? = when {
        nombre.isBlank() -> "Campo obligatorio"
        !regexTexto.matches(nombre.trim()) -> "Solo letras y espacios"
        else -> null
    }
    val errorApellidos: String? = when {
        apellidos.isBlank() -> "Campo obligatorio"
        !regexTexto.matches(apellidos.trim()) -> "Solo letras y espacios"
        else -> null
    }
    val errorEmail: String? = when {
        email.isBlank() -> "Campo obligatorio"
        !regexEmail.matches(email.trim()) -> "Correo no válido (ej: nombre@correo.com)"
        else -> null
    }
    val errorTelefono: String? =
        if (telefono.isNotBlank() && !regexTelefono.matches(telefono.trim()))
            "Debe tener 9 dígitos y empezar por 6, 7, 8 o 9"
        else null

    val todoCorrecto = errorNombre == null &&
            errorApellidos == null &&
            errorEmail == null &&
            errorTelefono == null

    fun mostrarMensaje(texto: String) {
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(texto)
        }
    }

    fun intentarVolver() {
        if (todoCorrecto) {
            navController.popBackStack()
        } else {
            mostrarErrores = true
            mostrarMensaje("Corrige los campos marcados para poder salir")
        }
    }

    BackHandler { intentarVolver() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi perfil") },
                navigationIcon = {
                    TextButton(onClick = { intentarVolver() }) {
                        Text("Volver")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Información personal")

            Spacer(Modifier.height(24.dp))

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre *") },
                singleLine = true,
                isError = mostrarErrores && errorNombre != null,
                supportingText = {
                    if (mostrarErrores && errorNombre != null) Text(errorNombre)
                },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = apellidos,
                onValueChange = { apellidos = it },
                label = { Text("Apellidos *") },
                singleLine = true,
                isError = mostrarErrores && errorApellidos != null,
                supportingText = {
                    if (mostrarErrores && errorApellidos != null) Text(errorApellidos)
                },
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Correo electrónico *") },
                singleLine = true,
                isError = mostrarErrores && errorEmail != null,
                supportingText = {
                    if (mostrarErrores && errorEmail != null) Text(errorEmail)
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                ),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = telefono,
                onValueChange = { telefono = it },
                label = { Text("Teléfono") },
                singleLine = true,
                isError = mostrarErrores && errorTelefono != null,
                supportingText = {
                    if (mostrarErrores && errorTelefono != null) Text(errorTelefono)
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Phone,
                    imeAction = ImeAction.Next
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = {
                    if (todoCorrecto) {
                        mostrarErrores = false
                        mostrarMensaje("Información guardada correctamente")
                    } else {
                        mostrarErrores = true
                        mostrarMensaje("Revisa los campos marcados")
                    }
                },
                modifier = Modifier.fillMaxWidth().height(52.dp)
            ) {
                Text("Guardar")
            }
        }
    }
}