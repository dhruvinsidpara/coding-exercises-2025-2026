package com.example.exercise1;

import java.util.Date;

public class BuilderDemo {
    public static void main(String[] args) {
        try {
            Car car = new Car.Builder()
                    .setEngine("V8")
                    .setWheels("Alloy")
                    .setSeats("Leather")
                    .build();
            System.out.println(car); // V8 Alloy Leather
            Logger.getInstance().info("Custom car built with Builder pattern.");
        } catch (Exception e) {
            Logger.getInstance().error("Build failed: " + e.getMessage());
        }
    }

    // Inner classes for Builder pattern demo
    static class Car {
        private final String engine;
        private final String wheels;
        private final String seats;

        private Car(Builder builder) {
            this.engine = builder.engine;
            this.wheels = builder.wheels;
            this.seats = builder.seats;
        }

        public static class Builder {
            private String engine;
            private String wheels;
            private String seats;

            public Builder setEngine(String e) {
                if (e == null || e.trim().isEmpty()) throw new IllegalArgumentException("Engine required");
                this.engine = e;
                return this;
            }

            public Builder setWheels(String w) {
                if (w == null || w.trim().isEmpty()) throw new IllegalArgumentException("Wheels required");
                this.wheels = w;
                return this;
            }

            public Builder setSeats(String s) {
                if (s == null || s.trim().isEmpty()) throw new IllegalArgumentException("Seats required");
                this.seats = s;
                return this;
            }

            public Car build() {
                if (engine == null || wheels == null || seats == null) {
                    throw new IllegalStateException("All parts (engine, wheels, seats) required for build");
                }
                return new Car(this);
            }
        }

        @Override
        public String toString() {
            return engine + " " + wheels + " " + seats;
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