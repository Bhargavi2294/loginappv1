package com.example.loginapp

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen(
    vehicles: List<Vehicle>,
    onAddVehicle: (String, Int) -> Unit,
    onVehicleClick: (Vehicle) -> Unit,
    onLogout: () -> Unit
) {

    var vehicleName by remember { mutableStateOf("") }
    var startingKm by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Add Vahaan", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = vehicleName,
            onValueChange = { vehicleName = it },
            label = { Text("Vehicle Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = startingKm,
            onValueChange = { startingKm = it },
            label = { Text("Starting KM") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                val km = startingKm.toIntOrNull()
                if (vehicleName.isNotEmpty() && km != null) {
                    onAddVehicle(vehicleName, km)
                    vehicleName = ""
                    startingKm = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Vahaan")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Your Vehicles", style = MaterialTheme.typography.titleMedium)

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(vehicles) { vehicle ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .clickable {
                            onVehicleClick(vehicle)
                        }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(vehicle.name)
                        Text("Current KM: ${vehicle.currentKm}")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { onLogout() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Logout")
        }
    }
}
