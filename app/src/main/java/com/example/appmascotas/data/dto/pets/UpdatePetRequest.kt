package com.example.appmascotas.data.dto.pets

class UpdatePetRequest (
    val name: String,
    val type: String,
    val notes: String? = null
)