package com.example.exercise1;

import java.util.Stack;
import java.util.Date;

public class CommandDemo {
    public static void main(String[] args) {
        try {
            Document doc = new Document();
            Stack<Command> history = new Stack<>();
            Command cmd = new InsertText(doc, "Hello");
            cmd.execute();
            history.push(cmd);
            System.out.println(doc.getContent()); // Hello
            Logger.getInstance().info("Insert command executed.");
            history.pop().undo();
            System.out.println(doc.getContent()); // ""
            Logger.getInstance().info("Undo executed for insert.");
        } catch (Exception e) {
            Logger.getInstance().error("Command execution failed: " + e.getMessage());
        }
    }

    // Inner classes for Command pattern demo
    interface Command {
        void execute();
        void undo();
    }

    static class InsertText implements Command {
        private String text;
        private Document doc;
        public InsertText(Document d, String t) { doc = d; text = t; }
        public void execute() { doc.insert(text); }
        public void undo() { doc.deleteLast(text.length()); }
    }

    static class Document {
        private StringBuilder sb = new StringBuilder();
        public void insert(String text) { sb.append(text); }
        public void deleteLast(int len) { sb.delete(sb.length() - len, sb.length()); }
        public String getContent() { return sb.toString(); }
    }

    // Shared Logger (Singleton)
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