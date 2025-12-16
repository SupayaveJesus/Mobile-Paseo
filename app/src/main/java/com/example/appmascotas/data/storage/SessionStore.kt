package com.example.appmascotas.data.storage

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "session_store")

enum class UserRole { OWNER, WALKER }

data class Session(val token: String, val role: UserRole)

class SessionStore(private val context: Context) {

    private val KEY_TOKEN = stringPreferencesKey("token")
    private val KEY_ROLE = stringPreferencesKey("role")

    val sessionFlow: Flow<Session?> = context.dataStore.data.map { prefs ->
        val token = prefs[KEY_TOKEN]
        val role = prefs[KEY_ROLE]
        if (token.isNullOrBlank() || role.isNullOrBlank()) null
        else Session(token, UserRole.valueOf(role))
    }

    suspend fun save(token: String, role: UserRole) {
        context.dataStore.edit { prefs ->
            prefs[KEY_TOKEN] = token
            prefs[KEY_ROLE] = role.name
        }
    }

    suspend fun clear() {
        context.dataStore.edit { it.clear() }
    }
}