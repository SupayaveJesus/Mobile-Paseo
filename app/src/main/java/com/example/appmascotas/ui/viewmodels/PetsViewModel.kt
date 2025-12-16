package com.example.appmascotas.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appmascotas.data.dto.pets.CreatePetRequest
import com.example.appmascotas.data.dto.pets.UpdatePetRequest
import com.example.appmascotas.data.remote.dto.pets.PetDto
import com.example.appmascotas.data.repository.PetsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
data class PetsUiState(
    val isLoading: Boolean = false,
    val pets: List<PetDto> = emptyList(),
    val error: String? = null
)

class PetsViewModel : ViewModel() {

    private val repo = PetsRepository()

    private val _state = MutableStateFlow(PetsUiState())
    val state: StateFlow<PetsUiState> = _state

    fun loadPets() {
        viewModelScope.launch {
            _state.value = PetsUiState(isLoading = true)
            repo.getPets()
                .onSuccess { _state.value = PetsUiState(pets = it) }
                .onFailure { _state.value = PetsUiState(error = it.message ?: "Error") }
        }
    }

    fun createPet(name: String, type: String, notes: String?, onDone: () -> Unit) {
        viewModelScope.launch {
            repo.createPet(CreatePetRequest(name, type, notes))
                .onSuccess { loadPets(); onDone() }
                .onFailure { _state.value = _state.value.copy(error = it.message ?: "Error") }
        }
    }

    fun updatePet(id: Int, name: String, type: String, notes: String?, onDone: () -> Unit) {
        viewModelScope.launch {
            repo.updatePet(id, UpdatePetRequest(name, type, notes))
                .onSuccess { loadPets(); onDone() }
                .onFailure { _state.value = _state.value.copy(error = it.message ?: "Error") }
        }
    }

    fun deletePet(id: Int) {
        viewModelScope.launch {
            repo.deletePet(id)
                .onSuccess { loadPets() }
                .onFailure { _state.value = _state.value.copy(error = it.message ?: "Error") }
        }
    }

    fun clearError() {
        _state.value = _state.value.copy(error = null)
    }
}
