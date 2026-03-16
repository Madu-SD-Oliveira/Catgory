package com.example.catgory.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.catgory.ui.viewmodel.AppViewModelFactory
import com.example.catgory.ui.viewmodel.TaskViewModel


@Composable
fun AppNavHost(
    navController: NavHostController,
    taskViewModel: TaskViewModel,
    viewModelFactory: AppViewModelFactory
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Tasks.route
    ) {

        composable(route = Screen.Tasks.route) {
            TasksScreen(viewModel = taskViewModel)
        }
    }
}