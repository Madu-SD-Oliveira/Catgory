package com.example.catgory.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.catgory.data.AppContainer

class AppViewModelFactory(
    private val container: AppContainer
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        return when {

            modelClass.isAssignableFrom(TaskViewModel::class.java) ->
                TaskViewModel(container.taskRepository) as T

            else -> throw IllegalArgumentException("Unknown ViewModel${modelClass.name}")

        }
    }
}