package DesignPattern.BehavioralDesignPattern.i_VisitorDesignPattern;

public interface Account {
    void accept(AccountVisitor accountVisitor);
}
