package DesignPattern.BehavioralDesignPattern.f_StateDesignPattern;

public class Loan {

    private LoanState state;

    public Loan() {
        this.state = new InitiatedState();
    }

    void setState(LoanState state) {
        this.state = state;
    }

    public void approve() {
        state.approve(this);
    }

    public void disburse() {
        state.disburse(this);
    }

    public void repay() {
        state.repay(this);
    }
}
