package com.example.creditcardtracker.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.creditcardtracker.data.model.Category
import com.example.creditcardtracker.data.model.Transaction
import com.example.creditcardtracker.data.repository.CategoryRepository
import com.example.creditcardtracker.data.repository.TransactionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

data class PieChartData(val categoryName: String, val amount: Double)

class DashboardViewModel(
    private val transactionRepository: TransactionRepository,
    private val categoryRepository: CategoryRepository
) : ViewModel() {

    private val _pieChartData = MutableStateFlow<List<PieChartData>>(emptyList())
    val pieChartData: StateFlow<List<PieChartData>> = _pieChartData.asStateFlow()

    init {
        viewModelScope.launch {
            combine(
                transactionRepository.getAllTransactions(),
                categoryRepository.getAllCategories()
            ) { transactions, categories ->
                processDataForPieChart(transactions, categories)
            }.collect {
                _pieChartData.value = it
            }
        }
    }

    private fun processDataForPieChart(transactions: List<Transaction>, categories: List<Category>): List<PieChartData> {
        return transactions
            .groupBy { it.categoryId }
            .map { (categoryId, transactionList) ->
                val category = categories.find { it.id == categoryId }
                PieChartData(
                    categoryName = category?.name ?: "Uncategorized",
                    amount = transactionList.sumOf { it.amount }
                )
            }
            .filter { it.amount > 0 }
    }
}

class DashboardViewModelFactory(
    private val transactionRepository: TransactionRepository,
    private val categoryRepository: CategoryRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DashboardViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DashboardViewModel(transactionRepository, categoryRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
