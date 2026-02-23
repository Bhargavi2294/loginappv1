package com.example.loginapp

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginRegisterScreen(
                onLoginSuccess = {
                    navController.navigate("dashboard") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }

        composable("dashboard") {
            DashboardScreen(
                onVehicleClick = { vehicleName ->
                    navController.navigate("details/$vehicleName")
                },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                }
            )
        }

        composable("details/{vehicle}") { backStackEntry ->

            val vehicleName =
                backStackEntry.arguments?.getString("vehicle") ?: ""

            VehicleDetailScreen(
                vehicleName = vehicleName,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
