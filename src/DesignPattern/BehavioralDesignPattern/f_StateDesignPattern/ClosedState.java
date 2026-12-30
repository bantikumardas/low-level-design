package DesignPattern.BehavioralDesignPattern.f_StateDesignPattern;

public class ClosedState implements LoanState{
    @Override
    public void repay(Loan loan) {
        System.out.println("Loan already closed");
    }
}
