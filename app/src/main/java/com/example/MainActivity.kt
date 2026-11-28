package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.AdminScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.DirectoryViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme(darkTheme = true) {
                JHPApp()
            }
        }
    }
}

@Composable
fun JHPApp() {
    val viewModel: DirectoryViewModel = viewModel()
    var currentScreen by remember { mutableStateOf("search") }

    when (currentScreen) {
        "search" -> {
            SearchScreen(
                viewModel = viewModel,
                onNavigateToAdmin = { currentScreen = "admin" }
            )
        }
        "admin" -> {
            AdminScreen(
                viewModel = viewModel,
                onBack = { currentScreen = "search" }
            )
        }
    }
}
