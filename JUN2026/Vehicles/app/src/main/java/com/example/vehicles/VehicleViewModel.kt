package com.example.vehicles

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.vehicles.data.Vehicle
import com.example.vehicles.data.VehicleModel

class VehicleViewModel : ViewModel() {

    var vehicleModels = mutableStateOf(
        listOf(
            VehicleModel(
                id = 1,
                brand = "Peugeot",
                model = "5008"
            ),
            VehicleModel(
                id = 2,
                brand = "Mercedes",
                model = "C Class"
            ),
            VehicleModel(
                id = 3,
                brand = "Volkswagen",
                model = "Golf"
            )
        )
    )
        private set

    var vehicles = mutableStateOf(
        listOf(
            Vehicle(
                id = 1,
                licensePlate = "NI021ME",
                chassisNumber = "WYZ102201203NA"
            ),
            Vehicle(
                id = 2,
                licensePlate = "BG231TA",
                chassisNumber = "QAM923123123TB"
            )
        )
    )
        private set

    var selectedVehicle = mutableStateOf<Vehicle?>(null)
        private set

    private var nextVehicleId = 3
    private var nextModelId = 4

    fun selectVehicle(vehicle: Vehicle) {
        selectedVehicle.value = vehicle
    }

    fun addVehicle(
        vehicleModel: VehicleModel,
        licensePlate: String,
        chassisNumber: String
    ) {
        val newVehicle = Vehicle(
            id = nextVehicleId,
            licensePlate = licensePlate,
            chassisNumber = chassisNumber
        )

        nextVehicleId++

        vehicles.value = vehicles.value + newVehicle
    }

    fun addVehicleModel(
        brand: String,
        model: String
    ) {
        val newModel = VehicleModel(
            id = nextModelId,
            brand = brand,
            model = model
        )

        nextModelId++

        vehicleModels.value = vehicleModels.value + newModel
    }

    //TODO: Add vehicle model instances count function
}