package DesignPattern.BehavioralDesignPattern.i_VisitorDesignPattern;

public class InterestCalculatorVisitor implements  AccountVisitor{

    @Override
    public void visit(CurrentAccount currentAccount) {
        double balance=currentAccount.getBalance();
        String userName=currentAccount.getUserName();
        System.out.println("Interest for Current Account of user "+userName+" is "+(balance*0.04));
    }

    @Override
    public void visit(SavingAccount savingAccount) {
        double balance=savingAccount.getBalance();
        String userName=savingAccount.getUserName();
        System.out.println("Interest for Saving Account of user "+userName+" is "+(balance*0.06));
    }

    @Override
    public void visit(FixedDepositAccount accountVisitor) {
        double balance=accountVisitor.getBalance();
        String userName=accountVisitor.getUserName();
        System.out.println("Interest for Fixed Deposit Account of user "+userName+" is "+(balance*0.08));
    }
}
