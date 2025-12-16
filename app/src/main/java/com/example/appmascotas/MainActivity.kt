package com.example.appmascotas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.appmascotas.data.remote.RetrofitIntance
import com.example.appmascotas.ui.screens.common.RoleSelectorScreen
import com.example.appmascotas.ui.screens.common.SplashScreen
import com.example.appmascotas.ui.screens.owner.MyPetsScreen
import com.example.appmascotas.ui.screens.owner.OwnerHomeScreen
import com.example.appmascotas.ui.screens.owner.OwnerLoginScreen
import com.example.appmascotas.ui.screens.owner.OwnerRegisterScreen
import com.example.appmascotas.ui.screens.walker.WalkerHomeScreen
import com.example.appmascotas.ui.screens.walker.WalkerLoginScreen
import com.example.appmascotas.ui.screens.walker.WalkerRegisterScreen
import com.example.appmascotas.ui.viewmodels.AuthViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        RetrofitIntance.init(this)

        setContent {
            val navController = rememberNavController()
            val authVm: AuthViewModel = viewModel()

            NavHost(
                navController = navController,
                startDestination = NavScreens.SPLASH.name
            ) {

                composable(NavScreens.SPLASH.name) {
                    SplashScreen(navController = navController)
                }

                composable(NavScreens.ROLE.name) {
                    RoleSelectorScreen(
                        onOwner = { navController.navigate(NavScreens.OWNER_LOGIN.name) },
                        onWalker = { navController.navigate(NavScreens.WALKER_LOGIN.name) }
                    )
                }

                composable(NavScreens.OWNER_LOGIN.name) {
                    OwnerLoginScreen(
                        onSuccess = {
                            navController.navigate(NavScreens.OWNER_HOME.name) {
                                popUpTo(NavScreens.ROLE.name) { inclusive = true }
                            }
                        },
                        onGoRegister = { navController.navigate(NavScreens.OWNER_REGISTER.name) },
                        vm = authVm
                    )
                }

                composable(NavScreens.OWNER_REGISTER.name) {
                    OwnerRegisterScreen(
                        onRegisteredGoLogin = { navController.popBackStack() },
                        vm = authVm
                    )
                }

                composable(NavScreens.WALKER_LOGIN.name) {
                    WalkerLoginScreen(
                        onSuccess = {
                            navController.navigate(NavScreens.WALKER_HOME.name) {
                                popUpTo(NavScreens.ROLE.name) { inclusive = true }
                            }
                        },
                        onGoRegister = { navController.navigate(NavScreens.WALKER_REGISTER.name) },
                        vm = authVm
                    )
                }

                composable(NavScreens.WALKER_REGISTER.name) {
                    WalkerRegisterScreen(
                        onRegisteredGoLogin = { navController.popBackStack() },
                        vm = authVm
                    )
                }

                // ✅ HOMES
                composable(NavScreens.OWNER_HOME.name) { OwnerHomeScreen(navController) }
                composable(NavScreens.WALKER_HOME.name) { WalkerHomeScreen(navController) }

                // ✅ MIS MASCOTAS
                composable(NavScreens.MY_PETS.name) { MyPetsScreen() }
            }
        }
    }
}
