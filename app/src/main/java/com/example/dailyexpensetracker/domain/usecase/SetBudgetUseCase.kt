package com.example.dailyexpensetracker.domain.usecase

import com.example.dailyexpensetracker.data.model.BudgetEntity
import com.example.dailyexpensetracker.data.repository.BudgetRepository
import javax.inject.Inject

class SetBudgetUseCase @Inject constructor(
    private val repository: BudgetRepository
) {
    suspend operator fun invoke(budget: BudgetEntity) {
        repository.setBudget(budget)
    }
}