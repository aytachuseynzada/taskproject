package task;

import java.util.ArrayList;

public class TaskManager {
    private ArrayList<Task> tasks = new ArrayList<>();
    private Integer nextId = 1;

    public void addTask(String title, String description) {
        var task = new Task(nextId++, title, description, false);
        tasks.add(task);
    }
    public void removeTask(Integer id) {
        var task = getTaskById(id);
        if (task == null) {
            System.out.println("Bele bir task yoxdur");
        }
        else tasks.remove(id);
    }
    public void updateTask(Integer id, String title, String description) {
        var task = getTaskById(id);
            if( task==null ) {
                System.out.println("Bu idli task tapilmadi");
            }
            else{
                task.setTitle(title);
                task.setDescription(description);
            }
    }
    private Task getTaskById(Integer id) {
        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                return task;
            }
        }
        return null;
    }
    public void markCompletedTask(Integer id) {
        var task = getTaskById(id);
        if( task==null ) {
            System.out.println("Bu idli task tapilmadi");
        }
        else {
            task.markAsCompleted();
            System.out.println("Task tamamlandi kimi isarelendi");
        }
    }
    public void showAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Tapsiriq movcud deyil");
            return;
        }
        for (Task task : tasks) {
            System.out.println(task);
        }
    }
    public void searchTask(String keyword) {

    }
    public void clearAllTasks() {
        tasks.clear();
        System.out.println("Butun tapsiriqlar silindi");
    }
}
