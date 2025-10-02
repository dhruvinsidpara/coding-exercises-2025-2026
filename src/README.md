# 2025-26 Coding Exercises

## Overview
- **Exercise 1**: 6 creative use cases for design patterns (2 behavioral: Strategy/Command; 2 creational: Abstract Factory/Builder; 2 structural: Adapter/Decorator). Demos in `src/main/java/com/example/exercise1/`.
- **Exercise 2**: Option 1 - Astronaut Daily Schedule Organizer (console CRUD app with no overlaps, sorted views, logging). In `src/main/java/com/example/exercise2/`. Patterns: Singleton (ScheduleManager), Factory (TaskFactory), Observer (conflicts alerts). Optional: Edit/mark completed/view by priority.

## Setup & Run
- JDK 8+ required.
- Compile: `javac -d bin src/main/java/com/example/exercise*/**/*.java`
- Run Exercise 2: `java -cp bin com.example.exercise2.Main` (interactive menu).
- Run Exercise 1 Demos: `java -cp bin com.example.exercise1.<DemoName>` (e.g., StrategyDemo → sorted list + log).

## Decisions & Enhancements
- **Patterns**: Strategy for runtime algo swap (performance opt); Observer for loose coupling (extensible alerts); no if-else via polymorphism.
- **SOLID/OOP**: SRP (Task validation separate); OCP (extensible via interfaces); thread-safe Singletons (double-check locking).
- **Gold Standards**: Logger Singleton for info/error/warn; try-catch for exceptions (e.g., time parse); validations (null/empty/overlaps); optimized (sorted lists, O(n) checks).
- Creativity: Added completion status in edits/views; CopyOnWriteArrayList for concurrent observers.

## Test Cases (PDF Match)
- Positive: Add "Morning Exercise" 07:00-08:00 HIGH → Added, no conflicts.
- Negative: Add overlap "09:30-10:30 HIGH" → "Error: Task conflicts with: Team Meeting" + ALERT.
- View empty: "No tasks scheduled."

Total time: 7 days. Language: Java.