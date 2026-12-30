package DesignPattern.BehavioralDesignPattern.g_TemplateMethodDesignPattern;

public abstract class LoanProcessor {
    // Template method
    public final void processLoan() {
        receiveApplication();
        validateEligibility();
        verifyDocuments();
        calculateInterest();
        disburseLoan();
    }

    private void receiveApplication() {
        System.out.println("Application received");
    }

    protected abstract void validateEligibility();

    protected abstract void verifyDocuments();

    protected abstract void calculateInterest();

    private void disburseLoan() {
        System.out.println("Loan disbursed");
    }
}
