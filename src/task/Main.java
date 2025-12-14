package task;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskManager taskManager = new TaskManager();

        while (true) {
            showMenu();
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> addTask(sc, taskManager);
                case 2 -> removeTask(sc, taskManager);
                case 3 -> updateTask(sc, taskManager);
                case 4 -> markTaskCompleted(sc, taskManager);
                case 5 -> taskManager.showAllTasks();
                case 6 -> searchTasks(sc, taskManager); // boş buraxılıb, lazım olsa doldur
                case 7 -> clearAllTasks(sc, taskManager);
                case 8 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Yanlış seçim, zəhmət olmasa yenidən cəhd edin.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n====== TASK MANAGER ======");
        System.out.println("1.Add task");
        System.out.println("2.Remove task");
        System.out.println("3.Update task");
        System.out.println("4.Mark task as completed");
        System.out.println("5.Show all tasks");
        System.out.println("6.Search tasks");
        System.out.println("7.Clear all tasks");
        System.out.println("8.Exit");
        System.out.print("Choose option: ");
    }

    private static void addTask(Scanner sc, TaskManager taskManager) {
        System.out.print("Enter title: ");
        String title = sc.nextLine();
        System.out.print("Enter description: ");
        String description = sc.nextLine();
        taskManager.addTask(title, description);
    }

    private static void removeTask(Scanner sc, TaskManager taskManager) {
        System.out.print("Enter id: ");
        int id = Integer.parseInt(sc.nextLine());
        taskManager.removeTask(id);
    }

    private static void updateTask(Scanner sc, TaskManager taskManager) {
        System.out.print("Enter id: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.print("Enter title: ");
        String title = sc.nextLine();
        System.out.print("Enter description: ");
        String description = sc.nextLine();
        taskManager.updateTask(id, title, description);
    }

    private static void markTaskCompleted(Scanner sc, TaskManager taskManager) {
        System.out.print("Enter id: ");
        int id = Integer.parseInt(sc.nextLine());
        taskManager.markCompletedTask(id);
    }

    private static void clearAllTasks(Scanner sc, TaskManager taskManager) {
        System.out.print("Eminsiniz? (yes/no): ");
        String answer = sc.nextLine();
        if (answer.equalsIgnoreCase("yes")) {
            taskManager.clearAllTasks();
        } else {
            System.out.println("Emeliyyat legv edildi");
        }
    }

    private static void searchTasks(Scanner sc, TaskManager taskManager) {
        System.out.print("Enter keyword to search: ");
        String keyword = sc.nextLine();
        taskManager.searchTask(keyword);
    }
}