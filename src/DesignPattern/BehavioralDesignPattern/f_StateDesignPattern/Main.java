package DesignPattern.BehavioralDesignPattern.f_StateDesignPattern;

public class Main {
    public static void main(String[] args) {
        Loan loan=new Loan();

        loan.disburse();
        loan.approve();
        loan.disburse();
        loan.repay();
        loan.repay();

    }
}
