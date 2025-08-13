package com.example.creditcardtracker.data.repository

import com.example.creditcardtracker.data.db.CreditCardDao
import com.example.creditcardtracker.data.model.CreditCard
import kotlinx.coroutines.flow.Flow

class CreditCardRepository(private val creditCardDao: CreditCardDao) {

    fun getAllCreditCards(): Flow<List<CreditCard>> = creditCardDao.getAllCreditCards()

    suspend fun insert(creditCard: CreditCard) {
        creditCardDao.insert(creditCard)
    }

    suspend fun update(creditCard: CreditCard) {
        creditCardDao.update(creditCard)
    }

    suspend fun delete(creditCard: CreditCard) {
        creditCardDao.delete(creditCard)
    }
}
