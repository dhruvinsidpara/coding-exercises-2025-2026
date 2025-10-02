package com.example.exercise1;

import java.util.*;

public class StrategyDemo {
    public static void main(String[] args) {
        try {
            Sorter sorter = new Sorter();
            List<Integer> nums = Arrays.asList(5, 3, 8, 1);
            sorter.setStrategy(new BubbleSort());
            sorter.sort(nums);
            System.out.println(nums); // [1, 3, 5, 8]
            Logger.getInstance().info("Dataset sorted using Strategy pattern.");
        } catch (Exception e) {
            Logger.getInstance().error("Sorting failed: " + e.getMessage());
        }
    }

    // Inner classes for Strategy pattern demo
    interface SortingStrategy<T extends Comparable<T>> {
        void sort(List<T> list);  // Generic: Type-safe for any Comparable<T>
    }

    static class BubbleSort<T extends Comparable<T>> implements SortingStrategy<T> {
        public void sort(List<T> list) {
            int n = list.size();
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {
                    if (list.get(j).compareTo(list.get(j + 1)) > 0) {
                        Collections.swap(list, j, j + 1);
                    }
                }
            }
        }
    }

    static class QuickSort<T extends Comparable<T>> implements SortingStrategy<T> {
        public void sort(List<T> list) {
            Collections.sort(list);  // Built-in O(n log n) sort
        }
    }

    static class Sorter<T extends Comparable<T>> {
        private SortingStrategy<T> strategy;
        public void setStrategy(SortingStrategy<T> strategy) { this.strategy = strategy; }
        public void sort(List<T> list) {
            if (strategy == null) throw new IllegalStateException("No strategy set");
            if (list == null || list.isEmpty()) throw new IllegalArgumentException("List cannot be null or empty");
            strategy.sort(list);
        }
    }

    // Shared Logger (Singleton for gold standards: logging, exceptions)
    static class Logger {
        private static Logger instance;
        private static final Object lock = new Object();

        private Logger() {}

        public static Logger getInstance() {
            if (instance == null) {
                synchronized (lock) {
                    if (instance == null) {
                        instance = new Logger();
                    }
                }
            }
            return instance;
        }

        public void info(String message) {
            System.out.println("[INFO] " + new Date() + " - " + message);
        }

        public void error(String message) {
            System.err.println("[ERROR] " + new Date() + " - " + message);
        }
    }
}