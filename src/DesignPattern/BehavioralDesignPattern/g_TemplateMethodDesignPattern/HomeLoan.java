package DesignPattern.BehavioralDesignPattern.g_TemplateMethodDesignPattern;

public class HomeLoan extends  LoanProcessor {
    @Override
    protected void validateEligibility() {
        System.out.println("Validating eligibility for Home Loan");
    }

    @Override
    protected void verifyDocuments() {
        System.out.println("Verifying documents for Home Loan");
    }

    @Override
    protected void calculateInterest() {
        System.out.println("Calculating interest for Home Loan");
    }
}
