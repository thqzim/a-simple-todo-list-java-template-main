package org.example;
import java.util.ArrayList;
import java.util.List;

public class TodoList {

    private static class Task {
        String description;
        boolean done;

        Task(String description) {
            this.description = description;
            this.done = false;
        }
    }

    private List<Task> tasks = new ArrayList<>();

    public void add(String description) {
        if (description == null || description.trim().isEmpty()) {
            return;
        }
        tasks.add(new Task(description.trim()));
    }

    public void complete(String description) {
        if (description == null || description.trim().isEmpty()) {
            System.out.println("Please specify a task to complete.");
            return;
        }

        for (Task t : tasks) {
            if (t.description.equalsIgnoreCase(description.trim())) {
                t.done = true;
                return;
            }
        }
        System.out.println("Task not found: " + description);
    }

    public void all() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks in the list.");
            return;
        }

        System.out.println("All tasks:");
        for (Task t : tasks) {
            System.out.println("- " + t.description + (t.done ? " (done)" : ""));
        }
    }

    public void complete() {
        System.out.println("Completed tasks:");
        boolean any = false;

        for (Task t : tasks) {
            if (t.done) {
                System.out.println("- " + t.description);
                any = true;
            }
        }

        if (!any) {
            System.out.println("No completed tasks.");
        }
    }

    public void incomplete() {
        System.out.println("Incomplete tasks:");
        boolean any = false;

        for (Task t : tasks) {
            if (!t.done) {
                System.out.println("- " + t.description);
                any = true;
            }
        }

        if (!any) {
            System.out.println("No incomplete tasks.");
        }
    }

    public void clear() {
        tasks.clear();
        System.out.println("All tasks cleared.");
    }

    int size() {
        return tasks.size();
    }

    boolean contains(String description) {
        if (description == null) return false;

        for (Task t : tasks) {
            if (t.description.equalsIgnoreCase(description.trim())) {
                return true;
            }
        }
        return false;
    }

    boolean isDone(String description) {
        if (description == null) return false;

        for (Task t : tasks) {
            if (t.description.equalsIgnoreCase(description)) return t.done;
        }
        return false;
    }
}
    
