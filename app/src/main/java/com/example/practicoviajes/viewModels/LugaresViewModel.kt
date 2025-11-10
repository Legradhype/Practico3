package com.example.practicoviajes.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practicoviajes.data.model.Lugar
import com.example.practicoviajes.data.repositories.PuntoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PuntosViewModel(
    private val puntoRepository: PuntoRepository = PuntoRepository()
) : ViewModel() {
    
    private val _puntos = MutableStateFlow<List<Lugar>>(emptyList())
    val puntos: StateFlow<List<Lugar>> = _puntos.asStateFlow()
    
    private val _puntoActual = MutableStateFlow<Lugar?>(null)
    val puntoActual: StateFlow<Lugar?> = _puntoActual.asStateFlow()
    
    private val _estaCargando = MutableStateFlow(false)
    val estaCargando: StateFlow<Boolean> = _estaCargando.asStateFlow()
    
    private val _mensajeError = MutableStateFlow<String?>(null)
    val mensajeError: StateFlow<String?> = _mensajeError.asStateFlow()
    
    private val _puntoCreado = MutableStateFlow<Lugar?>(null)
    val puntoCreado: StateFlow<Lugar?> = _puntoCreado.asStateFlow()
    
    private val _puntoModificado = MutableStateFlow<Lugar?>(null)
    val puntoModificado: StateFlow<Lugar?> = _puntoModificado.asStateFlow()
    
    fun obtenerPuntosPorDestino(tripId: Int) {
        viewModelScope.launch {
            _estaCargando.value = true
            _mensajeError.value = null
            
            puntoRepository.obtenerPuntosPorDestino(tripId)
                .onSuccess { puntos ->
                    _puntos.value = puntos
                }
                .onFailure { exception ->
                    _mensajeError.value = exception.message ?: "Error al cargar puntos"
                }
            
            _estaCargando.value = false
        }
    }
    
    fun obtenerPuntoPorId(placeId: Int) {
        viewModelScope.launch {
            _estaCargando.value = true
            _mensajeError.value = null
            
            puntoRepository.obtenerPuntoPorId(placeId)
                .onSuccess { punto ->
                    _puntoActual.value = punto
                }
                .onFailure { exception ->
                    _mensajeError.value = exception.message ?: "Error al cargar punto"
                }
            
            _estaCargando.value = false
        }
    }
    
    fun agregarPunto(
        tripId: Int,
        name: String,
        city: String,
        description: String? = null,
        imageUrl: String? = null,
        directions: String? = null,
        timeToSpend: String? = null,
        price: String? = null
    ) {
        viewModelScope.launch {
            _estaCargando.value = true
            _mensajeError.value = null
            
            puntoRepository.agregarPunto(
                tripId = tripId,
                name = name,
                city = city,
                description = description,
                imageUrl = imageUrl,
                directions = directions,
                timeToSpend = timeToSpend,
                price = price
            )
                .onSuccess { nuevoPunto ->
                    _puntoCreado.value = nuevoPunto
                    // Actualizar la lista de puntos
                    _puntos.value = _puntos.value + nuevoPunto
                }
                .onFailure { exception ->
                    _mensajeError.value = exception.message ?: "Error al agregar punto"
                }
            
            _estaCargando.value = false
        }
    }
    
    fun modificarPunto(
        id: Int,
        name: String,
        city: String,
        description: String? = null,
        imageUrl: String? = null,
        directions: String? = null,
        timeToSpend: String? = null,
        price: String? = null
    ) {
        viewModelScope.launch {
            _estaCargando.value = true
            _mensajeError.value = null
            
            puntoRepository.modificarPunto(
                id = id,
                name = name,
                city = city,
                description = description,
                imageUrl = imageUrl,
                directions = directions,
                timeToSpend = timeToSpend,
                price = price
            )
                .onSuccess { puntoModificado ->
                    _puntoModificado.value = puntoModificado
                    // Actualizar la lista de puntos
                    _puntos.value = _puntos.value.map { punto ->
                        if (punto.id == id) puntoModificado else punto
                    }
                    // Actualizar el punto actual si es el mismo
                    if (_puntoActual.value?.id == id) {
                        _puntoActual.value = puntoModificado
                    }
                }
                .onFailure { exception ->
                    _mensajeError.value = exception.message ?: "Error al modificar punto"
                }
            
            _estaCargando.value = false
        }
    }
    
    fun borrarPunto(placeId: Int) {
        viewModelScope.launch {
            _estaCargando.value = true
            _mensajeError.value = null
            
            puntoRepository.borrarPunto(placeId)
                .onSuccess {
                    // Remover de la lista
                    _puntos.value = _puntos.value.filter { it.id != placeId }
                }
                .onFailure { exception ->
                    _mensajeError.value = exception.message ?: "Error al borrar punto"
                }
            
            _estaCargando.value = false
        }
    }
}