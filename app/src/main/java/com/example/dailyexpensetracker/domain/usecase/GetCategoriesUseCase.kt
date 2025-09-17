package com.example.dailyexpensetracker.domain.usecase

import com.example.dailyexpensetracker.data.model.CategoryEntity
import com.example.dailyexpensetracker.data.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCategoriesUseCase @Inject constructor(
    private val repository: CategoryRepository
) {
    operator fun invoke(userId: String): Flow<List<CategoryEntity>> = repository.getCategories(userId)
}