package com.example.creditcardtracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.creditcardtracker.ui.MainScreen
import com.example.creditcardtracker.ui.theme.CreditCardTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CreditCardTrackerTheme {
                MainScreen(application as CreditCardTrackerApplication)
            }
        }
    }
}
