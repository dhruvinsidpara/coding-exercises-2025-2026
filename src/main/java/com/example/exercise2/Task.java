package com.example.exercise2;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Task implements Comparable<Task> {
    private String description;
    private LocalTime startTime;
    private LocalTime endTime;
    private Priority priority;
    private boolean completed = false;

    public enum Priority {
        HIGH, MEDIUM, LOW
    }

    public Task(String description, String startTimeStr, String endTimeStr, Priority priority) {
        this.description = validateDescription(description);
        this.startTime = parseTime(startTimeStr);
        this.endTime = parseTime(endTimeStr);
        validateTimes();
        this.priority = validatePriority(priority);
    }

    private String validateDescription(String desc) {
        if (desc == null || desc.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be empty");
        }
        return desc.trim();
    }

    private LocalTime parseTime(String timeStr) {
        try {
            return LocalTime.parse(timeStr, DateTimeFormatter.ofPattern("HH:mm"));
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid time format: " + timeStr + ". Use HH:mm");
        }
    }

    private void validateTimes() {
        if (startTime.isAfter(endTime)) {
            throw new IllegalArgumentException("Start time must be before end time");
        }
    }

    private Priority validatePriority(Priority p) {
        if (p == null) {
            throw new IllegalArgumentException("Priority must be HIGH, MEDIUM, or LOW");
        }
        return p;
    }

    // Getters
    public String getDescription() { return description; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
    public Priority getPriority() { return priority; }
    public boolean isCompleted() { return completed; }

    public void setCompleted(boolean completed) { this.completed = completed; }

    public void edit(String newDesc, String newStart, String newEnd, Priority newPriority) {
        this.description = validateDescription(newDesc);
        this.startTime = parseTime(newStart);
        this.endTime = parseTime(newEnd);
        validateTimes();
        this.priority = validatePriority(newPriority);
    }

    @Override
    public int compareTo(Task other) {
        return this.startTime.compareTo(other.startTime);
    }

    @Override
    public String toString() {
        String status = completed ? " [Completed]" : "";
        return String.format("%s - %s: %s [%s]%s", startTime.format(DateTimeFormatter.ofPattern("HH:mm")),
                endTime.format(DateTimeFormatter.ofPattern("HH:mm")), description, priority, status);
    }

    public boolean overlapsWith(Task other) {
        return this.startTime.isBefore(other.endTime) && this.endTime.isAfter(other.startTime);
    }
}