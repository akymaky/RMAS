package com.example.companies.data.local.relation

import androidx.room.Embedded
import androidx.room.Relation
import com.example.companies.data.local.entity.CompanyEntity
import com.example.companies.data.local.entity.EmployeeEntity

data class CompanyWithEmployees(
    @Embedded
    val company: CompanyEntity,

    @Relation(
        parentColumn = "id",
        entityColumn = "companyId"
    )
    val employees: List<EmployeeEntity>
)
