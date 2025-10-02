package com.example.exercise1;

import java.util.Date;

public class AdapterDemo {
    public static void main(String[] args) {
        try {
            JSONParser parser = new XMLToJSONAdapter();
            String result = parser.parse("{\"key\":\"value\"}");
            System.out.println(result); // Parsed XML: <key>value</>
            Logger.getInstance().info("JSON adapted to XML via Adapter pattern.");
        } catch (Exception e) {
            Logger.getInstance().error("Parsing failed: " + e.getMessage());
        }
    }

    // Inner classes for Adapter pattern demo
    interface JSONParser {
        String parse(String json);
    }

    static class XMLParser {
        public String parseXML(String xml) {
            return "Parsed XML: " + xml;
        }
    }

    static class XMLToJSONAdapter implements JSONParser {
        private XMLParser xmlParser = new XMLParser();
        public String parse(String json) {
            if (json == null || json.trim().isEmpty()) {
                throw new IllegalArgumentException("JSON input cannot be null or empty");
            }
            String xml = json.replace("{", "<").replace("}", ">"); // Stub conversion
            return xmlParser.parseXML(xml);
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