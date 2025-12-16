package com.example.appmascotas.ui.screens.common


import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun RoleSelectorScreen(onOwner: () -> Unit, onWalker: () -> Unit) {
    Column {
        Text("Elige tu rol")
        Button(onClick = onOwner) { Text("Soy Dueño") }
        Button(onClick = onWalker) { Text("Soy Paseador") }
    }
}
