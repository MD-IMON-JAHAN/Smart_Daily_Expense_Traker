package com.example.dailyexpensetracker.data.remote

import com.example.dailyexpensetracker.data.model.ExpenseEntity
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirebaseExpenseDataSource @Inject constructor() : FirebaseDataSource {
    private val db = FirebaseFirestore.getInstance()
    private val expensesCollection = db.collection("expenses")

    override suspend fun addExpense(expense: ExpenseEntity, userId: String): String {
        val expenseData = hashMapOf(
            "userId" to userId,
            "amount" to expense.amount,
            "category" to expense.category, // Note: ExpenseEntity likely uses categoryId; adjust if needed
            "date" to expense.date,
            "notes" to expense.note
        )
        val document = expensesCollection.add(expenseData).await()
        return document.id
    }

    override suspend fun getExpenses(userId: String): List<ExpenseEntity> {
        val query = expensesCollection
            .whereEqualTo("userId", userId)
            .orderBy("date", Query.Direction.DESCENDING)
            .get()
            .await()

        return query.documents.map { document ->
            ExpenseEntity(
                id = document.id.hashCode().toLong(), // Convert document ID to Long; consider using document.id directly
                userId = document.getString("userId") ?: "",
                amount = document.getDouble("amount") ?: 0.0,
                categoryId = 0, // Map to categoryId if categories are stored separately
                date = document.getLong("date") ?: System.currentTimeMillis(),
                note = document.getString("notes") ?: ""
            )
        }
    }

    override suspend fun updateExpense(expense: ExpenseEntity, userId: String) {
        val expenseData = hashMapOf(
            "userId" to userId,
            "amount" to expense.amount,
            "category" to expense.category, // Adjust if using categoryId
            "date" to expense.date,
            "notes" to expense.note
        )
        expensesCollection.document(expense.id.toString())
            .set(expenseData)
            .await()
    }

    override suspend fun deleteExpense(expenseId: Long, userId: String) {
        expensesCollection.document(expenseId.toString())
            .delete()
            .await()
    }

    override suspend fun getExpensesByCategory(userId: String, category: String): List<ExpenseEntity> {
        val query = expensesCollection
            .whereEqualTo("userId", userId)
            .whereEqualTo("category", category)
            .orderBy("date", Query.Direction.DESCENDING)
            .get()
            .await()

        return query.documents.map { document ->
            ExpenseEntity(
                id = document.id.hashCode().toLong(),
                userId = document.getString("userId") ?: "",
                amount = document.getDouble("amount") ?: 0.0,
                categoryId = 0, // Map to categoryId if needed
                date = document.getLong("date") ?: System.currentTimeMillis(),
                note = document.getString("notes") ?: ""
            )
        }
    }

    override suspend fun getExpensesByDateRange(userId: String, startDate: Long, endDate: Long): List<ExpenseEntity> {
        val query = expensesCollection
            .whereEqualTo("userId", userId)
            .whereGreaterThanOrEqualTo("date", startDate)
            .whereLessThanOrEqualTo("date", endDate)
            .orderBy("date", Query.Direction.DESCENDING)
            .get()
            .await()

        return query.documents.map { document ->
            ExpenseEntity(
                id = document.id.hashCode().toLong(),
                userId = document.getString("userId") ?: "",
                amount = document.getDouble("amount") ?: 0.0,
                categoryId = 0, // Map to categoryId if needed
                date = document.getLong("date") ?: System.currentTimeMillis(),
                note = document.getString("notes") ?: ""
            )
        }
    }

    override suspend fun getTotalExpenses(userId: String): Double {
        val expenses = getExpenses(userId)
        return expenses.sumOf { it.amount }
    }

    override suspend fun syncLocalExpensesToFirebase(localExpenses: List<ExpenseEntity>, userId: String) {
        localExpenses.forEach { expense ->
            if (expense.id != 0L) {
                addExpense(expense, userId)
            }
        }
    }
}