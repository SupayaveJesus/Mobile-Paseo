package com.example.appmascotas.data.remote

import okhttp3.logging.HttpLoggingInterceptor
import android.content.Context
import com.example.appmascotas.data.storage.SessionStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitIntance {

    private const val BASE_URL = "https://apimascotas.jmacboy.com/api/"

    private lateinit var appContext: Context
    fun init(context: Context) {
        appContext = context.applicationContext
    }

    val api: ApiService by lazy {
        val store = SessionStore(appContext)

        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val client = OkHttpClient.Builder()
            .addInterceptor { chain ->
                val original = chain.request()

                val session = runBlocking { store.sessionFlow.first() }
                val token = session?.token

                val requestWithAuth = if (!token.isNullOrBlank()) {
                    original.newBuilder()
                        .addHeader("Authorization", "Bearer $token")
                        .build()
                } else original

                chain.proceed(requestWithAuth)
            }
            .addInterceptor(logging)
            .build()

        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}