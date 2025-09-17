package com.example.dailyexpensetracker.data.remote

import com.example.dailyexpensetracker.data.model.ExpenseEntity
import kotlinx.coroutines.flow.Flow

interface FirebaseDataSource {
    suspend fun addExpense(expense: ExpenseEntity, userId: String): String
    suspend fun getExpenses(userId: String): List<ExpenseEntity>
    suspend fun updateExpense(expense: ExpenseEntity, userId: String)
    suspend fun deleteExpense(expenseId: Long, userId: String)
    suspend fun getExpensesByCategory(userId: String, category: String): List<ExpenseEntity>
    suspend fun getExpensesByDateRange(userId: String, startDate: Long, endDate: Long): List<ExpenseEntity>
    suspend fun getTotalExpenses(userId: String): Double
    suspend fun syncLocalExpensesToFirebase(localExpenses: List<ExpenseEntity>, userId: String)
}