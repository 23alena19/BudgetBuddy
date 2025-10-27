package com.example.budgetbuddy.viewmodel

import android.app.Application
import androidx.lifecycle.*
import androidx.room.Room
import com.example.budgetbuddy.data.database.AppDatabase
import com.example.budgetbuddy.repository.ExpenseRepository
import kotlinx.coroutines.launch
import com.example.budgetbuddy.data.model.Expense


class ExpenseViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ExpenseRepository
    val allExpenses: LiveData<List<Expense>>

    init {
        val db = Room.databaseBuilder(
            application,
            AppDatabase::class.java, "budgetbuddy_db"
        ).build()
        val dao = db.expenseDao()
        repository = ExpenseRepository(dao)
        allExpenses = repository.allExpenses
    }

    fun addExpense(expense: Expense) = viewModelScope.launch {
        repository.insert(expense)
    }
}
