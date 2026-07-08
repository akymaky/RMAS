package com.example.vehicles.screens.vehiclelist

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.vehicles.data.Vehicle

@Composable
fun VehicleRow(
    vehicle: Vehicle,
    onVehicleClick: (Vehicle) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onVehicleClick(vehicle)
            }
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            //TODO: Display vehicle model data
            Text(
                text = "Plate number: ${vehicle.licensePlate}"
            )
            Text(
                text = "Chassis number: ${vehicle.chassisNumber}"
            )
        }
    }
}