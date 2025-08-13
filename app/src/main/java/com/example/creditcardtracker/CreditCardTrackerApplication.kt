package com.example.creditcardtracker

import android.app.Application
import com.example.creditcardtracker.data.db.AppDatabase
import com.example.creditcardtracker.data.repository.CategoryRepository
import com.example.creditcardtracker.data.repository.CreditCardRepository
import com.example.creditcardtracker.data.repository.TransactionRepository

class CreditCardTrackerApplication : Application() {

    // Using by lazy so the database and repositories are only created when they're needed
    // rather than when the application starts
    val database by lazy { AppDatabase.getDatabase(this) }
    val categoryRepository by lazy { CategoryRepository(database.categoryDao()) }
    val creditCardRepository by lazy { CreditCardRepository(database.creditCardDao()) }
    val transactionRepository by lazy { TransactionRepository(database.transactionDao()) }
}
