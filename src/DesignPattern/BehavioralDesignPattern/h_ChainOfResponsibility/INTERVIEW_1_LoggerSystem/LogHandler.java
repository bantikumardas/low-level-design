package DesignPattern.BehavioralDesignPattern.h_ChainOfResponsibility.INTERVIEW_1_LoggerSystem;

abstract class LogHandler {
    protected LogHandler nextHandler;
    protected LogHandler setLogger(LogHandler nextHandler) {
        this.nextHandler = nextHandler;
        return nextHandler;
    }

    public final void handle(LogLevel level, String message) {
        if(canHandle(level)){
            process(message);
            return;
        }
        if(nextHandler != null){
            nextHandler.handle(level, message);
        }else {
            System.out.println("Unsupported log level: " + level);
        }
    }
    protected abstract boolean canHandle(LogLevel level);
    protected abstract void process(String message);
}
