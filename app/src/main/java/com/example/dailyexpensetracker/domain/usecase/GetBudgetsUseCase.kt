package com.example.dailyexpensetracker.domain.usecase

import com.example.dailyexpensetracker.data.model.BudgetEntity
import com.example.dailyexpensetracker.data.repository.BudgetRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetBudgetsUseCase @Inject constructor(
    private val repository: BudgetRepository
) {
    operator fun invoke(userId: String): Flow<List<BudgetEntity>> = repository.getBudgets(userId)
}