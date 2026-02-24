package com.example.loginapp

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDate
import com.example.loginapp.Vehicle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VehicleDetailScreen(
    vehicle : Vehicle,
    onBack: () -> Unit
) {

    val context = LocalContext.current

    var selectedTab by remember { mutableStateOf(0) }

    var currentOdometer by remember { mutableStateOf(vehicle.currentKm) }

    var reserveReading by remember { mutableStateOf("") }
    var reserveRange by remember { mutableStateOf("") }
    var resultReading by remember { mutableStateOf("") }

    var pucNumber by remember { mutableStateOf("") }
    var expiryDate by remember { mutableStateOf("") }
    var documentStatus by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(vehicle.name , fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { onBack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null)
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            Text(
                text = "Current Odometer: $currentOdometer",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            TabRow(selectedTabIndex = selectedTab) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = { Text("Petrol Refill") }
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = { Text("Documents") }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ---------------- PETROL SECTION ----------------
            if (selectedTab == 0) {

                OutlinedTextField(
                    value = reserveReading,
                    onValueChange = { reserveReading = it },
                    label = { Text("Reserve Odometer Reading") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = reserveRange,
                    onValueChange = { reserveRange = it },
                    label = { Text("Reserve Range (Default 45)") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {

                        val reserve = reserveReading.toIntOrNull()

                        if (reserve == null) {
                            Toast.makeText(context, "Enter valid reserve reading", Toast.LENGTH_SHORT).show()
                            return@Button
                        }

                        if (reserve <= currentOdometer) {
                            Toast.makeText(context, "Reserve reading must be greater than current reading", Toast.LENGTH_SHORT).show()
                            return@Button
                        }

                        val range = reserveRange.toIntOrNull() ?: 45

                        val finalReading = reserve + range

                        resultReading = finalReading.toString()

                        vehicle.currentKm = reserve
                        currentOdometer = reserve


                        Toast.makeText(context, "Updated Successfully", Toast.LENGTH_SHORT).show()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Calculate")
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (resultReading.isNotEmpty()) {
                    Text(
                        text = "Next Expected Reading: $resultReading",
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // ---------------- DOCUMENT SECTION ----------------
            if (selectedTab == 1) {

                OutlinedTextField(
                    value = pucNumber,
                    onValueChange = { pucNumber = it },
                    label = { Text("PUC Number") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = expiryDate,
                    onValueChange = { expiryDate = it },
                    label = { Text("Expiry Date (YYYY-MM-DD)") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        try {
                            val enteredDate = LocalDate.parse(expiryDate)
                            val today = LocalDate.now()

                            documentStatus =
                                if (enteredDate.isBefore(today)) "Expired"
                                else "Active"

                        } catch (e: Exception) {
                            Toast.makeText(context, "Enter date in YYYY-MM-DD format", Toast.LENGTH_SHORT).show()
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Check Status")
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (documentStatus.isNotEmpty()) {
                    Text(
                        text = "Status: $documentStatus",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
