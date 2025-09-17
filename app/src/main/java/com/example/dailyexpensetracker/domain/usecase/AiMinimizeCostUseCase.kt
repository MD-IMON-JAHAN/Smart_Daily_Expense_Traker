package com.example.dailyexpensetracker.domain.usecase

import com.google.firebase.FirebaseApp
import com.google.firebase.ai.FirebaseAI
import com.google.firebase.ai.GenerativeModel
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AiMinimizeCostUseCase @Inject constructor(
    private val firebaseApp: FirebaseApp
) {
    private val generativeModel: GenerativeModel by lazy {
        FirebaseAI.getInstance(firebaseApp).generativeModel("gemini-1.5-flash")
    }

    suspend fun minimizeCost(expenses: List<String>): String? = withContext(Dispatchers.IO) {
        try {
            if (expenses.isEmpty()) return@withContext null
            val prompt = "Based on these expense descriptions: ${expenses.joinToString(", ")}, suggest practical ways to minimize costs. Provide a concise response."
            generativeModel.generateContent(prompt).text?.trim() ?: return@withContext null
        } catch (e: Exception) {
            null // Handle AI call failure
        }
    }
}