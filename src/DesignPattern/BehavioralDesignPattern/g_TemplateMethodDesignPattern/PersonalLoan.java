package DesignPattern.BehavioralDesignPattern.g_TemplateMethodDesignPattern;

public class PersonalLoan extends LoanProcessor{
    @Override
    protected void validateEligibility() {
        System.out.println("Validating eligibility for Personal Loan");
    }

    @Override
    protected void verifyDocuments() {
        System.out.println("Verifying documents for Personal Loan");
    }

    @Override
    protected void calculateInterest() {
        System.out.println("Calculating interest for Personal Loan");
    }
}
