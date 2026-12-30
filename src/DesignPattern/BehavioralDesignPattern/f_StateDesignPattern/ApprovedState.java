package DesignPattern.BehavioralDesignPattern.f_StateDesignPattern;

public class ApprovedState implements LoanState{
    @Override
    public void disburse(Loan loan) {
        System.out.println("Loan disbursed");

        loan.setState(new CurrentState());
    }
}
