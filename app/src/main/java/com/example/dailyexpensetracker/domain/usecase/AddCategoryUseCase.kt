package com.example.dailyexpensetracker.domain.usecase

import com.example.dailyexpensetracker.data.model.CategoryEntity
import com.example.dailyexpensetracker.data.repository.CategoryRepository
import javax.inject.Inject

class AddCategoryUseCase @Inject constructor(
    private val repository: CategoryRepository
) {
    suspend operator fun invoke(category: CategoryEntity) {
        repository.addCategory(category)
    }
}