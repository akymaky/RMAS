package com.example.companies

import android.app.Application
import com.example.companies.data.local.CompanyDatabase
import com.example.companies.data.repository.CompanyRepository

class CompanyApplication : Application() {

    private val database by lazy {
        CompanyDatabase.getDatabase(this)
    }

    val repository by lazy {
        CompanyRepository(
            companyDao = database.companyDao(),
            employeeDao = database.employeeDao()
        )
    }
}
