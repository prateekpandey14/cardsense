package com.example.creditcardtracker.ui.card

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.creditcardtracker.data.model.CreditCard
import com.example.creditcardtracker.data.repository.CreditCardRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class CreditCardViewModel(private val repository: CreditCardRepository) : ViewModel() {

    private val _allCreditCards = MutableStateFlow<List<CreditCard>>(emptyList())
    val allCreditCards: StateFlow<List<CreditCard>> = _allCreditCards.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getAllCreditCards()
                .catch { exception ->
                    // Handle error
                }
                .collect { cards ->
                    _allCreditCards.value = cards
                }
        }
    }

    fun insert(cardName: String, lastFour: String, minSpend: Double) = viewModelScope.launch {
        if (cardName.isNotBlank() && lastFour.isNotBlank()) {
            val card = CreditCard(
                cardName = cardName,
                lastFourDigits = lastFour,
                minSpend = minSpend
            )
            repository.insert(card)
        }
    }

    fun delete(creditCard: CreditCard) = viewModelScope.launch {
        repository.delete(creditCard)
    }
}

class CreditCardViewModelFactory(private val repository: CreditCardRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CreditCardViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CreditCardViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
