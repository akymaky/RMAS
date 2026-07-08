package com.example.companies.screens.companydetails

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
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.companies.data.Company

@Composable
fun CompanyDetailsScreen(
    company: Company?,
    onAddEmployeeClick: () -> Unit,
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Company details",
            style = MaterialTheme.typography.headlineMedium
        )

        if (company == null) {
            Text("Company not selected.")

            Button(
                onClick = onBackClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Back")
            }

            return@Column
        }

        Text("Name: ${company.name}")
        Text("City: ${company.city}")
        Text("Number of employees: ${company.employees.size}")

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Employees",
            style = MaterialTheme.typography.titleMedium
        )

        if (company.employees.isEmpty()) {
            Text("This company has no employees.")
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(company.employees) { employee ->
                    EmployeeRow(employee = employee)
                }
            }
        }

        Button(
            onClick = onAddEmployeeClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add employee")
        }

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}
