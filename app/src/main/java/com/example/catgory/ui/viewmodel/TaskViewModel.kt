package com.example.catgory.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.catgory.data.TaskEntity
import com.example.catgory.data.TaskRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    private val _navigationEvents = MutableSharedFlow<NavigationEvent>()
    val navigationEvents = _navigationEvents.asSharedFlow()

    sealed class NavigationEvent {
        object OpenAddTaskDialog : NavigationEvent()
    }

    // Dialog State
    private val _showAddDialog = MutableStateFlow(false)
    val showAddDialog = _showAddDialog.asStateFlow()

    fun onShowAddDialog(show: Boolean) {
        _showAddDialog.value = show
    }

    fun openAddTaskDialog() {
        _showAddDialog.value = true
    }

    // Selected category state
    private val selectedCategory = MutableStateFlow("All")
    val selectedCategoryState = selectedCategory.asStateFlow()

    /**
     * Number of completed tasks
     */
    val completedCount = repository.doneTasks
        .map { it.size }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    /**
     * Task list filtered by selected category
     */
    val tasks = selectedCategory
        .flatMapLatest { category ->
            if (category == "All") repository.getAllTasks()
            else repository.getTasksByCategory(category)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    /**
     * Save a new task
     */
    fun saveTask(
        title: String,
        description: String,
        category: String,
        createdAt: String
    ) {
        viewModelScope.launch {

            val newTask = TaskEntity(
                title = title,
                description = description,
                category = category,
                createdAt = System.currentTimeMillis(),
                isDone = false
            )

            repository.insert(newTask)
        }
    }

    /**
     * Delete task
     */
    fun deleteTask(task: TaskEntity) {
        viewModelScope.launch {
            repository.delete(task)
        }
    }

    /**
     * Mark task as done
     */
    fun updateTaskStatus(task: TaskEntity, isDone: Boolean) {
        println("CATDEBUG: Tarea actual: ${task.isDone} -> Nuevo Status: $isDone")
        viewModelScope.launch(Dispatchers.IO) {
            val timestamp = if (isDone) System.currentTimeMillis() else null
            repository.updateStatusManual(task.id, isDone, timestamp)
        }
    }
    /**
     *  Update a existing task
     */
    fun updateTask(task: TaskEntity) {
        viewModelScope.launch {
            repository.updateTask(task)
        }
    }

    /**
     * Update category filter
     */
    fun updateCategory(category: String) {
        selectedCategory.value = category
    }
}