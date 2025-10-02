package com.example.exercise1;

import java.util.Date;

public class AbstractFactoryDemo {
    public static void main(String[] args) {
        try {
            GUIFactory factory = new WindowsFactory();
            Button b = factory.createButton();
            b.paint(); // Windows Button
            Logger.getInstance().info("UI components created via Abstract Factory pattern.");
        } catch (Exception e) {
            Logger.getInstance().error("Factory creation failed: " + e.getMessage());
        }
    }

    // Inner classes for Abstract Factory pattern demo
    interface Button { void paint(); }
    interface Checkbox { void check(); }

    static class WindowsButton implements Button { 
        public void paint() { System.out.println("Windows Button"); } 
    }
    static class MacButton implements Button { 
        public void paint() { System.out.println("Mac Button"); } 
    }

    static class WindowsCheckbox implements Checkbox { 
        public void check() { System.out.println("Windows Checkbox"); } 
    }
    static class MacCheckbox implements Checkbox { 
        public void check() { System.out.println("Mac Checkbox"); } 
    }

    interface GUIFactory { 
        Button createButton(); 
        Checkbox createCheckbox(); 
    }

    static class WindowsFactory implements GUIFactory {
        public Button createButton() { return new WindowsButton(); }
        public Checkbox createCheckbox() { return new WindowsCheckbox(); }
    }

    static class MacFactory implements GUIFactory {
        public Button createButton() { return new MacButton(); }
        public Checkbox createCheckbox() { return new MacCheckbox(); }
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