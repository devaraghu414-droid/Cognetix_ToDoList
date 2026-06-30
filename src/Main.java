import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        System.out.println("=========================================");
        System.out.println("   WELCOME TO TO-DO LIST CONSOLE APP");
        System.out.println("=========================================");

        boolean exit = false;
        while (!exit) {
            System.out.println("\n===========================");
            System.out.println(" TO-DO LIST APP");
            System.out.println("===========================");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Update Task Status");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            String choiceInput = scanner.nextLine().trim();
            switch (choiceInput) {
                case "1":
                    manager.addTask(scanner);
                    break;
                case "2":
                    manager.viewTasks();
                    break;
                case "3":
                    manager.updateTaskStatus(scanner);
                    break;
                case "4":
                    manager.deleteTask(scanner);
                    break;
                case "5":
                    System.out.println("Exiting the To-Do List App. Goodbye!");
                    exit = true;
                    break;
                default:
                    System.out.println("Error: Invalid choice. Please enter a option from 1 to 5.");
                    break;
            }
        }
        scanner.close();
    }
}
