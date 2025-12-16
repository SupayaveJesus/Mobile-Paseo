package com.example.appmascotas.data.remote

import com.example.appmascotas.data.dto.AuthResponse
import com.example.appmascotas.data.dto.LoginClientRequest
import com.example.appmascotas.data.dto.LoginWalkerRequest
import com.example.appmascotas.data.dto.RegisterClientRequest
import com.example.appmascotas.data.dto.RegisterWalkerRequest
import com.example.appmascotas.data.dto.pets.CreatePetRequest
import com.example.appmascotas.data.dto.pets.UpdatePetRequest
import com.example.appmascotas.data.remote.dto.pets.PetDto
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Part
import retrofit2.http.Path


interface ApiService {

    @POST("auth/clientlogin")
    suspend fun clientLogin(@Body body: LoginClientRequest): Response<AuthResponse>

    @POST("auth/clientregister")
    suspend fun clientRegister(@Body body: RegisterClientRequest): Response<Unit>

    @POST("auth/walkerlogin")
    suspend fun walkerLogin(@Body body: LoginWalkerRequest): Response<AuthResponse>

    @POST("auth/walkerregister")
    suspend fun walkerRegister(@Body body: RegisterWalkerRequest): Response<Unit>


    // ===== PETS =====
    @GET("pets")
    suspend fun getPets(): Response<List<PetDto>>

    @POST("pets")
    suspend fun createPet(@Body body: CreatePetRequest): Response<PetDto>

    @PUT("pets/{id}")
    suspend fun updatePet(@Path("id") id: Int, @Body body: UpdatePetRequest): Response<PetDto>

    @DELETE("pets/{id}")
    suspend fun deletePet(@Path("id") id: Int): Response<Unit>

    @Multipart
    @POST("pets/{id}/photo")
    suspend fun uploadPetPhoto(
        @Path("id") id: Int,
        @Part photo: MultipartBody.Part
    ): Response<Unit>

}