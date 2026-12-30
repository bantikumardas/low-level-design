package DesignPattern.BehavioralDesignPattern.i_VisitorDesignPattern;

public class ReportGeneratorVisitor implements AccountVisitor{
    @Override
    public void visit(CurrentAccount currentAccount) {
        double balance = currentAccount.getBalance();
        String userName=currentAccount.getUserName();
        System.out.println("Report for Current Account of user "+userName+" is "+balance);
    }

    @Override
    public void visit(SavingAccount savingAccount) {
        double balance = savingAccount.getBalance();
        String userName = savingAccount.getUserName();
        System.out.println("Report for Saving Account of user "+userName+" is "+balance);
    }

    @Override
    public void visit(FixedDepositAccount fixedDepositAccount) {
        double balance = fixedDepositAccount.getBalance();
        String userName = fixedDepositAccount.getUserName();
        System.out.println("Report for Fixed Deposit Account of user "+userName+" is "+balance);
    }
}
