package com.example.exercise2;

import java.util.Date;

public class Logger {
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

    public void warn(String message) {
        System.out.println("[WARN] " + new Date() + " - " + message);
    }
}