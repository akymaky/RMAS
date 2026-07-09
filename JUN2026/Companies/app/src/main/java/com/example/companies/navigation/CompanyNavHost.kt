package com.example.companies.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.companies.CompanyViewModel
import com.example.companies.screens.addcompany.AddCompanyScreen
import com.example.companies.screens.addemployee.AddEmployeeScreen
import com.example.companies.screens.companydetails.CompanyDetailsScreen
import com.example.companies.screens.companylist.CompanyListScreen

@Composable
fun CompanyNavHost(
    companyViewModel: CompanyViewModel
) {
    val navController = rememberNavController()
    val companies by companyViewModel.companies.collectAsState()

    NavHost(
        navController = navController,
        startDestination = Routes.COMPANY_LIST
    ) {
        composable(Routes.COMPANY_LIST) {
            CompanyListScreen(
                companies = companies,
                onCompanyClick = { company ->
                    companyViewModel.selectCompany(company)
                    navController.navigate(Routes.COMPANY_DETAILS)
                },
                onAddCompanyClick = {
                    navController.navigate(Routes.ADD_COMPANY)
                }
            )
        }

        composable(Routes.ADD_COMPANY) {
            AddCompanyScreen(
                onCompanySave = { name, city ->
                    companyViewModel.addCompany(name, city)
                    navController.popBackStack()
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.COMPANY_DETAILS) {
            val selectedCompany = companies.find { company ->
                company.id == companyViewModel.selectedCompanyId.value
            }

            CompanyDetailsScreen(
                company = selectedCompany,
                onAddEmployeeClick = {
                    navController.navigate(Routes.ADD_EMPLOYEE)
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.ADD_EMPLOYEE) {
            AddEmployeeScreen(
                onEmployeeSave = { firstName, lastName, position ->
                    companyViewModel.addEmployeeToSelectedCompany(firstName, lastName, position)
                    navController.popBackStack()
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
