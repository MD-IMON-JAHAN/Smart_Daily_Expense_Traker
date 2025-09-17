package com.example.dailyexpensetracker.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyexpensetracker.data.model.ExpenseEntity
import com.example.dailyexpensetracker.domain.usecase.AddExpenseUseCase
import com.example.dailyexpensetracker.domain.usecase.DeleteExpenseUseCase
import com.example.dailyexpensetracker.domain.usecase.GetExpensesUseCase
import com.example.dailyexpensetracker.domain.usecase.UpdateExpenseUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ExpenseViewModel @Inject constructor(
    private val addExpenseUseCase: AddExpenseUseCase,
    private val getExpensesUseCase: GetExpensesUseCase,
    private val updateExpenseUseCase: UpdateExpenseUseCase,
    private val deleteExpenseUseCase: DeleteExpenseUseCase
) : ViewModel() {

    fun getExpenses(userId: String) = getExpensesUseCase(userId)

    fun addExpense(expense: ExpenseEntity) {
        viewModelScope.launch {
            addExpenseUseCase(expense)
        }
    }

    fun updateExpense(expense: ExpenseEntity) {
        viewModelScope.launch {
            updateExpenseUseCase(expense)
        }
    }

    fun deleteExpense(expense: ExpenseEntity) {
        viewModelScope.launch {
            deleteExpenseUseCase(expense)
        }
    }
}