package com.example.appmascotas.ui.screens.owner

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.appmascotas.data.remote.dto.pets.PetDto
import com.example.appmascotas.ui.viewmodels.PetsViewModel

@Composable
fun MyPetsScreen(vm: PetsViewModel = viewModel()) {
    val state by vm.state.collectAsState()

    var showForm by remember { mutableStateOf(false) }
    var editingPet by remember { mutableStateOf<PetDto?>(null) }

    LaunchedEffect(Unit) { vm.loadPets() }

    state.error?.let { msg ->
        AlertDialog(
            onDismissRequest = { vm.clearError() },
            confirmButton = {
                TextButton(onClick = { vm.clearError() }) { Text("OK") }
            },
            title = { Text("Error") },
            text = { Text(msg) }
        )
    }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Mis Mascotas", style = MaterialTheme.typography.headlineSmall)
            Button(onClick = { editingPet = null; showForm = true }) {
                Text("Agregar")
            }
        }

        Spacer(Modifier.height(12.dp))

        if (state.isLoading) {
            CircularProgressIndicator()
            Spacer(Modifier.height(12.dp))
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(state.pets) { pet ->
                PetCard(
                    pet = pet,
                    onEdit = { editingPet = pet; showForm = true },
                    onDelete = {
                        val id = pet.id ?: return@PetCard
                        vm.deletePet(id)
                    }
                )
            }
        }
    }

    if (showForm) {
        PetFormDialog(
            initial = editingPet,
            onDismiss = { showForm = false },
            onSave = { name, type, notes ->
                val id = editingPet?.id
                if (id == null) {
                    vm.createPet(name, type, notes) { showForm = false }
                } else {
                    vm.updatePet(id, name, type, notes) { showForm = false }
                }
            }
        )
    }
}

@Composable
private fun PetCard(
    pet: PetDto,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card {
        Column(Modifier.fillMaxWidth().padding(12.dp)) {
            Text(pet.name ?: "-", style = MaterialTheme.typography.titleMedium)
            Text("Tipo: ${pet.type ?: "-"}")
            if (!pet.notes.isNullOrBlank()) Text("Notas: ${pet.notes}")

            Spacer(Modifier.height(10.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onEdit) { Text("Editar") }
                TextButton(onClick = onDelete) { Text("Eliminar") }
            }
        }
    }
}

@Composable
private fun PetFormDialog(
    initial: PetDto?,
    onDismiss: () -> Unit,
    onSave: (name: String, type: String, notes: String?) -> Unit
) {
    var name by remember { mutableStateOf(initial?.name ?: "") }
    var type by remember { mutableStateOf(initial?.type ?: "") }
    var notes by remember { mutableStateOf(initial?.notes ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initial == null) "Agregar Mascota" else "Editar Mascota") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Nombre") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = type,
                    onValueChange = { type = it },
                    label = { Text("Tipo") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Notas") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(name.trim(), type.trim(), notes.takeIf { it.isNotBlank() }) },
                enabled = name.isNotBlank() && type.isNotBlank()
            ) { Text("Guardar") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}
