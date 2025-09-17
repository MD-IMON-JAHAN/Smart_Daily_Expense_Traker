package com.example.dailyexpensetracker.domain.usecase

import com.example.dailyexpensetracker.data.repository.AuthRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): String? =
        repository.register(email, password)
}