package DesignPattern.BehavioralDesignPattern.i_VisitorDesignPattern.INTERVIEW_1_ExtensibleLogParser;

public interface Log {
    void accept(LogVisitor visitor);
    long getResponseTime();
    String getEndpoint();
}
