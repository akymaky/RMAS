package com.example.companies.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.companies.data.local.dao.CompanyDao
import com.example.companies.data.local.dao.EmployeeDao
import com.example.companies.data.local.entity.CompanyEntity
import com.example.companies.data.local.entity.EmployeeEntity

@Database(
    entities = [
        CompanyEntity::class,
        EmployeeEntity::class
    ],
    //TODO: Update version if entities are changed
    version = 3,
    exportSchema = true
)
abstract class CompanyDatabase : RoomDatabase() {

    abstract fun companyDao(): CompanyDao
    abstract fun employeeDao(): EmployeeDao

    companion object {
        @Volatile
        private var INSTANCE: CompanyDatabase? = null

        fun getDatabase(context: Context): CompanyDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    CompanyDatabase::class.java,
                    "company_database"
                )
                    .fallbackToDestructiveMigration(true)
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}
