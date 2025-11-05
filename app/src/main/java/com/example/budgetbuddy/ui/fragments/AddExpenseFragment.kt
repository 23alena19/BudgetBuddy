package com.example.budgetbuddy.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.budgetbuddy.R
import com.example.budgetbuddy.data.database.AppDatabase
import com.example.budgetbuddy.data.model.Expense
import com.example.budgetbuddy.repository.ExpenseRepository
import com.example.budgetbuddy.viewmodel.ExpenseViewModel
import com.example.budgetbuddy.viewmodel.ExpenseViewModelFactory

class AddExpenseFragment : Fragment() {

    private lateinit var viewModel: ExpenseViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_add_expense, container, false)

        // ✅ Ініціалізація бази, DAO, репозиторію та фабрики ViewModel
        val dao = AppDatabase.getDatabase(requireContext()).expenseDao()
        val repository = ExpenseRepository(dao)
        val factory = ExpenseViewModelFactory(repository)

        // ✅ Створюємо ViewModel через фабрику (обов’язково!)
        viewModel = ViewModelProvider(this, factory)[ExpenseViewModel::class.java]

        val titleInput = view.findViewById<EditText>(R.id.etTitle)
        val amountInput = view.findViewById<EditText>(R.id.etAmount)
        val addButton = view.findViewById<Button>(R.id.btnAddExpense)

        addButton.setOnClickListener {
            val title = titleInput.text.toString()
            val amount = amountInput.text.toString().toDoubleOrNull() ?: 0.0
            if (title.isNotEmpty() && amount > 0) {
                viewModel.addExpense(Expense(title = title, amount = amount))
                titleInput.text.clear()
                amountInput.text.clear()
            }
        }

        return view
    }
}
