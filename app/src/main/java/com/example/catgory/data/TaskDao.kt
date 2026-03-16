package com.example.catgory.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Index
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Entity(
    tableName = "tasks",
    indices = [Index(value = ["category"])]
)

@Dao
interface TaskDao {

    // CRUD OPERATIONS
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskEntity)
    @Delete
    suspend fun deleteTask(task: TaskEntity)
    @Update(onConflict = OnConflictStrategy.REPLACE)
    suspend fun updateTask(task: TaskEntity)

    @Query("UPDATE tasks SET isDone = :isDone, completedAt = :completedAt WHERE id = :taskId")
    suspend fun updateStatusManual(taskId: Long, isDone: Boolean, completedAt: Long?)

    // FILTER OPERATIONS
    @Query("SELECT * FROM tasks ORDER BY createdAt ASC")
    fun getAllTasks(): Flow<List<TaskEntity>>
    @Query("SELECT * FROM tasks WHERE isDone = :isDone ORDER BY createdAt ASC")
    fun getTasksByStatus(isDone: Boolean): Flow<List<TaskEntity>>
    @Query("SELECT * FROM tasks WHERE category = :category ORDER BY isDone ASC, createdAt DESC")
    fun getTasksByCategory(category: String): Flow<List<TaskEntity>>

}