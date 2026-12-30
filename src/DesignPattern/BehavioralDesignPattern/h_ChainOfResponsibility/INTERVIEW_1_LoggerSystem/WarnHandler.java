package DesignPattern.BehavioralDesignPattern.h_ChainOfResponsibility.INTERVIEW_1_LoggerSystem;

public class WarnHandler extends LogHandler{
    @Override
    protected boolean canHandle(LogLevel level) {
        if(level.equals(LogLevel.WARN)){
            return  true;
        }
        return false;
    }

    @Override
    protected void process(String message) {
        System.out.println("[WARN] : " + message);
    }
}
