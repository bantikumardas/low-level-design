package DesignPattern.BehavioralDesignPattern.i_VisitorDesignPattern.INTERVIEW_1_ExtensibleLogParser;

public interface LogVisitor {
    void visit(InfoLog infoLog);
    void visit(ErrorLog errorLog);
    void visit(WarnLog warnLog);
    void printReport();
}
