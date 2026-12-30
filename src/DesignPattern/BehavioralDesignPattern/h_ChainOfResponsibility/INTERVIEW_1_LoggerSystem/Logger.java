package DesignPattern.BehavioralDesignPattern.h_ChainOfResponsibility.INTERVIEW_1_LoggerSystem;

public class Logger {

    private final LogHandler firstHandler;

    public Logger(LogHandler firstHandler) {
        this.firstHandler = firstHandler;
    }

    public void log(LogLevel level, String message) {
        firstHandler.handle(level, message);
    }
}
