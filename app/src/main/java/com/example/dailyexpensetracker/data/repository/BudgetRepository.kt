package com.example.dailyexpensetracker.data.repository

import com.example.dailyexpensetracker.data.local.BudgetDao
import com.example.dailyexpensetracker.data.model.BudgetEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class BudgetRepository @Inject constructor(
    private val budgetDao: BudgetDao
) {
    fun getBudgets(userId: String): Flow<List<BudgetEntity>> = budgetDao.getBudgets(userId)

    suspend fun setBudget(budget: BudgetEntity) {
        budgetDao.insertBudget(budget)
    }
}