package DesignPattern.BehavioralDesignPattern.f_StateDesignPattern;

public interface LoanState {
    default void approve(Loan loan) {
        System.out.println("Approval not allowed");
    }

    default void disburse(Loan loan) {
        System.out.println("Disbursement not allowed");
    }

    default void repay(Loan loan) {
        System.out.println("Repayment not allowed");
    }
}
