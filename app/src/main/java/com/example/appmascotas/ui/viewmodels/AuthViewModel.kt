package com.example.appmascotas.ui.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.appmascotas.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class AuthUiState(
    val isLoading: Boolean = false,
    val error: String? = null
)

class AuthViewModel(app: Application) : AndroidViewModel(app) {

    private val repo = AuthRepository(app)

    private val _state = MutableStateFlow(AuthUiState())
    val state: StateFlow<AuthUiState> = _state

    fun loginOwner(email: String, password: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _state.value = AuthUiState(isLoading = true)
            repo.loginOwner(email, password)
                .onSuccess { _state.value = AuthUiState(); onSuccess() }
                .onFailure { _state.value = AuthUiState(error = it.message ?: "Error") }
        }
    }

    fun loginWalker(email: String, password: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _state.value = AuthUiState(isLoading = true)
            repo.loginWalker(email, password)
                .onSuccess { _state.value = AuthUiState(); onSuccess() }
                .onFailure { _state.value = AuthUiState(error = it.message ?: "Error") }
        }
    }

    fun registerOwner(name: String, email: String, password: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _state.value = AuthUiState(isLoading = true)
            repo.registerOwner(name, email, password)
                .onSuccess { _state.value = AuthUiState(); onSuccess() }
                .onFailure { _state.value = AuthUiState(error = it.message ?: "Error") }
        }
    }

    fun registerWalker(name: String, email: String, password: String, priceHour: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _state.value = AuthUiState(isLoading = true)
            repo.registerWalker(name, email, password, priceHour)
                .onSuccess { _state.value = AuthUiState(); onSuccess() }
                .onFailure { _state.value = AuthUiState(error = it.message ?: "Error") }
        }
    }

}