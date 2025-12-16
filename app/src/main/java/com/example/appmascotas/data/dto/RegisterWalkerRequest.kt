package com.example.appmascotas.data.dto

import com.google.gson.annotations.SerializedName

data class RegisterWalkerRequest(
    val name: String,
    val email: String,
    val password: String,
    @SerializedName("price_hour")
    val priceHour: String
)