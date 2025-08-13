package com.example.creditcardtracker.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "credit_cards")
data class CreditCard(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val cardName: String,
    val lastFourDigits: String,
    val minSpend: Double = 0.0,
    val trackingPeriod: String = "Yearly" // e.g., "Yearly", "Quarterly"
)
