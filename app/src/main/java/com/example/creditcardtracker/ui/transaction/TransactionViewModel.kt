package com.example.creditcardtracker.ui.transaction

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.creditcardtracker.data.model.Category
import com.example.creditcardtracker.data.model.CreditCard
import com.example.creditcardtracker.data.model.Transaction
import com.example.creditcardtracker.data.repository.CategoryRepository
import com.example.creditcardtracker.data.repository.CreditCardRepository
import com.example.creditcardtracker.data.repository.TransactionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Date

class TransactionViewModel(
    private val transactionRepository: TransactionRepository,
    private val cardRepository: CreditCardRepository,
    private val categoryRepository: CategoryRepository
) : ViewModel() {

    private val _allTransactions = MutableStateFlow<List<Transaction>>(emptyList())
    val allTransactions: StateFlow<List<Transaction>> = _allTransactions.asStateFlow()

    private val _allCards = MutableStateFlow<List<CreditCard>>(emptyList())
    val allCards: StateFlow<List<CreditCard>> = _allCards.asStateFlow()

    private val _allCategories = MutableStateFlow<List<Category>>(emptyList())
    val allCategories: StateFlow<List<Category>> = _allCategories.asStateFlow()

    init {
        viewModelScope.launch {
            transactionRepository.getAllTransactions().collect { _allTransactions.value = it }
        }
        viewModelScope.launch {
            cardRepository.getAllCreditCards().collect { _allCards.value = it }
        }
        viewModelScope.launch {
            categoryRepository.getAllCategories().collect { _allCategories.value = it }
        }
    }

    fun insert(amount: Double, description: String, cardId: Long, categoryId: Long) = viewModelScope.launch {
        val transaction = Transaction(
            amount = amount,
            description = description,
            date = Date(), // Use current date for simplicity
            cardId = cardId,
            categoryId = categoryId
        )
        transactionRepository.insert(transaction)
    }
}

class TransactionViewModelFactory(
    private val transactionRepository: TransactionRepository,
    private val cardRepository: CreditCardRepository,
    private val categoryRepository: CategoryRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TransactionViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TransactionViewModel(transactionRepository, cardRepository, categoryRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
