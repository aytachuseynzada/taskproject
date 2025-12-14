package task;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskManager taskManager = new TaskManager();
        while (true) {
            System.out.println("\n====== TASK MANAGER ======");
            System.out.println("1.Add task");
            System.out.println("2.Remove task");
            System.out.println("3.Update task");
            System.out.println("4.Mark task as completed");
            System.out.println("5.Show all tasks");
            System.out.println("6.Search tasks");
            System.out.println("7.Clear all tasks");
            System.out.println("8.Exit");
            System.out.println("Choose option: ");

            int choice = Integer.parseInt(sc.nextLine());

           if(choice == 1) {
               System.out.println("Enter title");
               var title = sc.nextLine();
               System.out.println("Enter description");
               var description = sc.nextLine();
               taskManager.addTask(title, description);
           }
            if(choice == 2) {
                System.out.println("Enter id");
                var id = sc.nextInt();
                taskManager.removeTask(id);
            }
            if(choice == 3) {
                System.out.println("Enter id");
                var id = sc.nextInt();
                System.out.println("Enter title");
                var title = sc.nextLine();
                System.out.println("Enter description");
                var description = sc.nextLine();
                taskManager.updateTask(id, title, description);
            }
            if(choice == 4) {
                System.out.println("Enter id");
                var id = sc.nextInt();
                taskManager.markCompletedTask(id);
            }

            if(choice == 5) {
                taskManager.showAllTasks();
            }

            if(choice == 6) {

            }

            if(choice == 7) {
                System.out.print("Eminsiniz? (yes/no): ");
                sc.nextLine();
                var answer = sc.nextLine();
                if (answer.equalsIgnoreCase("yes")) {
                    taskManager.clearAllTasks();
                } else {
                    System.out.println("Emeliyyat legv edildi");
                }
            }

            else if (choice == 8) {
                return;
            }
        }
    }
}