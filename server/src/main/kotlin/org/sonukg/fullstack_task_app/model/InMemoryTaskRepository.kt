package org.sonukg.fullstack_task_app.model


class InMemoryTaskRepository : TaskRepository {
    private var tasks = listOf(
        Task("Cleaning", "Clean the house", Priority.LOW, completed = false),
        Task("Gardening", "Mow the lawn", Priority.MEDIUM, completed = false),
        Task("Shopping", "Buy the groceries", Priority.HIGH, completed = true),
        Task("Painting", "Paint the fence", Priority.LOW, completed = true),
        Task("Cooking", "Cook the dinner", Priority.MEDIUM, completed = false),
        Task("Relaxing", "Take a walk", Priority.HIGH, completed = true),
        Task("Exercising", "Go to the gym", Priority.LOW, completed = false),
        Task("Learning", "Read a book", Priority.MEDIUM, completed = true),
        Task("Snoozing", "Go for a nap", Priority.HIGH, completed = false),
        Task("Socializing", "Go to a party", Priority.HIGH, completed = true)
    )

    override fun allTasks(): List<Task> = tasks

    override fun tasksByPriority(priority: Priority) = tasks.filter {
        it.priority == priority
    }

    override fun taskByName(name: String) = tasks.find {
        it.title.equals(name, ignoreCase = true)
    }

    override fun addOrUpdateTask(task: Task) {
        var notFound = true

        tasks = tasks.map {
            if (it.title == task.title) {
                notFound = false
                task
            } else {
                it
            }
        }
        if (notFound) {
            tasks = tasks.plus(task)
        }
    }

    override fun removeTask(name: String): Boolean {
        val oldTasks = tasks
        tasks = tasks.filterNot { it.title == name }
        return oldTasks.size > tasks.size
    }
}