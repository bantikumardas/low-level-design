package DesignPattern.BehavioralDesignPattern.i_VisitorDesignPattern.INTERVIEW_1_ExtensibleLogParser;

public class ErrorLog implements Log{

    private String time;
    private String endPoint;
    private long responseTime;
    private int statusCode;

    public ErrorLog(String time, String endPoint, int statusCode, long responseTime) {
        this.time = time;
        this.endPoint = endPoint;
        this.responseTime = responseTime;
        this.statusCode = statusCode;
    }

    @Override
    public void accept(LogVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public long getResponseTime() {
        return this.responseTime;
    }

    @Override
    public String getEndpoint() {
        return this.endPoint;
    }
}
