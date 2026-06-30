import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();

    public boolean validateInput(String input) {
        return input != null && !input.trim().isEmpty();
    }

    public Task findTaskByIndex(int index) {
        if (index >= 0 && index < tasks.size()) {
            return tasks.get(index);
        }
        return null;
    }

    public void addTask(Scanner scanner) {
        System.out.println("\n--- Add New Task ---");
        String description = "";
        while (true) {
            System.out.print("Enter task description: ");
            description = scanner.nextLine();
            if (validateInput(description)) {
                description = description.trim();
                break;
            }
            System.out.println("Error: Task description cannot be empty or only spaces. Please try again.");
        }
        
        Task task = new Task(description);
        tasks.add(task);
        System.out.println("Task added successfully!");
    }

    public void viewTasks() {
        System.out.println("\n====================");
        System.out.println(" TASK LIST");
        System.out.println("====================");
        if (tasks.isEmpty()) {
            System.out.println("(No tasks found)");
            System.out.println("--------------------");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i).toString());
        }
        System.out.println("--------------------");
    }

    public void updateTaskStatus(Scanner scanner) {
        System.out.println("\n--- Update Task Status ---");
        if (tasks.isEmpty()) {
            System.out.println("Error: No tasks available to update.");
            return;
        }

        viewTasks();
        int taskNumber = getIntegerInput(scanner, "Enter task number to toggle status: ");
        int index = taskNumber - 1;

        Task task = findTaskByIndex(index);
        if (task == null) {
            System.out.println("Error: Task number out of range.");
            return;
        }

        task.toggleStatus();
        System.out.println("Task status updated successfully!");
        System.out.println("Updated: \"" + task.getDescription() + "\" status is now [" + task.getStatus() + "]");
    }

    public void deleteTask(Scanner scanner) {
        System.out.println("\n--- Delete Task ---");
        if (tasks.isEmpty()) {
            System.out.println("Error: No tasks available to delete.");
            return;
        }

        viewTasks();
        int taskNumber = getIntegerInput(scanner, "Enter task number to delete: ");
        int index = taskNumber - 1;

        Task task = findTaskByIndex(index);
        if (task == null) {
            System.out.println("Error: Task number out of range.");
            return;
        }

        tasks.remove(index);
        System.out.println("Task deleted successfully!");
        System.out.println("Removed: \"" + task.getDescription() + "\"");
    }

    private int getIntegerInput(Scanner scanner, String prompt) {
        int val = -1;
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                val = Integer.parseInt(raw);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid number format. Please enter a valid task number (integer).");
            }
        }
        return val;
    }
}
