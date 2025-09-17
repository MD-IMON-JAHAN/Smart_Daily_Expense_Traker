package com.example.dailyexpensetracker.data.repository

import com.example.dailyexpensetracker.data.local.CategoryDao
import com.example.dailyexpensetracker.data.model.CategoryEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CategoryRepository @Inject constructor(
    private val categoryDao: CategoryDao
) {
    fun getCategories(userId: String): Flow<List<CategoryEntity>> = categoryDao.getCategories(userId)

    suspend fun addCategory(category: CategoryEntity) {
        categoryDao.insertCategory(category)
    }
}