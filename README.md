# Task Management System

A Java-based Task Management System built to practise Core Java, Collections Framework, Stream API, and backend development concepts.

## Features

### Task Management (CRUD)
- Add tasks with input validation.
- Retrieve all tasks.
- Retrieve a task by ID using Optional.
- Update existing tasks.
- Delete tasks.

### Search and Filtering
- Search tasks by title (case-insensitive).
- Find a task by exact title using Optional.
- Filter tasks by status.
- Filter tasks by priority.

### Sorting
- Sort tasks by title.
- Sort tasks by priority (HIGH → MEDIUM → LOW).

### Stream API Operations
- Extract and sort task titles.
- Find unique task priorities.
- Count pending tasks.
- Check whether high-priority tasks exist.
- Check whether all tasks are completed.
- Check whether no pending or high-priority tasks exist.
- Group tasks by priority and status.
- Count tasks by priority and status.

### Validation
- Reject null tasks.
- Reject empty task titles.
- Prevent duplicate task IDs.
- Validate updated task details.
- Handle invalid search and filter inputs.

## Technologies Used
- Java 22
- Maven
- Git and GitHub
- Java Collections Framework
- Java Stream API
- Optional

## Project Structure

```text
src/main/java/
└── com/taskmanager/
    ├── Main.java
    ├── model/
    │   └── Task.java
    └── service/
        └── TaskService.java
```

## Running the Project

Run the tests:

```bash
./mvnw clean test
```

On Windows PowerShell:

```powershell
.\mvnw.cmd clean test
```

Run `Main.java` from your IDE to execute the application.

## Current Development Status

- [x] Initial project setup
- [x] Task model
- [x] CRUD operations
- [x] Search and filtering
- [x] Sorting
- [x] Stream API operations
- [x] Optional handling
- [x] Basic validation
- [ ] Unit testing
- [ ] REST API development
- [ ] Database integration