package com.example.appmascotas.data.repository

import android.content.Context
import com.example.appmascotas.data.dto.LoginClientRequest
import com.example.appmascotas.data.dto.LoginWalkerRequest
import com.example.appmascotas.data.dto.RegisterClientRequest
import com.example.appmascotas.data.dto.RegisterWalkerRequest
import com.example.appmascotas.data.remote.RetrofitIntance
import com.example.appmascotas.data.remote.RetrofitIntance.api
import com.example.appmascotas.data.storage.SessionStore
import com.example.appmascotas.data.storage.UserRole

class AuthRepository (context: Context){

    private val apiService = RetrofitIntance.api
    private val sessionStore = SessionStore(context)

    suspend fun loginOwner(email: String, password: String): Result<Unit> = runCatching {
        val res = apiService.clientLogin(LoginClientRequest(email, password))
        if (!res.isSuccessful) error("Login dueño: ${res.code()} ${res.message()}")

        val token = res.body()?.resolvedToken()
        if (token.isNullOrBlank()) error("Login dueño: token vacío")

        sessionStore.save(token, UserRole.OWNER)
    }
    suspend fun registerOwner(name: String, email: String, password: String): Result<Unit> = runCatching {
        val res = apiService.clientRegister(RegisterClientRequest(name, email, password))
        if (!res.isSuccessful) error("Registro dueño: ${res.code()} ${res.message()}")
    }

    suspend fun loginWalker(email: String, password: String): Result<Unit> = runCatching {
        val res = apiService.walkerLogin(LoginWalkerRequest(email, password))
        if (!res.isSuccessful) error("Login paseador: ${res.code()} ${res.message()}")

        val token = res.body()?.resolvedToken()
        if (token.isNullOrBlank()) error("Login paseador: token vacío")

        sessionStore.save(token, UserRole.WALKER)
    }

    suspend fun registerWalker(name: String, email: String, password: String, priceHour: String): Result<Unit> = runCatching {
        val res = apiService.walkerRegister(RegisterWalkerRequest(name, email, password, priceHour))
        if (!res.isSuccessful) error("Registro paseador: ${res.code()} ${res.message()}")
    }

    suspend fun logout() = sessionStore.clear()
}