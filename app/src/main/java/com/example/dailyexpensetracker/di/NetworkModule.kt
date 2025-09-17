package com.example.dailyexpensetracker.di

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    // Provides for Retrofit or other if needed, but placeholder for Firebase/Gemini
}