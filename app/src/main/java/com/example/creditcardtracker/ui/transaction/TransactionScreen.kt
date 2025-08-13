package com.example.creditcardtracker.ui.transaction

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.creditcardtracker.data.model.Category
import com.example.creditcardtracker.data.model.CreditCard
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransactionScreen(viewModel: TransactionViewModel) {
    val transactions by viewModel.allTransactions.collectAsState()
    val cards by viewModel.allCards.collectAsState()
    val categories by viewModel.allCategories.collectAsState()

    var amount by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var selectedCreditCard by remember { mutableStateOf<CreditCard?>(null) }
    var selectedCategory by remember { mutableStateOf<Category?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Add Transaction") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            // Form
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = amount,
                onValueChange = { amount = it },
                label = { Text("Amount") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            DropdownSelector(
                label = "Credit Card",
                items = cards,
                selectedItem = selectedCreditCard,
                onItemSelected = { selectedCreditCard = it },
                itemToString = { it.cardName }
            )
            Spacer(modifier = Modifier.height(8.dp))
            DropdownSelector(
                label = "Category",
                items = categories,
                selectedItem = selectedCategory,
                onItemSelected = { selectedCategory = it },
                itemToString = { it.name }
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    val finalAmount = amount.toDoubleOrNull()
                    if (finalAmount != null && description.isNotBlank() && selectedCreditCard != null && selectedCategory != null) {
                        viewModel.insert(finalAmount, description, selectedCreditCard!!.id, selectedCategory!!.id)
                        // Reset fields
                        amount = ""
                        description = ""
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Add Transaction")
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text("Recent Transactions", style = MaterialTheme.typography.titleMedium)
            LazyColumn {
                items(transactions) { transaction ->
                    val card = cards.find { it.id == transaction.cardId }
                    val category = categories.find { it.id == transaction.categoryId }
                    ListItem(
                        headlineContent = { Text(transaction.description) },
                        supportingContent = {
                            Text("${card?.cardName ?: ""} | ${category?.name ?: ""}")
                        },
                        trailingContent = {
                            Column {
                                Text(String.format("$%.2f", transaction.amount))
                                Text(SimpleDateFormat("MM/dd", Locale.US).format(transaction.date))
                            }
                        }
                    )
                    Divider()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <T> DropdownSelector(
    label: String,
    items: List<T>,
    selectedItem: T?,
    onItemSelected: (T) -> Unit,
    itemToString: (T) -> String
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selectedItem?.let(itemToString) ?: "",
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            items.forEach { item ->
                DropdownMenuItem(
                    text = { Text(itemToString(item)) },
                    onClick = {
                        onItemSelected(item)
                        expanded = false
                    }
                )
            }
        }
    }
}
