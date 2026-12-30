package DesignPattern.BehavioralDesignPattern.i_VisitorDesignPattern.INTERVIEW_1_ExtensibleLogParser;

public class LogCountAnalysisVisitor implements  LogVisitor {

    private long infoCount;
    private long errorCount;
    private long warningCount;

    @Override
    public void visit(InfoLog infoLog) {
        infoCount++;
    }

    @Override
    public void visit(ErrorLog errorLog) {
        errorCount++;
    }

    @Override
    public void visit(WarnLog warnLog) {
        warningCount++;
    }

    @Override
    public void printReport() {
        System.out.println("Log Count Analysis");
        System.out.println("INFO : " + infoCount);
        System.out.println("ERROR : " + errorCount);
        System.out.println("WARN : " + warningCount);
    }
}
