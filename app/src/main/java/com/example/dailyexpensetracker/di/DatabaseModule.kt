package com.example.dailyexpensetracker.di

import android.content.Context
import androidx.room.Room
import com.example.dailyexpensetracker.data.local.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "daily_expense_tracker_db"
        ).build()
    }

    @Provides
    fun provideExpenseDao(database: AppDatabase) = database.expenseDao()

    @Provides
    fun provideBudgetDao(database: AppDatabase) = database.budgetDao()

    @Provides
    fun provideCategoryDao(database: AppDatabase) = database.categoryDao()
}