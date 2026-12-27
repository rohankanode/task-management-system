
package com.taskmanager.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskTest {

    @Test
    void shouldCreateTaskAndReturnAllFields() {
        Task newTask = new Task(
                101,
                "Java",
                "Learn Java",
                "HIGH",
                "PENDING"
        );

        assertEquals(101, newTask.getId());
        assertEquals("Java", newTask.getTitle());
        assertEquals("Learn Java", newTask.getDescription());
        assertEquals("HIGH", newTask.getPriority());
        assertEquals("PENDING", newTask.getStatus());
    }

    @Test
    void shouldUpdateAllTaskFieldsUsingSetters() {
        Task newTask = new Task(
                101,
                "Java",
                "Learn Java",
                "HIGH",
                "PENDING"
        );

        newTask.setId(102);
        newTask.setTitle("Spring Boot");
        newTask.setDescription("Learn Spring Boot");
        newTask.setPriority("MEDIUM");
        newTask.setStatus("COMPLETED");

        assertEquals(102, newTask.getId());
        assertEquals("Spring Boot", newTask.getTitle());
        assertEquals("Learn Spring Boot", newTask.getDescription());
        assertEquals("MEDIUM", newTask.getPriority());
        assertEquals("COMPLETED", newTask.getStatus());
    }

    @Test
    void shouldCompareTasksById() {
        Task firstTask = new Task(
                101, "Java", "Learn Java", "HIGH", "PENDING"
        );

        Task secondTask = new Task(
                102, "SQL", "Learn SQL", "MEDIUM", "PENDING"
        );

        assertTrue(firstTask.compareTo(secondTask) < 0);
        assertTrue(secondTask.compareTo(firstTask) > 0);
        assertEquals(0, firstTask.compareTo(firstTask));
    }
}
