package DesignPattern.BehavioralDesignPattern.h_ChainOfResponsibility;

abstract class ATMHandler {
    protected ATMHandler nextHandler;
    public ATMHandler setNext(ATMHandler nextHandler){
        this.nextHandler=nextHandler;
        return  nextHandler;
    }

    public abstract void dispance(int amount);

}
