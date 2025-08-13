package com.example.creditcardtracker.ui.card

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun CreditCardScreen(viewModel: CreditCardViewModel) {
    val creditCards by viewModel.allCreditCards.collectAsState()
    var cardName by remember { mutableStateOf("") }
    var lastFour by remember { mutableStateOf("") }
    var minSpend by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Manage Credit Cards") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            // Add Card Form
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    OutlinedTextField(
                        value = cardName,
                        onValueChange = { cardName = it },
                        label = { Text("Card Name") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = lastFour,
                        onValueChange = { lastFour = it },
                        label = { Text("Last Four Digits") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = minSpend,
                        onValueChange = { minSpend = it },
                        label = { Text("Minimum Spend (Optional)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = {
                            val spend = minSpend.toDoubleOrNull() ?: 0.0
                            viewModel.insert(cardName, lastFour, spend)
                            // Reset fields
                            cardName = ""
                            lastFour = ""
                            minSpend = ""
                        },
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text("Add Card")
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // List of cards
            LazyColumn {
                items(creditCards) { card ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(text = card.cardName, style = MaterialTheme.typography.titleMedium)
                                Text(text = "**** **** **** ${card.lastFourDigits}", style = MaterialTheme.typography.bodyMedium)
                                if (card.minSpend > 0) {
                                    Text(text = "Min. Spend: $${card.minSpend}", style = MaterialTheme.typography.bodySmall)
                                }
                            }
                            IconButton(onClick = { viewModel.delete(card) }) {
                                Icon(Icons.Default.Delete, contentDescription = "Delete Card")
                            }
                        }
                    }
                }
            }
        }
    }
}
