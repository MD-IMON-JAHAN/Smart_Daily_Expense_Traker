package com.example.dailyexpensetracker.domain.usecase

import com.example.dailyexpensetracker.data.model.ExpenseEntity
import com.example.dailyexpensetracker.data.repository.ExpenseRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetExpensesUseCase @Inject constructor(
    private val repository: ExpenseRepository
) {
    operator fun invoke(userId: String): Flow<List<ExpenseEntity>> = repository.getAllExpenses()
}