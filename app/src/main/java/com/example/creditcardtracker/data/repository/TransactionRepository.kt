package com.example.creditcardtracker.data.repository

import com.example.creditcardtracker.data.db.TransactionDao
import com.example.creditcardtracker.data.model.Transaction
import kotlinx.coroutines.flow.Flow

class TransactionRepository(private val transactionDao: TransactionDao) {

    fun getAllTransactions(): Flow<List<Transaction>> = transactionDao.getAllTransactions()

    fun getTransactionsForCard(cardId: Long): Flow<List<Transaction>> = transactionDao.getTransactionsForCard(cardId)

    suspend fun insert(transaction: Transaction) {
        transactionDao.insert(transaction)
    }

    suspend fun delete(transaction: Transaction) {
        transactionDao.delete(transaction)
    }
}
