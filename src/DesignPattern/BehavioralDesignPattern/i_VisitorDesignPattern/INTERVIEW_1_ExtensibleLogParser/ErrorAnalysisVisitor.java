package DesignPattern.BehavioralDesignPattern.i_VisitorDesignPattern.INTERVIEW_1_ExtensibleLogParser;

import java.util.HashMap;
import java.util.Map;

public class ErrorAnalysisVisitor implements  LogVisitor {
    private long errorCount;
    Map<String, Integer> errorCountByEndpoint=new HashMap<>();
    @Override
    public void visit(InfoLog infoLog) {
        //ignored
    }

    @Override
    public void visit(ErrorLog errorLog) {
        errorCount++;
        errorCountByEndpoint.put(errorLog.getEndpoint(), errorCountByEndpoint.getOrDefault(errorLog.getEndpoint(), 0) + 1);
    }

    @Override
    public void visit(WarnLog warnLog) {
        //ignored
    }

    @Override
    public void printReport() {
        System.out.println("Error Analysis");
        System.out.println("----------------");
        System.out.println("Total Error Count : " + errorCount);
        System.out.println("Error Count By Endpoint : " + mostFailedEndPoint());
    }

    private String mostFailedEndPoint(){
        String mostFailedEndPoint="";
        long failure=0;
        for(Map.Entry<String, Integer> entry:errorCountByEndpoint.entrySet()){
            String endPoint=entry.getKey();
            long count=entry.getValue();
            if(count>failure) {
                mostFailedEndPoint = endPoint;
                failure = count;

            }
        }
        return  mostFailedEndPoint;
    }
}
