package com.example.exercise2;

public class TaskFactory {
    public static Task createTask(String description, String startTime, String endTime, Task.Priority priority) {
        try {
            return new Task(description, startTime, endTime, priority);
        } catch (IllegalArgumentException e) {
            Logger.getInstance().error("Failed to create task: " + e.getMessage());
            throw e;
        }
    }
}