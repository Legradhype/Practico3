package com.example.practicoviajes

import  android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.practicoviajes.ui.screens.*
import com.example.practicoviajes.ui.theme.PracticoViajesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticoViajesTheme {
                AplicacionViajes()
            }
        }
    }
}

@Composable
fun AplicacionViajes() {
    val controladorNavegacion = rememberNavController()
    var nombreUsuarioActual by remember { mutableStateOf<String?>(null) }

    NavHost(
        navController = controladorNavegacion,
        startDestination = "inicio"
    ) {
        composable("inicio") {
            VistaInicio(
                onLoginSuccess = { nombreUsuario ->
                    nombreUsuarioActual = nombreUsuario
                    controladorNavegacion.navigate("destinos")
                }
            )
        }
        composable("destinos") {
            VistaListaDestinos(
                currentUsername = nombreUsuarioActual ?: "",
                onTripClick = { destino ->
                    controladorNavegacion.navigate("detalle_destino/${destino.id}")
                },
                onMyTripsClick = {
                    controladorNavegacion.navigate("mis_destinos")
                },
                onCreateTripClick = {
                    controladorNavegacion.navigate("nuevo_destino")
                }
            )
        }

        composable("mis_destinos") {
            VistaMisDestinos(
                username = nombreUsuarioActual ?: "",
                onBackClick = {
                    controladorNavegacion.popBackStack()
                },
                onTripClick = { destino ->
                    controladorNavegacion.navigate("detalle_destino/${destino.id}")
                },
                onCreateTripClick = {
                    controladorNavegacion.navigate("nuevo_destino")
                }
            )
        }

        composable("nuevo_destino") {
            VistaNuevoDestino(
                username = nombreUsuarioActual ?: "usuario",
                onBackClick = {
                    controladorNavegacion.popBackStack()
                },
                onTripCreated = { destino ->
                    controladorNavegacion.popBackStack()
                }
            )
        }

        composable("detalle_destino/{destinoId}") { entradaNavegacion ->
            val idDestino = entradaNavegacion.arguments?.getString("destinoId")?.toIntOrNull() ?: 0


            VistaDetalleDestino(
                tripId = idDestino,
                currentUsername = nombreUsuarioActual ?: "",
                onBackClick = {
                    controladorNavegacion.popBackStack()
                },
                onPlaceClick = { punto ->
                    controladorNavegacion.navigate("detalle_punto/${punto.id}")
                },
                onAddPlaceClick = {
                    controladorNavegacion.navigate("nuevo_punto/$idDestino")
                }
            )
        }

        composable("nuevo_punto/{destinoId}") { entradaNavegacion ->
            val idDestino = entradaNavegacion.arguments?.getString("destinoId")?.toIntOrNull() ?: 0

            VistaNuevoPunto(
                tripId = idDestino,
                onBackClick = {
                    controladorNavegacion.popBackStack()
                },
                onPlaceCreated = { punto ->
                    controladorNavegacion.popBackStack()
                }
            )
        }
        composable("detalle_punto/{puntoId}") { entradaNavegacion ->
            val idPunto = entradaNavegacion.arguments?.getString("puntoId")?.toIntOrNull() ?: 0

            VistaDetallePunto(
                placeId = idPunto,
                canEdit = true,
                onBackClick = {
                    controladorNavegacion.popBackStack()
                },
                onEditClick = {
                    controladorNavegacion.navigate("modificar_punto/$idPunto")
                }
            )
        }
        composable("modificar_punto/{puntoId}") { entradaNavegacion ->
            val idPunto = entradaNavegacion.arguments?.getString("puntoId")?.toIntOrNull() ?: 0

            VistaEditarPunto(
                placeId = idPunto,
                onBackClick = {
                    controladorNavegacion.popBackStack()
                },
                onPlaceUpdated = { punto ->
                    controladorNavegacion.popBackStack()
                }
            )
        }
    }
}