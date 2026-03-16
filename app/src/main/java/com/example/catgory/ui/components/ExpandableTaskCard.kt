package com.example.catgory.ui.components

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.catgory.data.TaskEntity
import com.example.catgory.ui.theme.CatCategoryOther
import com.example.catgory.ui.theme.CatCategoryPersonal
import com.example.catgory.ui.theme.CatCategoryStudy
import com.example.catgory.ui.theme.CatCategoryUrgent
import com.example.catgory.ui.theme.CatCategoryWork
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * EXPANDABLE TASK CARD
 */
@Composable
fun ExpandableTaskCard(
    task: TaskEntity,
    onEdit: () -> Unit,
    onDone: (TaskEntity) -> Unit
) {

    var isExpanded by remember { mutableStateOf(false) }

    val formattedDate = remember(task.createdAt) {
        SimpleDateFormat("MMM dd, HH:mm", Locale.getDefault())
            .format(Date(task.createdAt))
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .alpha(if (task.isDone) 0.5f else 1f)
            .clickable { isExpanded = !isExpanded }
            .animateContentSize(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(MaterialTheme.colorScheme.surface)
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {

                    Text(
                        text = task.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        textDecoration =
                            if (task.isDone) TextDecoration.LineThrough
                            else TextDecoration.None
                    )

                    Text(
                        text = formattedDate,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                        )
                }

                val rotation by animateFloatAsState(if (isExpanded) 180f else 0f)


               Surface(
                    modifier = Modifier.size(24.dp),
                    shape = CircleShape,
                    color = if (task.isDone) Color.Gray else getCategoryColor(task.category)
               ) {
                    Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    modifier = Modifier.rotate(rotation)
                    )
               }
            }

            if (isExpanded) {

                Spacer(Modifier.height(12.dp))

                Text(
                    text = task.description,
                    style = MaterialTheme.typography.bodyMedium
                )

                Spacer(Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {

                    TextButton(onClick = onEdit) {
                        Text("Edit")
                    }

                    Spacer(Modifier.width(8.dp))

                    Button(
                        onClick = {
                            val updatedStatus = task.copy(isDone = !task.isDone)
                            onDone(updatedStatus)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (task.isDone) Color.Gray else MaterialTheme.colorScheme.primary)
                    )
                    {
                        Text(if (task.isDone) "Undone" else "Done", color = Color.White)
                    }
                }
            }
        }
    }
}

// CATEGORY COLOR
@Composable
fun getCategoryColor(category: String): Color {
    return when (category) {
        "Work" -> CatCategoryWork
        "Personal" -> CatCategoryPersonal
        "Study" -> CatCategoryStudy
        "Urgent" -> CatCategoryUrgent

        else -> CatCategoryOther
    }
}