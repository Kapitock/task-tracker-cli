package com.tasktracker;

import java.util.List;

public class TaskManager {
    // Список задач
    private List<Task> tasks;

    /**
     * Метод для поиска задачи
     * @param id задачи
     * @return возвращает, найденную задачу либо null
     */
    private Task findTask(int id) {
        for (Task t : tasks) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }

    // Конструктор
    public TaskManager() {
        this.tasks = FileHandler.loadTask();
    }

    /**
     * 
     * @param description
     */
    public void addTask(String description) {
        int id = 0;
        for (Task t : tasks) {
            if (t.getId() > id) {
                id = t.getId();
            }
        }
        id = id + 1;

        tasks.add(new Task(id, description));
        FileHandler.saveTasks(tasks);
        System.out.println("Task added (ID: " + id + ")");
    }

    /**
     * Метод для обновления задач
     * @param id задачи
     * @param description содержание задачи
     */
    public void updateTask(int id, String description) {
        Task task = findTask(id);
        if (task != null) {
            task.setDescription(description);
            FileHandler.saveTasks(tasks);
            System.out.println("Task updated");
        } else {
            System.out.println("Task not found");
        }
    }

    /**
     * Метод для удаления задач
     * @param id задачи
     */
    public void deleteTask(int id) {
        Task task = findTask(id);
        if (task != null) {
            tasks.remove(task);
            FileHandler.saveTasks(tasks);
            System.out.println("Task deleted");
        } else {
            System.out.println("Task not found");
        }
    }

    /**
     * 
     * @param id
     * @param status
     */
    public void statusTask (int id, String status) {
        Task task = findTask(id);
        if (task != null) {
            task.setStatus(status);
            FileHandler.saveTasks(tasks);
            System.out.println("Task marked as " + status);
        } else {
            System.out.println("Task not found");
        }
    }

    /**
     * Метод для вывода задач по статусу
     * @param status "todo", "done", "in-progress", а так же, чтобы вывести
     * все задачи, нужно отправить "null"
     */
    public void outputOfTasksByStatus(String status) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks");
            return;
        }

        System.out.println("\nOutput of tasks by status:");
        for (Task t : tasks) {
            if (status == null || t.getStatus().equals(status)) {
                System.out.println(t.getId() + ") " + t.getDescription() + " (" + t.getStatus() + ")");
            }
        }
    }
}
