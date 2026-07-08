package com.example.vehicles.navigation

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.vehicles.VehicleViewModel
import com.example.vehicles.screens.addmodel.AddModelScreen
import com.example.vehicles.screens.vehiclelist.VehicleListScreen

@Composable
fun VehicleNavHost(
    vehicleViewModel: VehicleViewModel
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.VEHICLE_LIST
    ) {
        composable(Routes.VEHICLE_LIST) {
            VehicleListScreen(
                vehicles = vehicleViewModel.vehicles.value,
                onVehicleClick = { vehicle ->
                    vehicleViewModel.selectVehicle(vehicle)
                    //TODO: Add proper navigation to vehicle details screen
                },
                onAddVehicleClick = {
                    //TODO: Add proper navigatio to add vehicle screen
                },
                onAddModelClick = {
                    navController.navigate(Routes.ADD_MODEL)
                }
            )
        }

        composable(Routes.ADD_MODEL) {
            AddModelScreen(
                vehicleModels = vehicleViewModel.vehicleModels.value,
                //TODO: Pass number of vehicles with specific model
                onSaveModel = { brand, model ->
                    vehicleViewModel.addVehicleModel(
                        brand = brand,
                        model = model
                    )
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        //TODO: Add navigation to AddVehicleScreen

        //TODO: Add navigation to VehicleDetailsScreen
    }
}