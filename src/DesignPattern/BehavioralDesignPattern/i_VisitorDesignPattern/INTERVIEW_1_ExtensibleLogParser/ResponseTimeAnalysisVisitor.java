package DesignPattern.BehavioralDesignPattern.i_VisitorDesignPattern.INTERVIEW_1_ExtensibleLogParser;

public class ResponseTimeAnalysisVisitor implements LogVisitor{
    private long totalResponseTime;
    private long logCount;
    private long maximumResponseTime;

    @Override
    public void visit(InfoLog infoLog) {
        calculate(infoLog);
    }

    @Override
    public void visit(ErrorLog errorLog) {
        calculate(errorLog);
    }

    @Override
    public void visit(WarnLog warnLog) {
        calculate(warnLog);
    }

    private void calculate(Log log){
        totalResponseTime+=log.getResponseTime();
        logCount++;
        maximumResponseTime=Math.max(log.getResponseTime(),maximumResponseTime);
    }

    @Override
    public void printReport() {
        System.out.println("Response Time Analysis\n");
        System.out.println("---------------------------");
        System.out.println("Average Response Time: " + (totalResponseTime/logCount));
        System.out.println("Maximum Response Time: " + maximumResponseTime);
    }
}
