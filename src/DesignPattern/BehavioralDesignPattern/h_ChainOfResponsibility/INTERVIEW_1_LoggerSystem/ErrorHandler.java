package DesignPattern.BehavioralDesignPattern.h_ChainOfResponsibility.INTERVIEW_1_LoggerSystem;

public class ErrorHandler extends LogHandler{

    @Override
    protected boolean canHandle(LogLevel level) {
        if(level.equals(LogLevel.ERROR)){
            return  true;
        }
        return false;
    }

    @Override
    protected void process(String message) {
        System.out.println("[ERROR] : " + message);
    }
}
