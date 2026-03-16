package com.example.catgory.ui

sealed class Screen(val route: String) {
    object Tasks : Screen("tasks")
}
