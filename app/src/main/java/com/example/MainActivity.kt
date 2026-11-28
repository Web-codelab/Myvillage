package com.example

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.work.*
import com.example.ui.screens.AdminScreen
import com.example.ui.screens.JokesScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.DirectoryViewModel
import com.example.worker.JokeWorker
import java.util.concurrent.TimeUnit

class MainActivity : ComponentActivity() {

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { _ ->
        // Permission result handled
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Request notification permission on Android 13+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }

        // Schedule periodic background joke notifications (approx 10-12 times a day)
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.NOT_REQUIRED)
            .build()

        val jokeWorkRequest = PeriodicWorkRequestBuilder<JokeWorker>(2, TimeUnit.HOURS)
            .setConstraints(constraints)
            .build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "jhp_jokes_periodic_work",
            ExistingPeriodicWorkPolicy.KEEP,
            jokeWorkRequest
        )

        setContent {
            MyApplicationTheme(darkTheme = true) {
                JHPMainApp()
            }
        }
    }
}

@Composable
fun JHPMainApp() {
    val viewModel: DirectoryViewModel = viewModel()
    var currentTab by remember { mutableStateOf(0) }

    Scaffold(
        containerColor = Color(0xFF090D16),
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xFF0F172A),
                contentColor = Color.White
            ) {
                NavigationBarItem(
                    icon = { Icon(imageVector = if (currentTab == 0) Icons.Default.Search else Icons.Outlined.Search, contentDescription = "Directory") },
                    label = { Text("Directory") },
                    selected = currentTab == 0,
                    onClick = { currentTab = 0 },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF818CF8),
                        selectedTextColor = Color(0xFF818CF8),
                        unselectedIconColor = Color(0xFF64748B),
                        unselectedTextColor = Color(0xFF64748B),
                        indicatorColor = Color(0xFF6366F1).copy(alpha = 0.2f)
                    )
                )
                NavigationBarItem(
                    icon = { Icon(imageVector = if (currentTab == 1) Icons.Default.SentimentVerySatisfied else Icons.Outlined.SentimentVerySatisfied, contentDescription = "Fun & Jokes") },
                    label = { Text("Jokes & Fun") },
                    selected = currentTab == 1,
                    onClick = { currentTab = 1 },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFFF472B6),
                        selectedTextColor = Color(0xFFF472B6),
                        unselectedIconColor = Color(0xFF64748B),
                        unselectedTextColor = Color(0xFF64748B),
                        indicatorColor = Color(0xFFEC4899).copy(alpha = 0.2f)
                    )
                )
                NavigationBarItem(
                    icon = { Icon(imageVector = if (currentTab == 2) Icons.Default.AdminPanelSettings else Icons.Outlined.AdminPanelSettings, contentDescription = "Admin") },
                    label = { Text("Admin") },
                    selected = currentTab == 2,
                    onClick = { currentTab = 2 },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFF34D399),
                        selectedTextColor = Color(0xFF34D399),
                        unselectedIconColor = Color(0xFF64748B),
                        unselectedTextColor = Color(0xFF64748B),
                        indicatorColor = Color(0xFF10B981).copy(alpha = 0.2f)
                    )
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (currentTab) {
                0 -> SearchScreen(
                    viewModel = viewModel,
                    onNavigateToAdmin = { currentTab = 2 }
                )
                1 -> JokesScreen()
                2 -> AdminScreen(
                    viewModel = viewModel,
                    onBack = { currentTab = 0 }
                )
            }
        }
    }
}
