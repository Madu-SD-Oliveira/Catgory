package com.example.catgory.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String,
    val category: String,
    val createdAt: Long,
    @ColumnInfo(name = "completedAt")
    val completedAt: Long? = null,
    @ColumnInfo(name = "isDone")
    val isDone: Boolean
)