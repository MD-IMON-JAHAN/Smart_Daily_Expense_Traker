package com.example.dailyexpensetracker.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyexpensetracker.domain.usecase.LoginUseCase
import com.example.dailyexpensetracker.domain.usecase.RegisterUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val registerUseCase: RegisterUseCase
) : ViewModel() {

    fun login(email: String, password: String, callback: (Result<String?>) -> Unit) {
        viewModelScope.launch {
            try {
                val result = loginUseCase(email, password)
                callback(Result.success(result))
            } catch (e: Exception) {
                callback(Result.failure(e))
            }
        }
    }

    fun register(email: String, password: String, callback: (Result<String?>) -> Unit) {
        viewModelScope.launch {
            try {
                val result = registerUseCase(email, password)
                callback(Result.success(result))
            } catch (e: Exception) {
                callback(Result.failure(e))
            }
        }
    }
}