package com.tasktracker;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {
    private static final String FILE_NAME = "tasks.json";
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    /**
     * Метод загружает задачи из готовго JSON-файла
     * @return список задач или пустой список, если файл не существует
     */
    public static List<Task> loadTask() {
        try (Reader reader = new FileReader(FILE_NAME)) {
            Type type = new TypeToken<ArrayList<Task>>(){}.getType();
            List<Task> tasks = gson.fromJson(reader, type);
            return tasks != null ? tasks : new ArrayList<>();
        } catch (FileNotFoundException e) {
            return new ArrayList<>(); // Файла нет, возвращаем пустой список
        } catch (IOException e) {
            System.err.println("Error loading tasks: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Метод сохраняет задачи в JSON-файл
     * @param tasks список задач для сохранения
     */
    public static void saveTasks(List<Task> tasks) {
        try (Writer writer = new FileWriter(FILE_NAME)) {
            gson.toJson(tasks, writer);
        } catch (IOException e) {
            System.err.println("Error saving tasks: " + e.getMessage());
        }
    }
}

