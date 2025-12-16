package com.example.appmascotas.ui.screens.walker

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.appmascotas.data.storage.SessionStore
import kotlinx.coroutines.launch

@Composable
fun WalkerHomeScreen(navController: NavController) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val store = SessionStore(context)

    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Bienvenido Paseador")
            Spacer(Modifier.height(16.dp))

            Button(onClick = {
                scope.launch {
                    store.clear()
                    navController.navigate(NavScreens.ROLE.name) {
                        popUpTo(navController.graph.id) { inclusive = true }
                    }
                }
            }) {
                Text("Cerrar sesión")
            }
        }
    }
}
