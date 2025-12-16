package com.example.appmascotas.data.dto.pets

data class CreatePetRequest(
    val name: String,
    val type: String,
    val notes: String? = null
)