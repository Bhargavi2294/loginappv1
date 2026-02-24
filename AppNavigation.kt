package com.example.loginapp

import androidx.compose.runtime.*
import androidx.navigation.compose.*

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val vehicles = remember { mutableStateListOf<Vehicle>() }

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
                vehicles = vehicles,
                onAddVehicle = { name, km ->
                    vehicles.add(Vehicle(name, km))
                },
                onVehicleClick = { vehicle ->
                    navController.navigate("details/${vehicle.name}")
                },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                }
            )
        }

        composable("details/{vehicleName}") { backStackEntry ->

            val vehicleName =
                backStackEntry.arguments?.getString("vehicleName") ?: ""

            val vehicle = vehicles.find { it.name == vehicleName }

            if (vehicle != null) {
                VehicleDetailScreen(
                    vehicle = vehicle,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
