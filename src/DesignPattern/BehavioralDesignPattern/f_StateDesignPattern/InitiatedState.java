package DesignPattern.BehavioralDesignPattern.f_StateDesignPattern;

public class InitiatedState implements  LoanState {

    @Override
    public void approve(Loan loan) {
        System.out.println("Loan approved");

        loan.setState(new ApprovedState());
    }
}
