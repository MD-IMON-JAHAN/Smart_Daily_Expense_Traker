package com.example.dailyexpensetracker.domain.usecase

import com.example.dailyexpensetracker.data.model.ExpenseEntity
import com.example.dailyexpensetracker.data.repository.ExpenseRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GenerateReportUseCase @Inject constructor(
    private val repository: ExpenseRepository
) {
    operator fun invoke(userId: String, startDate: Long, endDate: Long): Flow<List<ExpenseEntity>> {
        // Placeholder: Implement date filtering logic in repository if not already present
        return repository.getAllExpenses() // Adjust to filter by date if needed
    }
}