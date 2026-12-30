package DesignPattern.BehavioralDesignPattern.i_VisitorDesignPattern.INTERVIEW_1_ExtensibleLogParser;

import java.util.ArrayList;
import java.util.List;

public class LogProcessor {
    List<LogVisitor> visitors=new ArrayList<>();

    public  void addLog(LogVisitor logVisitor){
        visitors.add(logVisitor);
    }
    public void remove(LogVisitor logVisitor){
        visitors.remove(logVisitor);
    }

    public void process(Log log){
        for(LogVisitor logVisitor:visitors){
            log.accept(logVisitor);
        }
    }

    public void generateReport(){
        for (LogVisitor visitor : visitors) {
            visitor.printReport();
            System.out.println("--------------------");
        }
    }
}
