data class Task(
    val id: Int,
    var title: String,
    var completed: Boolean = false
)

class TaskManager {

    private val tasks = mutableListOf<Task>()
    private var nextId = 1

    fun addTask(title: String) {
        val task = Task(nextId++, title)
        tasks.add(task)
        println("Task added successfully!")
    }

    fun viewTasks() {
        if (tasks.isEmpty()) {
            println("No tasks available.")
            return
        }

        println("\n------ TASK LIST ------")
        tasks.forEach { task ->
            val status = if (task.completed) "Completed" else "Pending"
            println("${task.id}. ${task.title} - $status")
        }
    }

    fun completeTask(id: Int) {
        val task = tasks.find { it.id == id }

        if (task != null) {
            task.completed = true
            println("Task marked as completed.")
        } else {
            println("Task not found.")
        }
    }

    fun deleteTask(id: Int) {
        val removed = tasks.removeIf { it.id == id }

        if (removed) {
            println("Task deleted successfully.")
        } else {
            println("Task not found.")
        }
    }
}

fun main() {

    val manager = TaskManager()

    while (true) {

        println(
            """
            
=========== TASK MANAGER ===========
1. Add Task
2. View Tasks
3. Complete Task
4. Delete Task
5. Exit
====================================
Choose an option:
            """.trimIndent()
        )

        when (readln()) {

            "1" -> {
                print("Enter task title: ")
                val title = readln()
                manager.addTask(title)
            }

            "2" -> manager.viewTasks()

            "3" -> {
                print("Enter task ID to complete: ")
                val id = readln().toIntOrNull()

                if (id != null) {
                    manager.completeTask(id)
                } else {
                    println("Invalid ID.")
                }
            }

            "4" -> {
                print("Enter task ID to delete: ")
                val id = readln().toIntOrNull()

                if (id != null) {
                    manager.deleteTask(id)
                } else {
                    println("Invalid ID.")
                }
            }

            "5" -> {
                println("Thank you for using Task Manager!")
                break
            }

            else -> println("Invalid choice. Try again.")
        }
    }
}