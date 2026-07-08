package com.example.vehicles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.vehicles.navigation.VehicleNavHost
import com.example.vehicles.ui.theme.VehiclesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            VehiclesTheme {
                val vehicleViewModel: VehicleViewModel = viewModel()

                VehicleNavHost(
                    vehicleViewModel = vehicleViewModel
                )
            }
        }
    }
}
