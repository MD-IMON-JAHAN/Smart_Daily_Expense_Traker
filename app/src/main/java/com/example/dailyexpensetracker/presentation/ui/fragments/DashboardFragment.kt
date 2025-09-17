package com.example.dailyexpensetracker.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor() : ViewModel() {

    private val _dashboardLiveData = MutableLiveData<String>()
    val dashboardLiveData: LiveData<String> get() = _dashboardLiveData

    init {
        // Example dashboard text
        _dashboardLiveData.value = "Welcome to Dashboard"
    }

    fun updateDashboard(data: String) {
        _dashboardLiveData.value = data
    }
}
