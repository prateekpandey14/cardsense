package com.example.creditcardtracker.ui.dashboard

import com.example.creditcardtracker.data.model.Category
import com.example.creditcardtracker.data.model.Transaction
import com.example.creditcardtracker.data.repository.CategoryRepository
import com.example.creditcardtracker.data.repository.TransactionRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import java.util.Date

@ExperimentalCoroutinesApi
class DashboardViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    private lateinit var transactionRepository: FakeTransactionRepository
    private lateinit var categoryRepository: FakeCategoryRepository
    private lateinit var viewModel: DashboardViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        transactionRepository = FakeTransactionRepository()
        categoryRepository = FakeCategoryRepository()
        viewModel = DashboardViewModel(transactionRepository, categoryRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `pieChartData is calculated correctly`() = runTest {
        // Given
        val categories = listOf(
            Category(id = 1, name = "Groceries"),
            Category(id = 2, name = "Utilities")
        )
        val transactions = listOf(
            Transaction(id = 1, amount = 100.0, description = "T1", date = Date(), cardId = 1, categoryId = 1),
            Transaction(id = 2, amount = 50.0, description = "T2", date = Date(), cardId = 1, categoryId = 2),
            Transaction(id = 3, amount = 200.0, description = "T3", date = Date(), cardId = 1, categoryId = 1)
        )
        categoryRepository.sendCategories(categories)
        transactionRepository.sendTransactions(transactions)

        // When
        viewModel = DashboardViewModel(transactionRepository, categoryRepository)
        val pieChartData = viewModel.pieChartData.first()

        // Then
        assertEquals(2, pieChartData.size)

        val groceriesData = pieChartData.find { it.categoryName == "Groceries" }
        assertEquals(300.0, groceriesData?.amount)

        val utilitiesData = pieChartData.find { it.categoryName == "Utilities" }
        assertEquals(50.0, utilitiesData?.amount)
    }
}

// Fake repositories for testing
class FakeTransactionRepository : TransactionRepository(transactionDao = null!!) {
    private val transactionsFlow = MutableStateFlow<List<Transaction>>(emptyList())
    fun sendTransactions(transactions: List<Transaction>) {
        transactionsFlow.value = transactions
    }
    override fun getAllTransactions(): Flow<List<Transaction>> = transactionsFlow
}

class FakeCategoryRepository : CategoryRepository(categoryDao = null!!) {
    private val categoriesFlow = MutableStateFlow<List<Category>>(emptyList())
    fun sendCategories(categories: List<Category>) {
        categoriesFlow.value = categories
    }
    override fun getAllCategories(): Flow<List<Category>> = categoriesFlow
}
