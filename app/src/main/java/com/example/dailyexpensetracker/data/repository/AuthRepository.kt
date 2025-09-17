package com.example.dailyexpensetracker.data.repository

import com.example.dailyexpensetracker.data.remote.FirebaseAuthSource
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val firebaseAuthSource: FirebaseAuthSource
) {
    suspend fun register(email: String, password: String): String? = firebaseAuthSource.register(email, password)

    suspend fun login(email: String, password: String): String? = firebaseAuthSource.login(email, password)
}