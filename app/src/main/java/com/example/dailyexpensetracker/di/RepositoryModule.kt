package com.example.dailyexpensetracker.di

import com.example.dailyexpensetracker.data.remote.FirebaseDataSource
import com.example.dailyexpensetracker.data.remote.FirebaseExpenseDataSource
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideFirebaseDataSource(
        firebaseExpenseDataSource: FirebaseExpenseDataSource
    ): FirebaseDataSource {
        return firebaseExpenseDataSource
    }
}
