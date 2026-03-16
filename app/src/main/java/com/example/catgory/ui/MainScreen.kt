package com.example.catgory.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.catgory.ui.viewmodel.AppViewModelFactory
import com.example.catgory.ui.viewmodel.TaskViewModel


@Composable
fun MainScreen(
    viewModelFactory: AppViewModelFactory
) {
    val navController = rememberNavController()
    val taskViewModel: TaskViewModel = viewModel(factory = viewModelFactory)
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val route = navBackStackEntry?.destination?.route
    val currentRoute = route ?: Screen.Tasks.route
    println("Current route: $currentRoute")

    Scaffold(
        floatingActionButton = {
            when (currentRoute) {
                Screen.Tasks.route -> {
                    FloatingActionButton(
                        onClick = { taskViewModel.openAddTaskDialog() },
                        containerColor = MaterialTheme.colorScheme.secondary
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null)
                    }
                }
            }
        }

    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            AppNavHost(
                navController = navController,
                viewModelFactory = viewModelFactory,
                taskViewModel = taskViewModel,
            )
        }
    }
}