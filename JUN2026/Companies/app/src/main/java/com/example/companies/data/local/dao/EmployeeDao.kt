package com.example.companies.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.companies.data.local.entity.EmployeeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EmployeeDao {

    @Query("SELECT * FROM employees")
    fun getAllEmployees(): Flow<List<EmployeeEntity>>

    @Insert
    suspend fun insertEmployee(employee: EmployeeEntity): Long

    @Query("SELECT COUNT(1) FROM employees")
    suspend fun getEmployeeCount(): Int
}
