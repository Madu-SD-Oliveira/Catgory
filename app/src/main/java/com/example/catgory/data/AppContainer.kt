package com.example.catgory.data

import android.content.Context
import com.example.catgory.data.database.DatabaseProvider


class AppContainer(context: Context) {
    private val database = DatabaseProvider.getDatabase(context)

    /* DAOs */
    private val taskDao = database.taskDao()

    /* Repositories */
    val taskRepository = TaskRepository(taskDao)


}