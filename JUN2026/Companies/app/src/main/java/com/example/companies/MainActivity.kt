package com.example.companies

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.companies.navigation.CompanyNavHost
import com.example.companies.ui.theme.Lab4Theme

class MainActivity : ComponentActivity() {

    private val companyViewModel: CompanyViewModel by viewModels {
        CompanyViewModelFactory((application as CompanyApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Lab4Theme {
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.fillMaxSize()
                ) {
                    CompanyNavHost(
                        companyViewModel = companyViewModel
                    )
                }
            }
        }
    }
}
