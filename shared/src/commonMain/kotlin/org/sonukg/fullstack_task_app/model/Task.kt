package org.sonukg.fullstack_task_app.model

import kotlinx.serialization.Serializable

@Serializable
data class Task(
    val title: String,
    val description: String,
    val priority: Priority,
    val completed: Boolean
)

enum class Priority {
    LOW, MEDIUM, HIGH, URGENT
}