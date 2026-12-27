package com.taskmanager.service;

import com.taskmanager.model.Task;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class TaskServiceTest {
    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskService();
    }

    @Test
    void shouldAddTaskSuccessfully() {
        Task newTask = new Task(101,
                "Learn Java",
                "Understand Java Collections",
                "HIGH",
                "PENDING");

        taskService.addTask(newTask);

        assertEquals(1, taskService.getAllTasks().size());

        assertEquals( "Learn Java",
                taskService.getTaskById(101).get().getTitle());
    }


    @Test
    void shouldThrowExceptionWhenAddingDuplicateTaskId() {

        // Arrange
        Task firstTask = new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        );

        Task duplicateTask = new Task(
                101, "Learn Spring", "Spring Boot basics", "MEDIUM", "PENDING"
        );

        taskService.addTask(firstTask);

        // Act and Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> taskService.addTask(duplicateTask)
        );

        // Verify only one task exists
        assertEquals(1, taskService.getAllTasks().size());
    }


    @Test
    void shouldThrowExceptionWhenAddingNullTask() {

        // Act and Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> taskService.addTask(null)
        );

        // Verify no task was added
        assertEquals(0, taskService.getAllTasks().size());
    }


    @Test
    void shouldThrowExceptionWhenTaskTitleIsEmpty() {

        // Arrange
        Task invalidTask = new Task(
                103,
                "   ",
                "Learn Java Collections",
                "HIGH",
                "PENDING"
        );

        // Act and Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> taskService.addTask(invalidTask)
        );

        // Verify no task was added
        assertEquals(0, taskService.getAllTasks().size());
    }


    @Test
    void shouldReturnTaskWhenIdExists() {

        // Arrange
        Task newTask = new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        );

        taskService.addTask(newTask);

        // Act
        Optional<Task> result = taskService.getTaskById(101);

        // Assert
        assertTrue(result.isPresent());
        assertEquals("Learn Java", result.get().getTitle());
    }


    @Test
    void shouldReturnEmptyOptionalWhenIdDoesNotExist() {

        // Act
        Optional<Task> result = taskService.getTaskById(999);

        // Assert
        assertTrue(result.isEmpty());
    }


    @Test
    void shouldUpdateTaskSuccessfully() {

        // Arrange
        Task originalTask = new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        );

        taskService.addTask(originalTask);

        Task updatedTask = new Task(
                101, "Learn Spring Boot", "Spring Boot basics", "MEDIUM", "IN_PROGRESS"
        );

        // Act
        boolean result = taskService.updateTask(101, updatedTask);

        // Assert
        assertTrue(result);

        Optional<Task> savedTask = taskService.getTaskById(101);

        assertTrue(savedTask.isPresent());
        assertEquals("Learn Spring Boot", savedTask.get().getTitle());
        assertEquals("MEDIUM", savedTask.get().getPriority());
        assertEquals("IN_PROGRESS", savedTask.get().getStatus());
    }


    @Test
    void shouldReturnFalseWhenUpdatingNonExistingTask() {

        // Arrange
        Task updatedTask = new Task(
                999, "Learn Spring Boot", "Spring Boot basics", "HIGH", "PENDING"
        );

        // Act
        boolean result = taskService.updateTask(999, updatedTask);

        // Assert
        assertFalse(result);
    }


    @Test
    void shouldThrowExceptionWhenUpdatedTaskIsNull() {

        // Act and Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> taskService.updateTask(101, null)
        );
    }


    @Test
    void shouldDeleteTaskSuccessfully() {

        // Arrange
        Task newTask = new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        );

        taskService.addTask(newTask);

        // Act
        boolean result = taskService.deleteTask(101);

        // Assert
        assertTrue(result);
        assertTrue(taskService.getTaskById(101).isEmpty());
        assertEquals(0, taskService.getAllTasks().size());
    }

    @Test
    void shouldReturnFalseWhenDeletingNonExistingTask() {

        // Act
        boolean result = taskService.deleteTask(999);

        // Assert
        assertFalse(result);
    }



    @Test
    void shouldReturnTasksFilteredByStatus() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        ));

        taskService.addTask(new Task(
                102, "Practice SQL", "SQL queries", "MEDIUM", "IN_PROGRESS"
        ));

        taskService.addTask(new Task(
                103, "Learn Spring", "Spring Boot", "HIGH", "PENDING"
        ));

        // Act
        List<Task> result = taskService.getTasksByStatus("PENDING");

        // Assert
        assertEquals(2, result.size());

        assertTrue(result.stream()
                .allMatch(currentTask ->
                        currentTask.getStatus().equalsIgnoreCase("PENDING")
                ));
    }


    @Test
    void shouldReturnTasksFilteredByPriority() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        ));

        taskService.addTask(new Task(
                102, "Practice SQL", "SQL queries", "MEDIUM", "PENDING"
        ));

        taskService.addTask(new Task(
                103, "Learn Spring", "Spring Boot", "HIGH", "IN_PROGRESS"
        ));

        // Act
        List<Task> result = taskService.getTasksByPriority("HIGH");

        // Assert
        assertEquals(2, result.size());

        assertTrue(result.stream()
                .allMatch(currentTask ->
                        currentTask.getPriority().equalsIgnoreCase("HIGH")
                ));
    }

    @Test
    void shouldSearchTasksByTitleIgnoringCase() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        ));

        taskService.addTask(new Task(
                102, "Practice SQL", "SQL queries", "MEDIUM", "PENDING"
        ));

        taskService.addTask(new Task(
                103, "Learn Java Spring", "Spring Boot", "HIGH", "IN_PROGRESS"
        ));

        // Act
        List<Task> result = taskService.searchTasksByTitle("JAVA");

        // Assert
        assertEquals(2, result.size());

        assertTrue(result.stream()
                .allMatch(currentTask ->
                        currentTask.getTitle()
                                .toLowerCase()
                                .contains("java")
                ));
    }

    @Test
    void shouldReturnEmptyListWhenNoTitleMatches() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        ));

        taskService.addTask(new Task(
                102, "Practice SQL", "SQL queries", "MEDIUM", "PENDING"
        ));

        // Act
        List<Task> result = taskService.searchTasksByTitle("Python");

        // Assert
        assertTrue(result.isEmpty());
    }


    @Test
    void shouldFindTaskByExactTitleIgnoringCase() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        ));

        // Act
        Optional<Task> result = taskService.findTaskByTitle("LEARN JAVA");

        // Assert
        assertTrue(result.isPresent());
        assertEquals(101, result.get().getId());
        assertEquals("Learn Java", result.get().getTitle());
    }

    @Test
    void shouldReturnEmptyOptionalWhenTitleDoesNotExist() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        ));

        // Act
        Optional<Task> result = taskService.findTaskByTitle("Learn Python");

        // Assert
        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnTasksSortedByTitle() {

        // Arrange
        taskService.addTask(new Task(
                101, "Spring Boot", "Learn Spring", "HIGH", "PENDING"
        ));

        taskService.addTask(new Task(
                102, "Java", "Learn Java", "MEDIUM", "PENDING"
        ));

        taskService.addTask(new Task(
                103, "Hibernate", "Learn Hibernate", "LOW", "PENDING"
        ));

        // Act
        List<Task> result = taskService.getTasksSortedByTitle();

        // Assert
        assertEquals(3, result.size());

        assertEquals("Hibernate", result.get(0).getTitle());
        assertEquals("Java", result.get(1).getTitle());
        assertEquals("Spring Boot", result.get(2).getTitle());
    }


    @Test
    void shouldReturnTasksSortedByPriority() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "LOW", "PENDING"
        ));

        taskService.addTask(new Task(
                102, "Practice SQL", "SQL queries", "HIGH", "PENDING"
        ));

        taskService.addTask(new Task(
                103, "Learn Spring", "Spring Boot", "MEDIUM", "PENDING"
        ));

        // Act
        List<Task> result = taskService.getTasksSortedByPriority();

        // Assert
        assertEquals(3, result.size());

        assertEquals("HIGH", result.get(0).getPriority());
        assertEquals("MEDIUM", result.get(1).getPriority());
        assertEquals("LOW", result.get(2).getPriority());
    }

    @Test
    void shouldGroupTasksByPriority() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        ));

        taskService.addTask(new Task(
                102, "Practice SQL", "SQL queries", "MEDIUM", "PENDING"
        ));

        taskService.addTask(new Task(
                103, "Learn Spring", "Spring Boot", "HIGH", "IN_PROGRESS"
        ));

        // Act
        Map<String, List<Task>> result = taskService.groupTasksByPriority();

        // Assert
        assertEquals(2, result.get("HIGH").size());
        assertEquals(1, result.get("MEDIUM").size());
        assertFalse(result.containsKey("LOW"));
    }

    @Test
    void shouldGroupTasksByStatus() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        ));

        taskService.addTask(new Task(
                102, "Practice SQL", "SQL queries", "MEDIUM", "COMPLETED"
        ));

        taskService.addTask(new Task(
                103, "Learn Spring", "Spring Boot", "HIGH", "PENDING"
        ));

        // Act
        Map<String, List<Task>> result = taskService.groupTasksByStatus();

        // Assert
        assertEquals(2, result.get("PENDING").size());
        assertEquals(1, result.get("COMPLETED").size());
        assertFalse(result.containsKey("IN_PROGRESS"));
    }

    @Test
    void shouldCountTasksByPriority() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        ));

        taskService.addTask(new Task(
                102, "Practice SQL", "SQL queries", "MEDIUM", "PENDING"
        ));

        taskService.addTask(new Task(
                103, "Learn Spring", "Spring Boot", "HIGH", "IN_PROGRESS"
        ));

        // Act
        Map<String, Long> result = taskService.countTasksByPriority();

        // Assert
        assertEquals(2L, result.get("HIGH"));
        assertEquals(1L, result.get("MEDIUM"));
        assertFalse(result.containsKey("LOW"));
    }

    @Test
    void shouldCountTasksByStatus() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        ));

        taskService.addTask(new Task(
                102, "Practice SQL", "SQL queries", "MEDIUM", "COMPLETED"
        ));

        taskService.addTask(new Task(
                103, "Learn Spring", "Spring Boot", "HIGH", "PENDING"
        ));

        // Act
        Map<String, Long> result = taskService.countTasksByStatus();

        // Assert
        assertEquals(2L, result.get("PENDING"));
        assertEquals(1L, result.get("COMPLETED"));
        assertFalse(result.containsKey("IN_PROGRESS"));
    }

    @Test
    void shouldCountPendingTasks() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        ));

        taskService.addTask(new Task(
                102, "Practice SQL", "SQL queries", "MEDIUM", "COMPLETED"
        ));

        taskService.addTask(new Task(
                103, "Learn Spring", "Spring Boot", "HIGH", "PENDING"
        ));

        // Act
        long result = taskService.countPendingTasks();

        // Assert
        assertEquals(2L, result);
    }

    @Test
    void shouldReturnTrueWhenHighPriorityTaskExists() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "MEDIUM", "PENDING"
        ));

        taskService.addTask(new Task(
                102, "Practice SQL", "SQL queries", "HIGH", "PENDING"
        ));

        // Act
        boolean result = taskService.hasHighPriorityTask();

        // Assert
        assertTrue(result);
    }

    @Test
    void shouldReturnFalseWhenNoHighPriorityTaskExists() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "MEDIUM", "PENDING"
        ));

        // Act
        boolean result = taskService.hasHighPriorityTask();

        // Assert
        assertFalse(result);
    }

    @Test
    void shouldReturnFalseWhenSomeTasksAreNotCompleted() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "HIGH", "COMPLETED"
        ));

        taskService.addTask(new Task(
                102, "Practice SQL", "SQL queries", "MEDIUM", "PENDING"
        ));

        // Act
        boolean result = taskService.areAllTasksCompleted();

        // Assert
        assertFalse(result);
    }

    @Test
    void shouldReturnTrueWhenNoPendingTasksExist() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "HIGH", "COMPLETED"
        ));

        taskService.addTask(new Task(
                102, "Practice SQL", "SQL queries", "MEDIUM", "COMPLETED"
        ));

        // Act
        boolean result = taskService.hasNoPendingTasks();

        // Assert
        assertTrue(result);
    }

    @Test
    void shouldReturnFalseWhenPendingTasksExist() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        ));

        // Act
        boolean result = taskService.hasNoPendingTasks();

        // Assert
        assertFalse(result);
    }

    @Test
    void shouldReturnTrueWhenNoHighPriorityTasksExist() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "MEDIUM", "PENDING"
        ));

        taskService.addTask(new Task(
                102, "Practice SQL", "SQL queries", "LOW", "COMPLETED"
        ));

        // Act
        boolean result = taskService.hasNoHighPriorityTasks();

        // Assert
        assertTrue(result);
    }

    @Test
    void shouldReturnFalseWhenHighPriorityTasksExist() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        ));

        // Act
        boolean result = taskService.hasNoHighPriorityTasks();

        // Assert
        assertFalse(result);
    }


    @Test
    void shouldReturnTrueWhenTasksExist() {

        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        ));

        assertTrue(taskService.hasTasks());
    }

    @Test
    void shouldReturnFalseWhenNoTasksExist() {

        assertFalse(taskService.hasTasks());
    }


    @Test
    void shouldReturnAllTaskTitlesInAlphabeticalOrder() {

        // Arrange
        taskService.addTask(new Task(
                101, "Spring Boot", "Learn Spring", "HIGH", "PENDING"
        ));

        taskService.addTask(new Task(
                102, "Java", "Learn Java", "MEDIUM", "PENDING"
        ));

        taskService.addTask(new Task(
                103, "Hibernate", "Learn Hibernate", "LOW", "COMPLETED"
        ));

        // Act
        List<String> result = taskService.getAllTaskTitles();

        // Assert
        assertEquals(3, result.size());
        assertEquals("Hibernate", result.get(0));
        assertEquals("Java", result.get(1));
        assertEquals("Spring Boot", result.get(2));
    }

    @Test
    void shouldReturnUniqueTaskPriorities() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        ));

        taskService.addTask(new Task(
                102, "Practice SQL", "SQL queries", "MEDIUM", "PENDING"
        ));

        taskService.addTask(new Task(
                103, "Learn Spring", "Spring Boot", "HIGH", "COMPLETED"
        ));

        // Act
        List<String> result = taskService.getUniqueTaskPriorities();

        // Assert
        assertEquals(2, result.size());
        assertTrue(result.contains("HIGH"));
        assertTrue(result.contains("MEDIUM"));
    }

    @Test
    void shouldReturnEmptyListWhenStatusIsNull() {

        List<Task> result = taskService.getTasksByStatus(null);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnEmptyListWhenStatusIsBlank() {

        List<Task> result = taskService.getTasksByStatus("   ");

        assertTrue(result.isEmpty());
    }


    @Test
    void shouldReturnEmptyListWhenPriorityIsNull() {

        List<Task> result = taskService.getTasksByPriority(null);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnEmptyListWhenPriorityIsBlank() {

        List<Task> result = taskService.getTasksByPriority("   ");

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnEmptyListWhenSearchKeywordIsNull() {

        List<Task> result = taskService.searchTasksByTitle(null);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnEmptyListWhenSearchKeywordIsBlank() {

        List<Task> result = taskService.searchTasksByTitle("   ");

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldThrowExceptionWhenUpdatedTaskHasEmptyTitle() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        ));

        Task updatedTask = new Task(
                101, "   ", "Updated description", "MEDIUM", "IN_PROGRESS"
        );

        // Act and Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> taskService.updateTask(101, updatedTask)
        );

        // Verify original task remains unchanged
        assertEquals(
                "Learn Java",
                taskService.getTaskById(101).get().getTitle()
        );
    }

    @Test
    void shouldPreserveOriginalTaskIdWhenUpdating() {

        // Arrange
        taskService.addTask(new Task(
                101, "Learn Java", "Java basics", "HIGH", "PENDING"
        ));

        Task updatedTask = new Task(
                999, "Learn Spring Boot", "Spring basics", "MEDIUM", "IN_PROGRESS"
        );

        // Act
        boolean result = taskService.updateTask(101, updatedTask);

        // Assert
        assertTrue(result);

        Task savedTask = taskService.getTaskById(101).get();

        assertEquals(101, savedTask.getId());
        assertEquals("Learn Spring Boot", savedTask.getTitle());
        assertTrue(taskService.getTaskById(999).isEmpty());
    }

    @Test
    void shouldReturnEmptyOptionalWhenTitleIsNull() {
        Optional<Task> result = taskService.findTaskByTitle(null);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnEmptyOptionalWhenTitleIsBlank() {
        Optional<Task> result = taskService.findTaskByTitle("   ");

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldPlaceUnknownPriorityTasksAtTheEnd() {
        taskService.addTask(
                new Task(101, "Java", "Learn Java", "HIGH", "PENDING")
        );

        taskService.addTask(
                new Task(102, "Other", "Other priority", "URGENT", "PENDING")
        );

        List<Task> sortedTasks = taskService.getTasksSortedByPriority();

        assertEquals(101, sortedTasks.get(0).getId());
        assertEquals(102, sortedTasks.get(1).getId());
    }

    @Test
    void shouldThrowExceptionWhenTaskTitleIsNull() {
        Task newTask = new Task(
                101, null, "Learn Java", "HIGH", "PENDING"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> taskService.addTask(newTask)
        );
    }

    @Test
    void shouldThrowExceptionWhenUpdatedTaskTitleIsNull() {
        taskService.addTask(
                new Task(101, "Java", "Learn Java", "HIGH", "PENDING")
        );

        Task updatedTask = new Task(
                101, null, "Updated description", "MEDIUM", "IN_PROGRESS"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> taskService.updateTask(101, updatedTask)
        );
    }

}
