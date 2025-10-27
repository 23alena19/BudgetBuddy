package com.example.budgetbuddy.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.budgetbuddy.data.model.Expense
import com.example.budgetbuddy.data.dao.ExpenseDao

@Database(entities = [Expense::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun expenseDao(): ExpenseDao
}
