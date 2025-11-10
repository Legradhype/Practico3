package com.example.practicoviajes.data.Api

import com.example.practicoviajes.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // Viajes
    @GET("trips")
    suspend fun getAllTrips(): Response<List<Viaje>>
    
    @GET("trips/{username}")
    suspend fun getUserTrips(@Path("username") username: String): Response<List<Viaje>>
    
    @GET("trips/{id}")
    suspend fun getTripById(@Path("id") id: Int): Response<Viaje>
    
    @POST("trips")
    suspend fun createTrip(@Body trip: CreateViajeRequest): Response<Viaje>
    
    @PUT("trips/{id}")
    suspend fun updateTrip(@Path("id") id: Int, @Body trip: CreateViajeRequest): Response<Viaje>
    
    @DELETE("trips/{id}")
    suspend fun deleteTrip(@Path("id") id: Int): Response<Unit>
    
    // Lugares
    @GET("places")
    suspend fun getAllPlaces(): Response<List<Lugar>>

    @GET("trips/{tripId}/places")
    suspend fun getPlacesByTrip(@Path("tripId") tripId: Int): Response<List<Lugar>>
    
    @GET("places/{id}")
    suspend fun getPlaceById(@Path("id") id: Int): Response<Lugar>
    
    @POST("places")
    suspend fun createPlace(@Body place: CreateLugarRequest): Response<Lugar>
    
    @PUT("places/{id}")
    suspend fun updatePlace(@Path("id") id: Int, @Body place: UpdateLugarRequest): Response<Lugar>
    
    @DELETE("places/{id}")
    suspend fun deletePlace(@Path("id") id: Int): Response<Unit>
}