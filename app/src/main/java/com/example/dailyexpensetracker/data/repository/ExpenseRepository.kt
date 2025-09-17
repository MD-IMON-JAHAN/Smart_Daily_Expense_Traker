package com.example.dailyexpensetracker.data.repository

import com.example.dailyexpensetracker.data.local.ExpenseDao
import com.example.dailyexpensetracker.data.model.ExpenseEntity
import com.example.dailyexpensetracker.data.remote.FirebaseDataSource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ExpenseRepository @Inject constructor(
    private val expenseDao: ExpenseDao,
    private val firebaseDataSource: com.example.dailyexpensetracker.data.remote.FirebaseDataSource
) {
    suspend fun insertExpense(expense: ExpenseEntity) {
        expenseDao.insertExpense(expense)
        // Firebase sync would go here, but you need to implement the methods in FirebaseDataSource
        // firebaseDataSource.insertExpense(expense)
    }

    suspend fun updateExpense(expense: ExpenseEntity) {
        expenseDao.updateExpense(expense)
        // firebaseDataSource.updateExpense(expense)
    }

    suspend fun deleteExpense(expense: ExpenseEntity) {
        expenseDao.deleteExpense(expense)
        // firebaseDataSource.deleteExpense(expense)
    }

    fun getAllExpenses(): Flow<List<ExpenseEntity>> = expenseDao.getAllExpenses()
}

// Remove these interfaces as they're not needed - use the actual DAO and FirebaseDataSource instead
// interface LocalDataSource {
//     suspend fun insertExpense(expense: ExpenseEntity)
//     suspend fun updateExpense(expense: ExpenseEntity)
//     suspend fun deleteExpense(expense: ExpenseEntity)
//     fun getAllExpenses(): Flow<List<ExpenseEntity>>
// }
//
// interface FirebaseDataSource {
//     suspend fun insertExpense(expense: ExpenseEntity)
//     suspend fun updateExpense(expense: ExpenseEntity)
//     suspend fun deleteExpense(expense: ExpenseEntity)
// }