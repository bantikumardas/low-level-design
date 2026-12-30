package DesignPattern.BehavioralDesignPattern.i_VisitorDesignPattern;

public interface AccountVisitor {
    void visit(CurrentAccount currentAccount);
    void  visit(SavingAccount savingAccount);
    void  visit(FixedDepositAccount fixedDepositAccount);
}
