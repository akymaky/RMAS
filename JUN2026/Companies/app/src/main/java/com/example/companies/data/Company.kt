package com.example.companies.data

data class Company(
    val id: Int,
    val name: String,
    val city: String,
    val employees: List<Employee> = emptyList()
)
