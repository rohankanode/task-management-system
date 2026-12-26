package com.taskmanager;

import com.taskmanager.model.Task;
import com.taskmanager.service.TaskService;

import java.util.List;
import java.util.Optional;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        TaskService taskService = new TaskService();

//        try {
//            taskService.addTask(null);
//        } catch (IllegalArgumentException e) {
//            System.out.println("Error: " + e.getMessage());
//        }

        Task task1 = new Task(
                101, "Learn Java", "Understand Java Collections", "HIGH", "PENDING"
        );

        Task task2 = new Task(
                102, "Practice SQL", "Learn SQL queries", "MEDIUM", "IN_PROGRESS"
        );

        taskService.addTask(task1);
        taskService.addTask(task2);

//        try {
//            Task duplicateTask = new Task(
//                    101, "Java Spring", "Learn Spring Boot", "HIGH", "PENDING"
//            );
//
//            taskService.addTask(duplicateTask);
//
//        } catch (IllegalArgumentException e) {
//            System.out.println("Error: " + e.getMessage());
//        }

        // Retrieve all tasks
        List<Task> allTasks = taskService.getAllTasks();

        for (Task task : allTasks) {
            System.out.println(
                    task.getId() + " | " +
                            task.getTitle() + " | " +
                            task.getPriority() + " | " +
                            task.getStatus()
            );
        }

        // Retrieve task by ID
        Optional<Task> task = taskService.getTaskById(101);

        task.ifPresentOrElse(
                t -> System.out.println("Found: " + t.getTitle()),
                () -> System.out.println("Task not found")
        );

        // Filter tasks by status
        List<Task> pendingTasks = taskService.getTasksByStatus("PENDING");

        System.out.println("Pending Tasks:");

        for (Task tasks : pendingTasks) {
            System.out.println(tasks.getId() + " | " + tasks.getTitle());
        }

        // Filter tasks by priority
        List<Task> highPriorityTasks = taskService.getTasksByPriority("HIGH");

        System.out.println("High Priority Tasks:");

        for (Task tasks : highPriorityTasks) {
            System.out.println(tasks.getId() + " | " + tasks.getTitle());
        }

        List<Task> searchResults = taskService.searchTasksByTitle("java");

        System.out.println("Search Results:");

        for (Task matchingTask : searchResults) {
            System.out.println(
                    matchingTask.getId() + " | " + matchingTask.getTitle()
            );
        }

        Optional<Task> result = taskService.findTaskByTitle("Python");

        result.ifPresentOrElse(
                matchingTask -> System.out.println(matchingTask.getTitle()),
                () -> System.out.println("Task not found")
        );
    }
}