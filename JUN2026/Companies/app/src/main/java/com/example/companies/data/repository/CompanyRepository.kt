package com.example.companies.data.repository

import com.example.companies.data.Company
import com.example.companies.data.Employee
import com.example.companies.data.local.dao.CompanyDao
import com.example.companies.data.local.dao.EmployeeDao
import com.example.companies.data.local.entity.CompanyEntity
import com.example.companies.data.local.entity.EmployeeEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CompanyRepository(
    private val companyDao: CompanyDao,
    private val employeeDao: EmployeeDao
) {
    val companies: Flow<List<Company>> =
        companyDao.getCompaniesWithEmployees().map { companyRelations ->
            companyRelations.map { relation ->
                Company(
                    id = relation.company.id,
                    name = relation.company.name,
                    city = relation.company.city,
                    employees = relation.employees.map { employeeEntity ->
                        Employee(
                            id = employeeEntity.id,
                            companyId = employeeEntity.companyId,
                            firstName = employeeEntity.firstName,
                            lastName = employeeEntity.lastName,
                            position = employeeEntity.position
                        )
                    }
                )
            }
        }

    suspend fun seedInitialDataIfNeeded() {
        val companyCount = companyDao.getCompanyCount()
        val employeeCount = employeeDao.getEmployeeCount()

        if (companyCount == 0 && employeeCount == 0) {
            val microsoftId = companyDao.insertCompany(
                CompanyEntity(
                    name = "Microsoft",
                    city = "Redmond"
                )
            ).toInt()

            val googleId = companyDao.insertCompany(
                CompanyEntity(
                    name = "Google",
                    city = "Mountain View"
                )
            ).toInt()

            employeeDao.insertEmployee(
                EmployeeEntity(
                    companyId = microsoftId,
                    firstName = "Ana",
                    lastName = "Jovanovic",
                    position = "Android Developer"
                )
            )

            employeeDao.insertEmployee(
                EmployeeEntity(
                    companyId = microsoftId,
                    firstName = "Marko",
                    lastName = "Markovic",
                    position = "Backend Developer"
                )
            )

            employeeDao.insertEmployee(
                EmployeeEntity(
                    companyId = googleId,
                    firstName = "Petar",
                    lastName = "Petrovic",
                    position = "QA Engineer"
                )
            )
        }
    }

    suspend fun addCompany(name: String, city: String) {
        companyDao.insertCompany(
            CompanyEntity(
                name = name,
                city = city
            )
        )
    }

    suspend fun addEmployeeToSelectedCompany(
        firstName: String,
        lastName: String,
        position: String,
        companyId: Int
    ) {
        employeeDao.insertEmployee(
            EmployeeEntity(
                firstName = firstName,
                lastName = lastName,
                position = position,
                companyId = companyId
            )
        )
    }
}
