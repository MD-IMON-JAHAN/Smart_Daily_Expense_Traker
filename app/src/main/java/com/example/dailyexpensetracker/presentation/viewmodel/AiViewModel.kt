package com.example.dailyexpensetracker.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyexpensetracker.data.model.ExpenseEntity
import com.example.dailyexpensetracker.domain.usecase.AiDetectExpenseUseCase
import com.example.dailyexpensetracker.domain.usecase.AiMinimizeCostUseCase
import com.example.dailyexpensetracker.domain.usecase.AiWarnExpenseUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AiViewModel @Inject constructor(
    private val aiDetectExpenseUseCase: AiDetectExpenseUseCase,
    private val aiMinimizeCostUseCase: AiMinimizeCostUseCase,
    private val aiWarnExpenseUseCase: AiWarnExpenseUseCase
) : ViewModel() {

    fun detectExpense(userId: String, text: String, callback: (ExpenseEntity?) -> Unit) {
        viewModelScope.launch {
            val result = aiDetectExpenseUseCase.parseExpense(text, userId)
            callback(result)
        }
    }

    fun minimizeCost(expenses: List<String>, callback: (String?) -> Unit) {
        viewModelScope.launch {
            val result = aiMinimizeCostUseCase.minimizeCost(expenses)
            callback(result)
        }
    }

    fun warnExpense(expense: String, callback: (String?) -> Unit) {
        viewModelScope.launch {
            val result = aiWarnExpenseUseCase.warnExpense(expense)
            callback(result)
        }
    }
}
