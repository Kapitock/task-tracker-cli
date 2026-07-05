package com.tasktracker;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        if(args.length == 0) {
            System.out.println("Usage: task-traker-cli <command> [arguments]");
            System.out.println("Commands: add, update, delete, mark-in-progress, mark-done, list");
            return;
        }
        
        TaskManager taskManager = new TaskManager();
        String cmd = args[0];

        try {
            switch(cmd) {
                case "add":
                    if(args.length < 2) {
                        System.out.println("Error: Need description!");
                        return;
                    }
                    taskManager.addTask(String.join(" ", Arrays.copyOfRange(args, 1, args.length)));
                    break;
                
                case "update":
                    if(args.length < 3) {
                        System.out.println("Usage: update <id> <description>");
                        return;
                    }
                    taskManager.updateTask(Integer.parseInt(args[1]), String.join(" ", Arrays.copyOfRange(args, 2, args.length)));                   
                    break;
                
                case "list":
                    if(args.length == 1) {
                        taskManager.outputOfTasksByStatus(null);
                    } else {
                        taskManager.outputOfTasksByStatus(args[1]);
                    }
                    break;
                
                case "delete":
                    if(args.length < 2) {
                        System.out.println("Usage: delete <id>");
                        return;
                    }
                    taskManager.deleteTask(Integer.parseInt(args[1]));
                    break;

                case "mark-in-progress":
                    if(args.length < 2) {
                        System.out.println("Usage: mark-in-progress <id>");
                        return;
                    }
                    taskManager.statusTask(Integer.parseInt(args[1]), "in-progress");
                    break;

                case "mark-done":
                    if(args.length < 2) {
                        System.out.println("Usage: mark-done <id>");
                        return;
                    }
                    taskManager.statusTask(Integer.parseInt(args[1]), "done");
                    break;

                default:
                    System.out.println("Unknown command: " + cmd);
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: ID must be a number");
        }
    }
}