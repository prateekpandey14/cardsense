package com.example.creditcardtracker.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.creditcardtracker.CreditCardTrackerApplication
import com.example.creditcardtracker.ui.card.CreditCardScreen
import com.example.creditcardtracker.ui.card.CreditCardViewModelFactory
import com.example.creditcardtracker.ui.category.CategoryScreen
import com.example.creditcardtracker.ui.category.CategoryViewModelFactory
import com.example.creditcardtracker.ui.dashboard.DashboardScreen
import com.example.creditcardtracker.ui.dashboard.DashboardViewModelFactory
import com.example.creditcardtracker.ui.transaction.TransactionScreen
import com.example.creditcardtracker.ui.transaction.TransactionViewModelFactory

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Dashboard : Screen("dashboard", "Dashboard", Icons.Default.Dashboard)
    object Transactions : Screen("transactions", "Transactions", Icons.Default.Receipt)
    object Cards : Screen("cards", "Cards", Icons.Default.AccountBalanceWallet)
    object Categories : Screen("categories", "Categories", Icons.Default.Category)
}

val bottomNavItems = listOf(
    Screen.Dashboard,
    Screen.Transactions,
    Screen.Cards,
    Screen.Categories
)

@Composable
fun AppNavHost(navController: NavHostController, app: CreditCardTrackerApplication) {
    NavHost(navController = navController, startDestination = Screen.Dashboard.route) {
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                viewModel = viewModel(
                    factory = DashboardViewModelFactory(app.transactionRepository, app.categoryRepository)
                )
            )
        }
        composable(Screen.Transactions.route) {
            TransactionScreen(
                viewModel = viewModel(
                    factory = TransactionViewModelFactory(app.transactionRepository, app.creditCardRepository, app.categoryRepository)
                )
            )
        }
        composable(Screen.Cards.route) {
            CreditCardScreen(
                viewModel = viewModel(
                    factory = CreditCardViewModelFactory(app.creditCardRepository)
                )
            )
        }
        composable(Screen.Categories.route) {
            CategoryScreen(
                viewModel = viewModel(
                    factory = CategoryViewModelFactory(app.categoryRepository)
                )
            )
        }
    }
}
