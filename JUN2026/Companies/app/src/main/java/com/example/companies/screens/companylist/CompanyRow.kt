package com.example.companies.screens.companylist

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.companies.data.Company

@Composable
fun CompanyRow(
    company: Company,
    onCompanyClick: (Company) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onCompanyClick(company)
            }
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text = company.name)
            Text(text = "City: ${company.city}")
            Text(text = "Employees: ${company.employees.size}")
        }
    }
}
