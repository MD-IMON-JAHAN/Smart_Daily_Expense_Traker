package com.example.dailyexpensetracker.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class BudgetViewModel @Inject constructor() : ViewModel() {

    private val _budgetLiveData = MutableLiveData<String>()
    val budgetLiveData: LiveData<String> get() = _budgetLiveData

    init {
        // Example default budget value (replace with repository call if needed)
        _budgetLiveData.value = "5000"
    }

    fun updateBudget(newBudget: String) {
        _budgetLiveData.value = newBudget
    }
}
