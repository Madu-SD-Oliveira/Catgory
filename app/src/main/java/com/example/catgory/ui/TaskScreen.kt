package com.example.catgory.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.catgory.data.TaskEntity
import com.example.catgory.ui.components.CatgoryTopBar
import com.example.catgory.ui.components.TaskContent
import com.example.catgory.ui.viewmodel.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TasksScreen(
    viewModel: TaskViewModel
) {
    val tasks by viewModel.tasks.collectAsState()
    val selectedCategory by viewModel.selectedCategoryState.collectAsState()
    val completedCount by viewModel.completedCount.collectAsState()

    //var showAddDialog by remember { mutableStateOf(false) }
    var showEditDialog by remember { mutableStateOf(false) }
    var taskToEdit by remember { mutableStateOf<TaskEntity?>(null) }
    val showAddDialog by viewModel.showAddDialog.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        CatgoryTopBar(
            selectedCategory = selectedCategory,
            completedCount = completedCount,
            totalCount = tasks.size,
            onCategorySelected = { viewModel.updateCategory(it) }
        )
        TaskContent(
            tasks = tasks,
            onDelete = { viewModel.deleteTask(it) },
            onEdit = {
                taskToEdit = it
                showEditDialog = true
            },
            onDone = { taskClick ->
                viewModel.updateTaskStatus(taskClick, taskClick.isDone)
            }
        )
    }

    /**
     * Add dialog
     */
    if (showAddDialog) {
        AddTaskDialog(
            onDismiss = { viewModel.onShowAddDialog(false) },
            onConfirm = { title, description, category, date ->

                viewModel.saveTask(
                    title,
                    description,
                    category,
                    date
                )
                viewModel.onShowAddDialog(false)
                // showAddDialog = false
            }
        )
    }

    /**
     * Edit dialog
     */
    if (showEditDialog && taskToEdit != null) {

        EditTaskDialog(
            taskToEdit = taskToEdit,
            onDismiss = {
                showEditDialog = false
                taskToEdit = null
            },
            onConfirm = { title, description, category, date ->

                viewModel.updateTask(
                    taskToEdit!!.copy(
                        title = title,
                        description = description,
                        category = category,
                        createdAt = taskToEdit!!.createdAt
                    )
                )
                showEditDialog = false
                taskToEdit = null
            }
        )
    }
}
