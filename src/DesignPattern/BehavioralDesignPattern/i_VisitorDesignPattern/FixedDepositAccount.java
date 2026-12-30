package DesignPattern.BehavioralDesignPattern.i_VisitorDesignPattern;

public class FixedDepositAccount implements Account{
    private double balance;
    private String userName;
    public FixedDepositAccount(double balance, String userName) {
        this.balance = balance;
        this.userName = userName;
    }
    @Override
    public void accept(AccountVisitor accountVisitor) {
        accountVisitor.visit(this);
    }

    public double getBalance() {
        return balance;
    }

    public String getUserName() {
        return userName;
    }
}
