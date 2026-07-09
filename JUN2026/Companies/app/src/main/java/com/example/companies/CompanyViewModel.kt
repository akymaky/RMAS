package com.example.companies

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.companies.data.Company
import com.example.companies.data.repository.CompanyRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CompanyViewModel(
    private val repository: CompanyRepository
) : ViewModel() {

    val companies = repository.companies.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    var selectedCompanyId = mutableStateOf<Int?>(null)
        private set

    init {
        viewModelScope.launch {
            repository.seedInitialDataIfNeeded()
        }
    }

    fun selectCompany(company: Company) {
        selectedCompanyId.value = company.id
    }

    fun addCompany(
        name: String,
        city: String
    ) {
        viewModelScope.launch {
            repository.addCompany(name, city)
        }
    }

    fun addEmployeeToSelectedCompany(
        firstName: String,
        lastName: String,
        position: String
    ) {
        val companyId = selectedCompanyId.value ?: return

        viewModelScope.launch {
            repository.addEmployeeToSelectedCompany(
                firstName,
                lastName,
                position,
                companyId
            )
        }
    }
}
