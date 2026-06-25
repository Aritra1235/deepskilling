package com.aritra;

public class SingletonTest {
    private SingletonTest() {
    }

    public static void run() {
        Logger firstLogger = Logger.getInstance();
        Logger secondLogger = Logger.getInstance();

        firstLogger.log("Application started.");
        secondLogger.log("Loading configuration.");

        System.out.println("First logger hash code: " + firstLogger.hashCode());
        System.out.println("Second logger hash code: " + secondLogger.hashCode());
        System.out.println("Total log messages: " + firstLogger.getLogCount());

        if (firstLogger == secondLogger) {
            System.out.println("Singleton verified: both references use the same Logger instance.");
            return;
        }

        throw new IllegalStateException("Singleton test failed: Logger instances are different.");
    }
}
