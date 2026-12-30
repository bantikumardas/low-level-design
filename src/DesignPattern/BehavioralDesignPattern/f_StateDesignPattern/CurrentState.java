package DesignPattern.BehavioralDesignPattern.f_StateDesignPattern;

public class CurrentState implements LoanState{
    @Override
    public void repay(Loan loan) {
        System.out.println("Full payment received");

        loan.setState(new ClosedState());
    }
}
