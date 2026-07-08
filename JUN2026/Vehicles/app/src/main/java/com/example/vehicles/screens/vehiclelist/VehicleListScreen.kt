package com.example.vehicles.screens.vehiclelist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.vehicles.data.Vehicle

@Composable
fun VehicleListScreen(
    vehicles: List<Vehicle>,
    onVehicleClick: (Vehicle) -> Unit,
    onAddVehicleClick: () -> Unit,
    onAddModelClick: () -> Unit
) {
    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Text(
                text = "Vehicles",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (vehicles.isEmpty()) {
                Text("No vehicles added.")
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(vehicles) { vehicle ->
                        VehicleRow(
                            vehicle = vehicle,
                            onVehicleClick = onVehicleClick
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onAddVehicleClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add vehicle")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onAddModelClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add model")
            }
        }
    }
}