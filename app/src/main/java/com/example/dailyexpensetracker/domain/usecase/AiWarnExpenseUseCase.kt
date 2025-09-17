package com.example.dailyexpensetracker.domain.usecase

import com.google.firebase.FirebaseApp
import com.google.firebase.ai.FirebaseAI
import com.google.firebase.ai.GenerativeModel
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AiWarnExpenseUseCase @Inject constructor(
    private val firebaseApp: FirebaseApp
) {
    private val generativeModel: GenerativeModel by lazy {
        FirebaseAI.getInstance(firebaseApp).generativeModel("gemini-1.5-flash")
    }

    suspend fun warnExpense(expense: String): String? = withContext(Dispatchers.IO) {
        try {
            if (expense.isEmpty()) return@withContext null
            val prompt = "Analyze this expense: '$expense'. If it seems unnecessary or excessive, provide a warning message; otherwise, return 'No warning needed'."
            generativeModel.generateContent(prompt).text?.trim() ?: "No warning needed"
        } catch (e: Exception) {
            "No warning needed" // Fallback on error
        }
    }
}