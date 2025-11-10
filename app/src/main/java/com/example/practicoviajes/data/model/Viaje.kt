package com.example.practicoviajes.data.model

import com.google.gson.annotations.SerializedName

data class Viaje(
    val id: Int,
    val name: String,
    val username: String,
    val country: String,
    @SerializedName("created_at")
    val createdAt: String,
    @SerializedName("updated_at")
    val updatedAt: String
)

data class CreateViajeRequest(
    val name: String,
    val username: String,
    val country: String
)
