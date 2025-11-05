package com.example.budgetbuddy.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.budgetbuddy.R
import com.example.budgetbuddy.data.database.AppDatabase
import com.example.budgetbuddy.repository.ExpenseRepository
import com.example.budgetbuddy.viewmodel.ExpenseViewModel
import com.example.budgetbuddy.viewmodel.ExpenseViewModelFactory
import kotlinx.coroutines.launch

class StatisticsFragment : Fragment() {

    private lateinit var viewModel: ExpenseViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_statistics, container, false)

        val tvTotalExpenses = view.findViewById<TextView>(R.id.tvTotalExpenses)
        val tvExpenseCount = view.findViewById<TextView>(R.id.tvExpenseCount)

        // ✅ Ініціалізація ViewModel
        val dao = AppDatabase.getDatabase(requireContext()).expenseDao()
        val repository = ExpenseRepository(dao)
        val factory = ExpenseViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[ExpenseViewModel::class.java]

        // ✅ Спостерігаємо за даними
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.expenses.collect { expenses ->
                val total = expenses.sumOf { it.amount }
                val count = expenses.size

                tvTotalExpenses.text = "Загальна сума: ₴%.2f".format(total)
                tvExpenseCount.text = "Кількість витрат: $count"
            }
        }

        return view
    }
}
