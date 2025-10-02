package com.example.exercise2;

public class ConflictObserver implements Observer {
    @Override
    public void update(String message) {
        Logger.getInstance().warn(message);
        System.out.println("ALERT: " + message);
    }
}