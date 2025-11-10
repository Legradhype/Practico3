package com.example.practicoviajes.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.practicoviajes.data.model.Lugar
import com.example.practicoviajes.viewModels.PuntosViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VistaEditarPunto(
    placeId: Int,
    onBackClick: () -> Unit,
    onPlaceUpdated: (Lugar) -> Unit,
    viewModel: PuntosViewModel = viewModel()
) {
    val estaCargando by viewModel.estaCargando.collectAsState()
    val mensajeError by viewModel.mensajeError.collectAsState()
    val puntoModificado by viewModel.puntoModificado.collectAsState()

    val puntoActualState by viewModel.puntoActual.collectAsState()


    var isInitialized by rememberSaveable { mutableStateOf(false) }
    var nombreLugar by remember { mutableStateOf("") }
    var ciudadLugar by remember { mutableStateOf("") }
    var descripcionLugar by remember { mutableStateOf("") }
    var urlImagen by remember { mutableStateOf("") }
    var indicaciones by remember { mutableStateOf("") }
    var tiempoEstancia by remember { mutableStateOf("") }
    var precioLugar by remember { mutableStateOf("") }


    LaunchedEffect(placeId) {
        viewModel.obtenerPuntoPorId(placeId)
    }


    LaunchedEffect(puntoActualState) {
        puntoActualState?.let { lugar ->
            if (!isInitialized) {
                nombreLugar = lugar.name
                ciudadLugar = lugar.city
                descripcionLugar = lugar.description ?: ""
                urlImagen = lugar.imageUrl ?: ""
                indicaciones = lugar.directions ?: ""
                tiempoEstancia = lugar.timeToSpend ?: ""
                precioLugar = lugar.price ?: ""
                isInitialized = true
            }
        }
    }


    if (puntoActualState == null && !estaCargando && mensajeError == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Cargando datos del punto...") // O un spinner
        }
        LaunchedEffect(Unit) { viewModel.obtenerPuntoPorId(placeId) }
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.Edit,
                            contentDescription = null,
                            modifier = Modifier.padding(end = 8.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            "Modificar Punto",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Atrás")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.1f),
                            MaterialTheme.colorScheme.surface
                        )
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Header (Usamos el nombre del punto si está cargado)
                Column(
                    modifier = Modifier.padding(bottom = 8.dp)
                ) {
                    Text(
                        text = "Editar: ${puntoActualState?.name ?: "Punto"}",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Actualiza los datos del punto de interés",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = nombreLugar,
                    onValueChange = { nombreLugar = it },
                    label = { Text("Nombre del punto") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(2.dp, RoundedCornerShape(12.dp)),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    )
                )

                OutlinedTextField(
                    value = ciudadLugar,
                    onValueChange = { ciudadLugar = it },
                    label = { Text("Ciudad") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(2.dp, RoundedCornerShape(12.dp)),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    )
                )

                OutlinedTextField(
                    value = descripcionLugar,
                    onValueChange = { descripcionLugar = it },
                    label = { Text("Descripción") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(2.dp, RoundedCornerShape(12.dp)),
                    minLines = 2, maxLines = 4,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    )
                )

                OutlinedTextField(
                    value = urlImagen,
                    onValueChange = { urlImagen = it },
                    label = { Text("URL de imagen (opcional)") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(2.dp, RoundedCornerShape(12.dp)),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    )
                )

                OutlinedTextField(
                    value = indicaciones,
                    onValueChange = { indicaciones = it },
                    label = { Text("Cómo llegar") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(2.dp, RoundedCornerShape(12.dp)),
                    minLines = 2, maxLines = 3,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    )
                )

                OutlinedTextField(
                    value = tiempoEstancia,
                    onValueChange = { tiempoEstancia = it },
                    label = { Text("Tiempo estimado") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(2.dp, RoundedCornerShape(12.dp)),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    )
                )

                OutlinedTextField(
                    value = precioLugar,
                    onValueChange = { precioLugar = it },
                    label = { Text("Precio estimado") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(2.dp, RoundedCornerShape(12.dp)),
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    )
                )
                mensajeError?.let { errorMessage ->
                    Card( /* ... */ ) {
                        Text(text = errorMessage, /* ... */ )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))


                Button(
                    onClick = {
                        if (nombreLugar.isNotBlank() && ciudadLugar.isNotBlank()) {
                            viewModel.modificarPunto(
                                id = placeId, // ✅ Usamos el ID de la navegación
                                name = nombreLugar,
                                city = ciudadLugar,
                                description = descripcionLugar.takeIf { it.isNotBlank() },
                                imageUrl = urlImagen.takeIf { it.isNotBlank() },
                                directions = indicaciones.takeIf { it.isNotBlank() },
                                timeToSpend = tiempoEstancia.takeIf { it.isNotBlank() },
                                price = precioLugar.takeIf { it.isNotBlank() }
                            )
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .shadow(8.dp, RoundedCornerShape(16.dp)),
                    enabled = !estaCargando && nombreLugar.isNotBlank() && ciudadLugar.isNotBlank(),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        // containerColor = com.example.practicoviajes.ui.theme.ButtonSecondary
                    ),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 4.dp,
                        pressedElevation = 8.dp
                    )
                ) {
                    if (estaCargando) {
                        CircularProgressIndicator( /* ... */ )
                    } else {
                        Icon(Icons.Default.Save, contentDescription = null, modifier = Modifier.padding(end = 8.dp))
                        Text("Guardar Cambios", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
    LaunchedEffect(puntoModificado) {
        puntoModificado?.let {
            onPlaceUpdated(it)
        }
    }
}