package com.example.exercise2;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

public class ScheduleManager {
    private static ScheduleManager instance;
    private List<Task> tasks = new CopyOnWriteArrayList<>();
    private List<Observer> observers = new CopyOnWriteArrayList<>();
    private static final Object lock = new Object();

    private ScheduleManager() {}

    public static ScheduleManager getInstance() {
        if (instance == null) {
            synchronized (lock) {
                if (instance == null) {
                    instance = new ScheduleManager();
                }
            }
        }
        return instance;
    }

    public void addTask(Task task) {
        try {
            for (Task existing : tasks) {
                if (task.overlapsWith(existing)) {
                    notifyObservers("Task conflicts with existing task: " + existing.getDescription());
                    throw new IllegalStateException("Task conflicts with: " + existing.getDescription());
                }
            }
            tasks.add(task);
            Collections.sort(tasks);
            Logger.getInstance().info("Task added successfully: " + task.getDescription());
        } catch (Exception e) {
            Logger.getInstance().error("Error adding task: " + e.getMessage());
            throw e;
        }
    }

    public void removeTask(String description) {
        try {
            Optional<Task> taskOpt = tasks.stream().filter(t -> t.getDescription().equalsIgnoreCase(description)).findFirst();
            if (taskOpt.isPresent()) {
                tasks.remove(taskOpt.get());
                Logger.getInstance().info("Task removed: " + description);
            } else {
                throw new IllegalArgumentException("Task not found: " + description);
            }
        } catch (Exception e) {
            Logger.getInstance().error("Error removing task: " + e.getMessage());
            throw e;
        }
    }

    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }

    public List<Task> getTasksByPriority(Task.Priority priority) {
        return tasks.stream().filter(t -> t.getPriority() == priority).sorted().collect(Collectors.toList());
    }

    public void markCompleted(String description) {
        try {
            Optional<Task> taskOpt = tasks.stream().filter(t -> t.getDescription().equalsIgnoreCase(description)).findFirst();
            if (taskOpt.isPresent()) {
                taskOpt.get().setCompleted(true);
                notifyObservers("Task marked as completed: " + description);
                Logger.getInstance().info("Task completed: " + description);
            } else {
                throw new IllegalArgumentException("Task not found: " + description);
            }
        } catch (Exception e) {
            Logger.getInstance().error("Error marking task completed: " + e.getMessage());
            throw e;
        }
    }

    public void editTask(String description, String newDesc, String newStart, String newEnd, Task.Priority newPriority) {
        try {
            Optional<Task> taskOpt = tasks.stream().filter(t -> t.getDescription().equalsIgnoreCase(description)).findFirst();
            if (taskOpt.isPresent()) {
                Task oldTask = taskOpt.get();
                tasks.remove(oldTask);
                Task newTask = TaskFactory.createTask(newDesc, newStart, newEnd, newPriority);
                for (Task existing : tasks) {
                    if (newTask.overlapsWith(existing)) {
                        tasks.add(0, oldTask);
                        throw new IllegalStateException("Edited task conflicts with: " + existing.getDescription());
                    }
                }
                newTask.setCompleted(oldTask.isCompleted());
                tasks.add(newTask);
                Collections.sort(tasks);
                notifyObservers("Task edited: " + description);
                Logger.getInstance().info("Task edited: " + description);
            } else {
                throw new IllegalArgumentException("Task not found: " + description);
            }
        } catch (Exception e) {
            Logger.getInstance().error("Error editing task: " + e.getMessage());
            throw e;
        }
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    private void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }

    public boolean isEmpty() {
        return tasks.isEmpty();
    }
}