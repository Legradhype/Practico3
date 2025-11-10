package com.example.practicoviajes.data.model

import com.google.gson.annotations.SerializedName

data class Lugar(
    val id: Int,
    val name: String,
    val city: String,
    val description: String?,
    @SerializedName("image_url")
    val imageUrl: String?,
    val directions: String?,
    @SerializedName("time_to_spend")
    val timeToSpend: String?,
    val price: String?,
    @SerializedName("trip_id")
    val tripId: Int,
    @SerializedName("created_at")
    val createdAt: String,
    @SerializedName("updated_at")
    val updatedAt: String
)

data class CreateLugarRequest(
    val name: String,
    val city: String,
    val description: String? = null,
    @SerializedName("image_url")
    val imageUrl: String? = null,
    val directions: String? = null,
    @SerializedName("time_to_spend")
    val timeToSpend: String? = null,
    val price: String? = null,
    @SerializedName("trip_id")
    val tripId: Int
)

data class UpdateLugarRequest(
    val name: String,
    val city: String,
    val description: String? = null,
    @SerializedName("image_url")
    val imageUrl: String? = null,
    val directions: String? = null,
    @SerializedName("time_to_spend")
    val timeToSpend: String? = null,
    val price: String? = null
)
