package DesignPattern.BehavioralDesignPattern.i_VisitorDesignPattern;

public class Main {
    public static void main(String[] args) {
        Account savingAccount = new SavingAccount(1000, "John");
        Account currentAccount=new SavingAccount(10000,"Brain");
        Account fixedDepositeAccount=new FixedDepositAccount(5000, "Banti");

        AccountVisitor interestCalculator=new InterestCalculatorVisitor();
        AccountVisitor reportGenerator=new ReportGeneratorVisitor();

        //Interest calculator
        savingAccount.accept(interestCalculator);
        currentAccount.accept(interestCalculator);
        fixedDepositeAccount.accept(interestCalculator);

        //report generator
        savingAccount.accept(reportGenerator);
        currentAccount.accept(reportGenerator);
        fixedDepositeAccount.accept(reportGenerator);
    }
}
