package DesignPattern.BehavioralDesignPattern.h_ChainOfResponsibility.INTERVIEW_1_LoggerSystem;

public class Main {
    public static void main(String[] args) {
        Logger logger=LoggerFactory.getLogger();
        logger.log(LogLevel.DEBUG,"This is a debug log");
        logger.log(LogLevel.INFO,"This is a info log");
        logger.log(LogLevel.WARN,"This is a warn log");
        logger.log(LogLevel.ERROR,"This is an error log");
    }
}
