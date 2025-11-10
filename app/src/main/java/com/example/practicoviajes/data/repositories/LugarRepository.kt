package com.example.practicoviajes.data.repositories

import com.example.practicoviajes.data.Api.RetrofitInstance
import com.example.practicoviajes.data.model.CreateLugarRequest
import com.example.practicoviajes.data.model.UpdateLugarRequest
import com.example.practicoviajes.data.model.Lugar
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class PuntoRepository {
    private val apiService = RetrofitInstance.apiService

    suspend fun obtenerPuntosPorDestino(tripId: Int): Result<List<Lugar>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getPlacesByTrip(tripId)
                if (response.isSuccessful) {
                    val puntos = response.body()
                    if (puntos != null) {
                        Result.success(puntos)
                    } else {
                        Result.failure(Exception("Lista de puntos vacía"))
                    }
                } else {
                    Result.failure(Exception("Error al obtener puntos: ${response.code()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    suspend fun obtenerPuntoPorId(id: Int): Result<Lugar> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getPlaceById(id)
                if (response.isSuccessful) {
                    val place = response.body()
                    if (place != null) {
                        Result.success(place)
                    } else {
                        Result.failure(Exception("Punto no encontrado"))
                    }
                } else {
                    Result.failure(Exception("Error al obtener punto: ${response.code()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
    suspend fun agregarPunto(
        tripId: Int,
        name: String,
        city: String,
        description: String? = null,
        imageUrl: String? = null,
        directions: String? = null,
        timeToSpend: String? = null,
        price: String? = null
    ): Result<Lugar> {
        return withContext(Dispatchers.IO) {
            try {
                val request = CreateLugarRequest(
                    name = name,
                    city = city,
                    description = description,
                    imageUrl = imageUrl,
                    directions = directions,
                    timeToSpend = timeToSpend,
                    price = price,
                    tripId = tripId
                )
                val response = apiService.createPlace(request)
                if (response.isSuccessful) {
                    val punto = response.body()
                    if (punto != null) {
                        Result.success(punto)
                    } else {
                        Result.failure(Exception("Error al agregar punto"))
                    }
                } else {
                    Result.failure(Exception("Error al agregar punto: ${response.code()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    suspend fun modificarPunto(
        id: Int,
        name: String,
        city: String,
        description: String? = null,
        imageUrl: String? = null,
        directions: String? = null,
        timeToSpend: String? = null,
        price: String? = null
    ): Result<Lugar> {
        return withContext(Dispatchers.IO) {
            try {
                val request = UpdateLugarRequest(
                    name = name,
                    city = city,
                    description = description,
                    imageUrl = imageUrl,
                    directions = directions,
                    timeToSpend = timeToSpend,
                    price = price
                )
                val response = apiService.updatePlace(id, request)
                if (response.isSuccessful) {
                    val punto = response.body()
                    if (punto != null) {
                        Result.success(punto)
                    } else {
                        Result.failure(Exception("Error al modificar punto"))
                    }
                } else {
                    Result.failure(Exception("Error al modificar punto: ${response.code()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    suspend fun borrarPunto(id: Int): Result<Unit> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.deletePlace(id)
                if (response.isSuccessful) {
                    Result.success(Unit)
                } else {
                    Result.failure(Exception("Error al borrar punto: ${response.code()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}
