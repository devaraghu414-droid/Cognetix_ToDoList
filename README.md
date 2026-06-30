# Project 3: To-Do List App

A console-based Java application to add, view, toggle status, and delete tasks from a list.

## Features
- **Add Task**: Add tasks with short descriptions (validation prevents blank descriptions).
- **View Tasks**: Lists all tasks with descriptions, indices, and statuses (Pending or Completed).
- **Update Task Status**: Toggle task status between Pending and Completed by entering its 1-based index.
- **Delete Task**: Remove a task from the list by its index.
- **Validation**: Gracefully handles out-of-range indices and non-numeric inputs.

## How to Run

1. Navigate to the source folder:
   ```bash
   cd src
   ```

2. Compile all Java files:
   ```bash
   javac *.java
   ```

3. Run the application:
   ```bash
   java Main
   ```
