package com.example.exercise2;

import java.util.*;

public class Main {
    private static ScheduleManager manager = ScheduleManager.getInstance();
    private static Scanner scanner = new Scanner(System.in);
    private static ConflictObserver observer = new ConflictObserver();

    public static void main(String[] args) {
        manager.addObserver(observer);
        Logger.getInstance().info("Astronaut Daily Schedule Organizer started.");

        AppState state = AppState.MENU;
        while (state != AppState.EXIT) {
            state = processState(state);
        }

        Logger.getInstance().info("Application exited.");
        scanner.close();
    }

    private enum AppState {
        MENU, ADD_TASK, REMOVE_TASK, VIEW_TASKS, EDIT_TASK, COMPLETE_TASK, VIEW_BY_PRIORITY, EXIT
    }

    private static AppState processState(AppState current) {
        switch (current) {
            case MENU:
                showMenu();
                String choice = scanner.nextLine().trim().toUpperCase();
                return parseMenuChoice(choice);
            case ADD_TASK:
                addTask();
                return AppState.MENU;
            case REMOVE_TASK:
                removeTask();
                return AppState.MENU;
            case VIEW_TASKS:
                viewTasks();
                return AppState.MENU;
            case EDIT_TASK:
                editTask();
                return AppState.MENU;
            case COMPLETE_TASK:
                completeTask();
                return AppState.MENU;
            case VIEW_BY_PRIORITY:
                viewByPriority();
                return AppState.MENU;
            default:
                return AppState.EXIT;
        }
    }

    private static void showMenu() {
        System.out.println("\n--- Daily Schedule Menu ---");
        System.out.println("1. Add Task");
        System.out.println("2. Remove Task");
        System.out.println("3. View All Tasks");
        System.out.println("4. Edit Task");
        System.out.println("5. Mark Task Completed");
        System.out.println("6. View Tasks by Priority");
        System.out.println("0. Exit");
        System.out.print("Choose option: ");
    }

    private static AppState parseMenuChoice(String choice) {
        switch (choice) {
            case "1": return AppState.ADD_TASK;
            case "2": return AppState.REMOVE_TASK;
            case "3": return AppState.VIEW_TASKS;
            case "4": return AppState.EDIT_TASK;
            case "5": return AppState.COMPLETE_TASK;
            case "6": return AppState.VIEW_BY_PRIORITY;
            case "0": return AppState.EXIT;
            default:
                System.out.println("Invalid choice. Please try again.");
                return AppState.MENU;
        }
    }

    private static void addTask() {
        try {
            System.out.print("Description: ");
            String desc = scanner.nextLine().trim();
            System.out.print("Start time (HH:mm): ");
            String start = scanner.nextLine().trim();
            System.out.print("End time (HH:mm): ");
            String end = scanner.nextLine().trim();
            System.out.print("Priority (HIGH/MEDIUM/LOW): ");
            String prioStr = scanner.nextLine().trim().toUpperCase();
            Task.Priority priority = Task.Priority.valueOf(prioStr);

            Task task = TaskFactory.createTask(desc, start, end, priority);
            manager.addTask(task);
            System.out.println("Task added successfully. No conflicts.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void removeTask() {
        try {
            System.out.print("Task description to remove: ");
            String desc = scanner.nextLine().trim();
            manager.removeTask(desc);
            System.out.println("Task removed successfully.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewTasks() {
        List<Task> tasks = manager.getAllTasks();
        if (manager.isEmpty()) {
            System.out.println("No tasks scheduled for the day.");
            return;
        }
        System.out.println("\nAll Tasks (sorted by start time):");
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    private static void editTask() {
        try {
            System.out.print("Task description to edit: ");
            String oldDesc = scanner.nextLine().trim();
            System.out.print("New description: ");
            String newDesc = scanner.nextLine().trim();
            System.out.print("New start time (HH:mm): ");
            String newStart = scanner.nextLine().trim();
            System.out.print("New end time (HH:mm): ");
            String newEnd = scanner.nextLine().trim();
            System.out.print("New priority (HIGH/MEDIUM/LOW): ");
            String prioStr = scanner.nextLine().trim().toUpperCase();
            Task.Priority newPriority = Task.Priority.valueOf(prioStr);

            manager.editTask(oldDesc, newDesc, newStart, newEnd, newPriority);
            System.out.println("Task edited successfully.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void completeTask() {
        try {
            System.out.print("Task description to complete: ");
            String desc = scanner.nextLine().trim();
            manager.markCompleted(desc);
            System.out.println("Task marked as completed.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewByPriority() {
        try {
            System.out.print("Priority (HIGH/MEDIUM/LOW): ");
            String prioStr = scanner.nextLine().trim().toUpperCase();
            Task.Priority priority = Task.Priority.valueOf(prioStr);
            List<Task> tasks = manager.getTasksByPriority(priority);
            if (tasks.isEmpty()) {
                System.out.println("No tasks for priority: " + priority);
                return;
            }
            System.out.println("\nTasks for " + priority + ":");
            for (Task task : tasks) {
                System.out.println(task);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}