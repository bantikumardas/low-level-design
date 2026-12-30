package DesignPattern.BehavioralDesignPattern.g_TemplateMethodDesignPattern;

public class Main {
    public static void main(String[] args) {
        LoanProcessor loan = new PersonalLoan();
        loan.processLoan();

        System.out.println("----------------");

        loan = new HomeLoan();
        loan.processLoan();
    }
}
