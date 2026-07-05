package com.tasktracker;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task {
    // Скрытые поля
    private int id;
    private String description;
    private String status; // "todo", "in-progress", "done"
    private String createdAt;
    private String updatedAt;

    // Конструктор создания новой задачи
    public Task(int id, String description) {
        this.id = id;
        this.description = description;
        this.status = "todo";
        String now = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        this.createdAt = now;
        this.updatedAt = now;
    }

    // Конструктор для JSON
    public Task() {
    }

    // Геттеры
    public int getId() {
        return this.id;
    }

    public String getDescription() {
        return this.description;
    }

    public String getStatus() {
        return this.status;
    }

    public String getCreatedAt() {
        return this.createdAt;
    }

    public String getUpdatedAt() {
        return this.updatedAt;
    }

    // Сеттеры
    public void setId(int id) {
        this.id = id;
    }

    public void setDescription(String description) {
        this.description = description;
        updateTime();
    }

    public void setStatus(String status) {
        this.status = status;
        updateTime();
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    // Метод для обновления временной метки
    private void updateTime() {
        this.updatedAt = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }

    // Вывод всей информации задачи
    public String taskInformation() {
        return String.format(
                "ID: %d\n" +
                        "Description: %s\n" +
                        "Status: %s\n" +
                        "Created: %s\n" +
                        "Updated: %s\n",
                id, description, status, createdAt, updatedAt);
    }
}
