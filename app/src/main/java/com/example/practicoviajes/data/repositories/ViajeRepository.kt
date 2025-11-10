    package com.example.practicoviajes.data.repositories

    import com.example.practicoviajes.data.Api.ApiService
    import com.example.practicoviajes.data.Api.RetrofitInstance
    import com.example.practicoviajes.data.model.CreateViajeRequest
    import com.example.practicoviajes.data.model.Viaje
    import kotlinx.coroutines.Dispatchers
    import kotlinx.coroutines.withContext

    class DestinoRepository {
        private val apiService = RetrofitInstance.apiService

        suspend fun obtenerTodosLosDestinos(): Result<List<Viaje>> {
            return withContext(Dispatchers.IO) {
                try {
                    val response = apiService.getAllTrips()
                    if (response.isSuccessful) {
                        val destinos = response.body()
                        if (destinos != null) {
                            Result.success(destinos)
                        } else {
                            Result.failure(Exception("Lista de destinos vacía"))
                        }
                    } else {
                        Result.failure(Exception("Error al obtener destinos: ${response.code()}"))
                    }
                } catch (e: Exception) {
                    Result.failure(e)
                }
            }
        }

        suspend fun obtenerDestinosDelUsuario(username: String): Result<List<Viaje>> {
            return withContext(Dispatchers.IO) {
                try {
                    val response = apiService.getUserTrips(username)
                    if (response.isSuccessful) {
                        val destinos = response.body()
                        if (destinos != null) {
                            Result.success(destinos)
                        } else {
                            Result.failure(Exception("Lista de destinos del usuario vacía"))
                        }
                    } else {
                        Result.failure(Exception("Error al obtener destinos del usuario: ${response.code()}"))
                    }
                } catch (e: Exception) {
                    Result.failure(e)
                }
            }
        }

        suspend fun obtenerDestinoPorId(id: Int): Result<Viaje> {
            return withContext(Dispatchers.IO) {
                try {
                    val response = apiService.getTripById(id)
                    if (response.isSuccessful) {
                        val destino = response.body()
                        if (destino != null) {
                            Result.success(destino)
                        } else {
                            Result.failure(Exception("Destino no encontrado"))
                        }
                    } else {
                        Result.failure(Exception("Error al obtener destino: ${response.code()}"))
                    }
                } catch (e: Exception) {
                    Result.failure(e)
                }
            }
        }

        suspend fun agregarDestino(name: String, country: String, username: String = "usuario"): Result<Viaje> {
            return withContext(Dispatchers.IO) {
                try {
                    val response = apiService.createTrip(CreateViajeRequest(name, username, country))
                    if (response.isSuccessful) {
                        val destino = response.body()
                        if (destino != null) {
                            Result.success(destino)
                        } else {
                            Result.failure(Exception("Error al agregar destino"))
                        }
                    } else {
                        Result.failure(Exception("Error al agregar destino: ${response.code()}"))
                    }
                } catch (e: Exception) {
                    Result.failure(e)
                }
            }
        }

        suspend fun modificarDestino(id: Int, name: String, country: String, username: String = "usuario"): Result<Viaje> {
            return withContext(Dispatchers.IO) {
                try {
                    val response = apiService.updateTrip(id, CreateViajeRequest(name, username, country))
                    if (response.isSuccessful) {
                        val destino = response.body()
                        if (destino != null) {
                            Result.success(destino)
                        } else {
                            Result.failure(Exception("Error al modificar destino"))
                        }
                    } else {
                        Result.failure(Exception("Error al modificar destino: ${response.code()}"))
                    }
                } catch (e: Exception) {
                    Result.failure(e)
                }
            }
        }

        suspend fun borrarDestino(id: Int): Result<Unit> {
            return withContext(Dispatchers.IO) {
                try {
                    val response = apiService.deleteTrip(id)
                    if (response.isSuccessful) {
                        Result.success(Unit)
                    } else {
                        Result.failure(Exception("Error al borrar destino: ${response.code()}"))
                    }
                } catch (e: Exception) {
                    Result.failure(e)
                }
            }
        }
    }