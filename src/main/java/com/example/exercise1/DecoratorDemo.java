package com.example.exercise1;

import java.util.Date;

public class DecoratorDemo {
    public static void main(String[] args) {
        try {
            Coffee coffee = new MilkDecorator(new SugarDecorator(new BasicCoffee()));
            System.out.println(coffee.description() + " $" + coffee.cost());
            Logger.getInstance().info("Decorated beverage priced and described.");
        } catch (Exception e) {
            Logger.getInstance().error("Decoration failed: " + e.getMessage());
        }
    }

    // Inner classes for Decorator pattern demo
    interface Coffee {
        double cost();
        String description();
    }

    static class BasicCoffee implements Coffee {
        public double cost() { return 5.0; }
        public String description() { return "Basic Coffee"; }
    }

    static abstract class CoffeeDecorator implements Coffee {
        protected Coffee coffee;
        public CoffeeDecorator(Coffee c) { 
            if (c == null) throw new IllegalArgumentException("Base coffee cannot be null");
            coffee = c; 
        }
    }

    static class MilkDecorator extends CoffeeDecorator {
        public MilkDecorator(Coffee c) { super(c); }
        public double cost() { return coffee.cost() + 1.0; }
        public String description() { return coffee.description() + " with Milk"; }
    }

    static class SugarDecorator extends CoffeeDecorator {
        public SugarDecorator(Coffee c) { super(c); }
        public double cost() { return coffee.cost() + 0.5; }
        public String description() { return coffee.description() + " with Sugar"; }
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