package com.example.catgory.data

import kotlinx.coroutines.flow.Flow

class TaskRepository (
    private val taskDao: TaskDao
) {
    // CRUD OPERATIONS
    suspend fun insert(task: TaskEntity) = taskDao.insertTask(task)
    suspend fun delete(task: TaskEntity) = taskDao.deleteTask(task)
    suspend fun updateTask(task: TaskEntity) {
        taskDao.updateTask(task)
    }

    suspend fun updateStatusManual(taskId: Long, isDone: Boolean, completedAt: Long?) {
        taskDao.updateStatusManual(taskId, isDone, completedAt)
    }

    // FILTER FLOW OPERATIONS

    val doneTasks: Flow<List<TaskEntity>> = taskDao.getTasksByStatus(true)

    /*fun getAllTasks(): Flow<List<TaskEntity>> {
        return taskDao.getAllTasks()
    }
*/
    fun getAllTasks(): Flow<List<TaskEntity>> = taskDao.getAllTasks()
    fun getTasksByCategory(category: String): Flow<List<TaskEntity>> {
        return taskDao.getTasksByCategory(category)
    }

    fun completedTasks(isDone: Boolean) : Flow<List<TaskEntity>> {
        return taskDao.getTasksByStatus(isDone)
    }
}
