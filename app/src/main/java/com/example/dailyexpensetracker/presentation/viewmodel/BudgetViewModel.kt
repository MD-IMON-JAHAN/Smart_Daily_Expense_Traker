package com.example.dailyexpensetracker.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyexpensetracker.data.model.BudgetEntity
import com.example.dailyexpensetracker.domain.usecase.GetBudgetsUseCase
import com.example.dailyexpensetracker.domain.usecase.SetBudgetUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BudgetViewModel @Inject constructor(
    private val getBudgetsUseCase: GetBudgetsUseCase,
    private val setBudgetUseCase: SetBudgetUseCase
) : ViewModel() {

    private val _budgetLiveData = MutableLiveData<String>()
    val budgetLiveData: LiveData<String> get() = _budgetLiveData

    init {
        viewModelScope.launch {
            getBudgetsUseCase("current_user_id").collect { budgets ->
                _budgetLiveData.value = budgets.firstOrNull()?.amount?.toString() ?: "0"
            }
        }
    }

    fun updateBudget(newBudget: String) {
        viewModelScope.launch {
            val amount = newBudget.toDoubleOrNull() ?: 0.0
            val budget = BudgetEntity(id = 0, userId = "current_user_id", amount = amount)
            setBudgetUseCase(budget)
            _budgetLiveData.value = newBudget
        }
    }
}