package com.example.companies

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.companies.data.repository.CompanyRepository

class CompanyViewModelFactory(
    private val repository: CompanyRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CompanyViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CompanyViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
