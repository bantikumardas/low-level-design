package DesignPattern.BehavioralDesignPattern.h_ChainOfResponsibility.INTERVIEW_1_LoggerSystem;

public class LoggerFactory {

    public static  Logger getLogger() {
        LogHandler debug = new DebugHandler();
        LogHandler info = new InfoHandler();
        LogHandler warn = new WarnHandler();
        LogHandler error = new ErrorHandler();
        //create chain
        debug.setLogger(info)
                .setLogger(warn)
                .setLogger(error);
        return  new Logger(debug);
    }
}
