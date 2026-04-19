package com.gastor.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.*
import com.gastor.app.ui.screens.*

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val context = LocalContext.current
    val savedPin = getSavedPin(context)

    NavHost(
        navController = navController,
        startDestination = if (savedPin != null) "login_pin" else "welcome"
    ) {

        composable("welcome") {
            WelcomeScreen(navController)
        }

        composable("login_pin") {
            LoginPinScreen(navController)
        }

        composable("create_pin") {
            CreatePinScreen(navController)
        }

        composable("confirm_pin/{pin}") { backStackEntry ->
            val pin = backStackEntry.arguments?.getString("pin") ?: ""
            ConfirmPinScreen(navController, pin)
        }

        composable("biometric") {
            BiometricScreen(navController)
        }

        composable("home") {
            HomeScreen(navController)
        }

        composable("add_expense") {
            AddExpenseScreen(navController)
        }

        composable("history") {
            HistoryScreen()
        }

        composable("statistics") {
            StatisticsScreen()
        }

        composable("add_income") {
            AddIncomeScreen(navController)
        }

        composable("settings") {
            SettingsScreen()
        }
    }
}