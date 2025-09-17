package com.example.dailyexpensetracker.domain.usecase

import com.example.dailyexpensetracker.data.model.ExpenseEntity
import com.example.dailyexpensetracker.data.repository.ExpenseRepository
import javax.inject.Inject

class AddExpenseUseCase @Inject constructor(
    private val repository: ExpenseRepository
) {
    suspend operator fun invoke(expense: ExpenseEntity) {
        repository.insertExpense(expense) // Fixed method name to match repository
    }
}