
package com.taskmanager;

import com.taskmanager.model.Task;
import com.taskmanager.service.TaskService;

import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {

        TaskService taskService = new TaskService();

        // Create sample tasks
        Task task1 = new Task(
                101, "Learn Java", "Understand Java Collections", "HIGH", "PENDING"
        );

        Task task2 = new Task(
                102, "Practice SQL", "Learn SQL queries", "MEDIUM", "IN_PROGRESS"
        );

        // Add tasks
        taskService.addTask(task1);
        taskService.addTask(task2);

        // Retrieve all tasks
        System.out.println("\nAll Tasks:");

        List<Task> allTasks = taskService.getAllTasks();

        for (Task currentTask : allTasks) {
            System.out.println(
                    currentTask.getId() + " | " +
                            currentTask.getTitle() + " | " +
                            currentTask.getPriority() + " | " +
                            currentTask.getStatus()
            );
        }

        // Retrieve task by ID
        System.out.println("\nFind Task By ID:");

        Optional<Task> taskById = taskService.getTaskById(101);

        taskById.ifPresentOrElse(
                currentTask -> System.out.println("Found: " + currentTask.getTitle()),
                () -> System.out.println("Task not found")
        );

        // Filter tasks by status
        System.out.println("\nPending Tasks:");

        List<Task> pendingTasks = taskService.getTasksByStatus("PENDING");

        for (Task currentTask : pendingTasks) {
            System.out.println(
                    currentTask.getId() + " | " + currentTask.getTitle()
            );
        }

        // Search tasks by title keyword
        System.out.println("\nSearch Results:");

        List<Task> searchResults = taskService.searchTasksByTitle("java");

        for (Task currentTask : searchResults) {
            System.out.println(
                    currentTask.getId() + " | " + currentTask.getTitle()
            );
        }

        // Find task by exact title
        System.out.println("\nFind Task By Exact Title:");

        Optional<Task> result = taskService.findTaskByTitle("Practice SQL");

        result.ifPresentOrElse(
                currentTask -> System.out.println(currentTask.getTitle()),
                () -> System.out.println("Task not found")
        );
    }
}
