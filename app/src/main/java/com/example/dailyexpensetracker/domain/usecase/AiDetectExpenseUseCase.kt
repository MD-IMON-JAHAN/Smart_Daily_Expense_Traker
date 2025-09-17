package com.example.dailyexpensetracker.domain.usecase

import com.example.dailyexpensetracker.data.model.ExpenseEntity
import com.google.firebase.FirebaseApp
import com.google.firebase.ai.FirebaseAI
import com.google.firebase.ai.GenerativeModel
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Calendar

class AiDetectExpenseUseCase @Inject constructor(
    private val firebaseApp: FirebaseApp
) {
    private val generativeModel: GenerativeModel by lazy {
        FirebaseAI.getInstance(firebaseApp).generativeModel("gemini-1.5-flash")
    }

    suspend fun parseExpense(text: String, userId: String): ExpenseEntity? = withContext(Dispatchers.IO) {
        try {
            val prompt = "Parse this expense text: '$text'. Extract amount (as a number), category (as a string), and date (in YYYY-MM-DD format or timestamp) in JSON format: {\"amount\": <number>, \"category\": \"<string>\", \"date\": \"<string>\"}."
            val response = generativeModel.generateContent(prompt).text ?: return@withContext null

            // Parse the response
            val amount = extractValue(response, "\"amount\":", ",")?.toDoubleOrNull() ?: return@withContext null
            val category = extractValue(response, "\"category\":\"", "\"") ?: return@withContext null
            val dateStr = extractValue(response, "\"date\":\"", "\"") ?: return@withContext null

            val date = parseDate(dateStr)

            ExpenseEntity(
                id = 0,
                userId = userId,
                amount = amount,
                category = category,
                date = date,
                notes = text
            )
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private fun extractValue(text: String, startDelimiter: String, endDelimiter: String): String? {
        return try {
            val startIndex = text.indexOf(startDelimiter)
            if (startIndex == -1) return null
            val valueStart = startIndex + startDelimiter.length
            val endIndex = text.indexOf(endDelimiter, valueStart)
            if (endIndex == -1) return null
            text.substring(valueStart, endIndex).trim()
        } catch (e: Exception) {
            null
        }
    }

    private fun parseDate(dateStr: String): Long {
        return try {
            // Try to parse as timestamp first
            dateStr.toLongOrNull() ?: run {
                // Try to parse as YYYY-MM-DD format
                val dateParts = dateStr.split("-")
                if (dateParts.size == 3) {
                    val year = dateParts[0].toInt()
                    val month = dateParts[1].toInt() - 1 // 0-based
                    val day = dateParts[2].toInt()
                    Calendar.getInstance().apply {
                        set(year, month, day)
                        set(Calendar.HOUR_OF_DAY, 0)
                        set(Calendar.MINUTE, 0)
                        set(Calendar.SECOND, 0)
                        set(Calendar.MILLISECOND, 0)
                    }.timeInMillis
                } else {
                    System.currentTimeMillis() // Fallback
                }
            }
        } catch (e: Exception) {
            System.currentTimeMillis() // Fallback on error
        }
    }
}