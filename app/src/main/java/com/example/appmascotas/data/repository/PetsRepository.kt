package com.example.appmascotas.data.repository

import com.example.appmascotas.data.dto.pets.CreatePetRequest
import com.example.appmascotas.data.dto.pets.UpdatePetRequest
import com.example.appmascotas.data.remote.RetrofitIntance
import com.example.appmascotas.data.remote.dto.pets.PetDto

class PetsRepository {
    private val api = RetrofitIntance.api

    suspend fun getPets(): Result<List<PetDto>> = runCatching {
        val res = api.getPets()
        if (!res.isSuccessful) error("GET /pets -> ${res.code()} ${res.message()}")
        res.body() ?: emptyList()
    }

    suspend fun createPet(req: CreatePetRequest): Result<PetDto> = runCatching {
        val res = api.createPet(req)
        if (!res.isSuccessful) error("POST /pets -> ${res.code()} ${res.message()}")
        res.body() ?: error("Respuesta vacía")
    }

    suspend fun updatePet(id: Int, req: UpdatePetRequest): Result<PetDto> = runCatching {
        val res = api.updatePet(id, req)
        if (!res.isSuccessful) error("PUT /pets/$id -> ${res.code()} ${res.message()}")
        res.body() ?: error("Respuesta vacía")
    }

    suspend fun deletePet(id: Int): Result<Unit> = runCatching {
        val res = api.deletePet(id)
        if (!res.isSuccessful) error("DELETE /pets/$id -> ${res.code()} ${res.message()}")
    }
}