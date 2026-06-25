package com.aritra;

public class Logger {
    private static final Logger INSTANCE = new Logger();

    private int logCount;

    private Logger() {
    }

    public static Logger getInstance() {
        return INSTANCE;
    }

    public void log(String message) {
        logCount++;
        System.out.println("[LOG " + logCount + "] " + message);
    }

    public int getLogCount() {
        return logCount;
    }
}
