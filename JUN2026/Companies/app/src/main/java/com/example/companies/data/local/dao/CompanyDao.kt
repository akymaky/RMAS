package com.example.companies.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import com.example.companies.data.local.entity.CompanyEntity
import com.example.companies.data.local.relation.CompanyWithEmployees
import kotlinx.coroutines.flow.Flow

@Dao
interface CompanyDao {

    @Transaction
    @Query("SELECT * FROM companies ORDER BY id ASC")
    fun getCompaniesWithEmployees(): Flow<List<CompanyWithEmployees>>

    @Insert
    suspend fun insertCompany(company: CompanyEntity): Long

    @Query("SELECT COUNT(*) FROM companies")
    suspend fun getCompanyCount(): Int
}
