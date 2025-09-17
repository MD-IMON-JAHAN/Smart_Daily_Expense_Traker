package com.example.dailyexpensetracker.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.dailyexpensetracker.data.model.BudgetEntity
import com.example.dailyexpensetracker.data.model.CategoryEntity
import com.example.dailyexpensetracker.data.model.ExpenseEntity

@Database(
    entities = [ExpenseEntity::class, BudgetEntity::class, CategoryEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun expenseDao(): ExpenseDao
    abstract fun budgetDao(): BudgetDao
    abstract fun categoryDao(): CategoryDao
}