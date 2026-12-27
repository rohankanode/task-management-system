package com.taskmanager.service;

import com.taskmanager.model.Task;

import java.util.*;
import java.util.stream.Collectors;

public class TaskService {
    private final Map<Integer, Task> tasks = new HashMap<>();

    public void addTask(Task task) {

        // Validation 1: Check null task
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null");
        }

        // Validation 2: Check empty title
        if (task.getTitle() == null || task.getTitle().isBlank()) {
            throw new IllegalArgumentException("Task title cannot be empty");
        }

        // Validation 3: Check duplicate ID
        if (tasks.containsKey(task.getId())) {
            throw new IllegalArgumentException("Task ID already exists");
        }

        // Store task
        tasks.put(task.getId(), task);

        System.out.println("Task added successfully!");
    }
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks.values());
    }

    public Optional<Task> getTaskById(int id) {
        return Optional.ofNullable(tasks.get(id));
    }

    public boolean updateTask(int id, Task updatedTask) {

        if (updatedTask == null) {
            throw new IllegalArgumentException("Updated task cannot be null");
        }

        if (updatedTask.getTitle() == null || updatedTask.getTitle().isBlank()) {
            throw new IllegalArgumentException("Task title cannot be empty");
        }

        if (!tasks.containsKey(id)) {
            return false;
        }

        updatedTask.setId(id);
        tasks.put(id, updatedTask);

        return true;
    }
    public boolean deleteTask(int id) {

        if (!tasks.containsKey(id)) {
            return false;
        }

        tasks.remove(id);

        return true;
    }

    public List<Task> getTasksByStatus(String status) {

        if (status == null || status.isBlank()) {
            return Collections.emptyList();
        }

        return tasks.values().stream()
                .filter(currentTask ->
                        currentTask.getStatus().equalsIgnoreCase(status))
                .toList();
    }
    public List<Task> getTasksByPriority(String priority) {

        if (priority == null || priority.isBlank()) {
            return Collections.emptyList();
        }

        return tasks.values().stream()
                .filter(currentTask ->
                        currentTask.getPriority().equalsIgnoreCase(priority))
                .toList();
    }

    public List<Task> searchTasksByTitle(String keyword) {

        List<Task> matchingTasks = new ArrayList<>();

        if (keyword == null || keyword.isBlank()) {
            return matchingTasks;
        }

        String searchKeyword = keyword.toLowerCase(Locale.ROOT);

        for (Task currentTask : tasks.values()) {
            if (currentTask.getTitle().toLowerCase(Locale.ROOT).contains(searchKeyword)) {
                matchingTasks.add(currentTask);
            }
        }

        return matchingTasks;
    }

    public List<String> getAllTaskTitles() {
        return tasks.values().stream()
                .map(Task::getTitle)
                .sorted()
                .toList();
    }

    public List<Task> getTasksSortedByPriority() {

        return tasks.values().stream()
                .sorted(Comparator.comparingInt(currentTask ->
                        switch (currentTask.getPriority().toUpperCase(Locale.ROOT)) {
                            case "HIGH" -> 1;
                            case "MEDIUM" -> 2;
                            case "LOW" -> 3;
                            default -> 4;
                        }))
                .toList();
    }

    public List<Task> getTasksSortedByTitle() {
        return tasks.values()
                .stream()
                .sorted(Comparator.comparing(Task::getTitle))
                .toList();
    }

    public List<String> getUniqueTaskPriorities() {
        return tasks.values()
                .stream()
                .map(Task::getPriority)
                .distinct()
                .toList();
    }

    public long countPendingTasks() {
        return tasks.values()
                .stream()
                .filter(currentTask -> currentTask.getStatus().equalsIgnoreCase("Pending"))
                .count();
    }

    public boolean hasHighPriorityTask() {
        return tasks.values()
                .stream()
                .anyMatch(currentTask ->
                        currentTask.getPriority().equalsIgnoreCase("HIGH"));
    }

    public boolean areAllTasksCompleted() {
        return tasks.values()
                .stream()
                .allMatch(currentTask ->
                        currentTask.getStatus().equalsIgnoreCase("COMPLETED"));
    }

    public boolean hasNoPendingTasks() {
        return tasks.values()
                .stream()
                .noneMatch(currentTask ->
                        currentTask.getStatus().equalsIgnoreCase("PENDING"));
    }

    public boolean hasNoHighPriorityTasks() {
        return tasks.values()
                .stream()
                .noneMatch(currentTask -> currentTask.getPriority().equalsIgnoreCase("High"));

    }

    public Map<String, List<Task>> groupTasksByPriority() {

        return tasks.values()
                .stream()
                .collect(Collectors.groupingBy(Task::getPriority));
    }

    public Map<String, List<Task>> groupTasksByStatus() {
        return tasks.values()
                .stream()
                .collect(Collectors.groupingBy(Task::getStatus));
    }

    public Map<String, Long> countTasksByPriority() {

        return tasks.values()
                .stream()
                .collect(Collectors.groupingBy(
                        Task::getPriority,
                        Collectors.counting()
                ));
    }

    public Map<String, Long> countTasksByStatus() {
        return tasks.values()
                .stream()
                .collect(Collectors.groupingBy(Task::getStatus, Collectors.counting()));
    }

    public Optional<Task> findTaskByTitle(String title) {
        if (title == null || title.isBlank()) {
            return Optional.empty();
        }

        return tasks.values().stream()
                .filter(currentTask ->
                        currentTask.getTitle().equalsIgnoreCase(title))
                .findFirst();
    }


    public boolean hasTasks() {
        return !tasks.isEmpty();
    }


}
