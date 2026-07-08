package com.example.vehicles.screens.addmodel

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.vehicles.data.VehicleModel

@Composable
fun VehicleModelRow(
    vehicleModel: VehicleModel
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text = "${vehicleModel.brand} ${vehicleModel.model}")
            //TODO:Display vehicle model instances count
        }
    }
}