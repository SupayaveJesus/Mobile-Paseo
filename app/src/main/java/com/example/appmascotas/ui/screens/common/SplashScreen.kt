package com.example.appmascotas.ui.screens.common

import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.example.appmascotas.data.storage.SessionStore
import com.example.appmascotas.data.storage.UserRole
import kotlinx.coroutines.flow.first

@Composable
fun SplashScreen(navController: NavController) {
    val context = LocalContext.current
    val store = remember { SessionStore(context) }

    LaunchedEffect(Unit) {
        val session = store.sessionFlow.first()

        if (session == null) {
            navController.navigate(NavScreens.ROLE.name) {
                popUpTo(NavScreens.SPLASH.name) { inclusive = true }
            }
        } else {
            val dest = when (session.role) {
                UserRole.OWNER -> NavScreens.OWNER_HOME.name
                UserRole.WALKER -> NavScreens.WALKER_HOME.name
            }
            navController.navigate(dest) {
                popUpTo(NavScreens.SPLASH.name) { inclusive = true }
            }
        }
    }

    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}