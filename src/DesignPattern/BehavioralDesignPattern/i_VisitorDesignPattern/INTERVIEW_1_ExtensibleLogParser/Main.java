package DesignPattern.BehavioralDesignPattern.i_VisitorDesignPattern.INTERVIEW_1_ExtensibleLogParser;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        LogProcessor logProcessor = new LogProcessor();
        logProcessor.addLog(new ErrorAnalysisVisitor());
        logProcessor.addLog(new ResponseTimeAnalysisVisitor());
        logProcessor.addLog(new LogCountAnalysisVisitor());

        List<Log> logs=List.of(
                new InfoLog("10:00:01", "/login", 200, 120),
                new ErrorLog("10:00:02", "/payment", 500, 450),
                new WarnLog("10:00:03", "/orders", 429, 300),
                new InfoLog("10:00:04", "/login", 200, 100),
                new ErrorLog("10:00:05", "/payment", 500, 550),
                new InfoLog("10:00:06", "/orders", 200, 200)
        );

        for(Log log: logs){
            logProcessor.process(log);
        }
        logProcessor.generateReport();
    }
}
