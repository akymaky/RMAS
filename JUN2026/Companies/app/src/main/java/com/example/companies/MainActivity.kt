package com.example.companies

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.companies.navigation.CompanyNavHost
import com.example.companies.ui.theme.Lab4Theme
import kotlin.getValue

class MainActivity : ComponentActivity() {

    private val companyViewModel: CompanyViewModel by viewModels {
        CompanyViewModelFactory((application as CompanyApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Lab4Theme {
                CompanyNavHost(
                    companyViewModel = companyViewModel
                )
            }
        }
    }
}
