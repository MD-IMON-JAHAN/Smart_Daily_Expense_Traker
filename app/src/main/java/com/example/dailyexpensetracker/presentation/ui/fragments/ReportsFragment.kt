package com.example.dailyexpensetracker.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ReportsViewModel @Inject constructor() : ViewModel() {

    private val _reportsLiveData = MutableLiveData<String>()
    val reportsLiveData: LiveData<String> get() = _reportsLiveData

    init {
        // Example reports message
        _reportsLiveData.value = "Monthly Reports Coming Soon"
    }

    fun updateReports(report: String) {
        _reportsLiveData.value = report
    }
}
