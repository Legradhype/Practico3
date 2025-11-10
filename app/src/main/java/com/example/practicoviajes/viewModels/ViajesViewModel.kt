package com.example.practicoviajes.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practicoviajes.data.model.Viaje
import com.example.practicoviajes.data.repositories.DestinoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DestinosViewModel : ViewModel() {
    private val destinoRepository = DestinoRepository()

    private val _destinos = MutableStateFlow<List<Viaje>>(emptyList())
    val destinos: StateFlow<List<Viaje>> = _destinos.asStateFlow()

    private val _destinosUsuario = MutableStateFlow<List<Viaje>>(emptyList())
    val destinosUsuario: StateFlow<List<Viaje>> = _destinosUsuario.asStateFlow()
    private val _estaCargando = MutableStateFlow(false)
    val estaCargando: StateFlow<Boolean> = _estaCargando.asStateFlow()
    private val _mensajeError = MutableStateFlow<String?>(null)
    val mensajeError: StateFlow<String?> = _mensajeError.asStateFlow()
    private val _destinoCreado = MutableStateFlow<Viaje?>(null)
    val destinoCreado: StateFlow<Viaje?> = _destinoCreado.asStateFlow()

    init {
        obtenerTodosLosDestinos()
    }
    fun limpiarDestinoCreado() {
        _destinoCreado.value = null
    }

    fun obtenerTodosLosDestinos() {
        viewModelScope.launch {
            _estaCargando.value = true
            _mensajeError.value = null

            destinoRepository.obtenerTodosLosDestinos()
                .onSuccess { listaDestinos ->
                    _destinos.value = listaDestinos
                }
                .onFailure { exception ->
                    _mensajeError.value = exception.message ?: "Error al cargar destinos"
                }

            _estaCargando.value = false
        }
    }

    fun obtenerDestinosDelUsuario(username: String) {
        viewModelScope.launch {
            _estaCargando.value = true
            _mensajeError.value = null

            destinoRepository.obtenerDestinosDelUsuario(username)
                .onSuccess { listaDestinos ->
                    _destinosUsuario.value = listaDestinos
                }
                .onFailure { exception ->
                    _mensajeError.value =
                        exception.message ?: "Error al cargar destinos del usuario"
                }

            _estaCargando.value = false
        }
    }

    fun agregarDestino(name: String, country: String, username: String = "usuario") {
        viewModelScope.launch {
            _estaCargando.value = true
            _mensajeError.value = null

            destinoRepository.agregarDestino(name, country, username)
                .onSuccess { nuevoDestino ->
                    // Agregar el nuevo destino a la lista
                    _destinos.value = _destinos.value + nuevoDestino
                    _destinoCreado.value = nuevoDestino // ✅ Comunica el éxito aquí
                }
                .onFailure { exception ->
                    _mensajeError.value = exception.message ?: "Error al agregar destino"
                }

            _estaCargando.value = false
        }
    }

    fun borrarDestino(tripId: Int) {
        viewModelScope.launch {
            _estaCargando.value = true
            _mensajeError.value = null

            destinoRepository.borrarDestino(tripId)
                .onSuccess {
                    obtenerTodosLosDestinos()
                }
                .onFailure { exception ->
                    _mensajeError.value = exception.message ?: "Error al borrar destino"
                }

            _estaCargando.value = false
        }
    }

}