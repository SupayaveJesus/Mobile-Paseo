package com.example.appmascotas.data.dto

import com.google.gson.annotations.SerializedName

data class AuthResponse(
    @SerializedName("access_token")
    val accessToken: String? = null,

    @SerializedName("token")
    val token: String? = null
) {
    fun resolvedToken(): String? = accessToken ?: token
}