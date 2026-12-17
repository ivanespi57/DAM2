package com.ivaespasi.ra2

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.ivaespasi.ra2.components.layouts.FormularioPadre
import com.ivaespasi.ra2.components.layouts.PedidoPadreComida
import com.ivaespasi.ra2.ui.theme.RA2Theme
import com.ivaespasi.ra2.up6.AppConParametros
import com.ivaespasi.ra2.up6.AppConRutasConstantes
import com.ivaespasi.ra2.up6.NavegacionBasica
import com.ivaespasi.ra2.up6.practica1.AppNavegacionLogin
import com.ivaespasi.ra2.up7.MiFAB
import com.ivaespasi.ra2.up7.MiModalDrawer
import com.ivaespasi.ra2.up7.MiNavigationBar
import com.ivaespasi.ra2.up7.MiTopAppBar
import kotlinx.coroutines.launch

//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContent {
//            RA2Theme {
//                //Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    //FormularioPadre(modifier = Modifier.fillMaxSize().padding(innerPadding))
//                    //PedidoPadreComida(modifier = Modifier.fillMaxSize().padding(innerPadding))
//                    //NavegacionBasica(modifier = Modifier.padding(innerPadding))
//                    //AppConParametros(modifier = Modifier.padding(innerPadding))
//                    //AppConRutasConstantes(modifier = Modifier.padding(innerPadding))
//                    //AppNavegacionLogin()
//                    //MiTopAppBar(modifier = Modifier.padding(innerPadding))
//                //}
//                Scaffold(modifier = Modifier.fillMaxSize(),
//                    topBar = {MiTopAppBar()}) { innerPadding ->
//                    Box(Modifier.padding(innerPadding).background(Color.Cyan).fillMaxSize(),
//                        contentAlignment = Alignment.Center)
//                    {
//                        Text("Esta es mi vista")
//                    }
//                }
//            }
//        }
//    }
//}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RA2Theme() {
                val scope = rememberCoroutineScope()
                val drawerEstado: DrawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
                val snackbarEstadoHost = remember { SnackbarHostState() }

                MiModalDrawer(drawerEstado) {
                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        topBar = { MiTopAppBar { scope.launch { drawerEstado.open() } } },
                        snackbarHost = { SnackbarHost(hostState = snackbarEstadoHost) },
                        floatingActionButton = { MiFAB() },
                        floatingActionButtonPosition = FabPosition.Start,
                        bottomBar = { MiNavigationBar() }
                    ) { innerPadding ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                                .background(Color.Cyan),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("Esta es mi vista", modifier = Modifier.clickable {
                                scope.launch {
                                    val result = snackbarEstadoHost.showSnackbar(
                                        message = "Mi corrutina",
                                        actionLabel = "Deshacer"
                                    )
                                    if (result == SnackbarResult.ActionPerformed) {
                                        // Se ha pulsado "Deshacer"
                                    } else {
                                        // No se ha pulsado "Deshacer"
                                    }
                                }
                            })
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    RA2Theme {
        Greeting("Android")
    }
}