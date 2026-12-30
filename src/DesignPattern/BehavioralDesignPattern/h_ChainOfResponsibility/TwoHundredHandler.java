package DesignPattern.BehavioralDesignPattern.h_ChainOfResponsibility;

public class TwoHundredHandler extends ATMHandler{
    @Override
    public void dispance(int amount) {
        int count = amount / 200;
        int rem= amount % 200;
        if(count>0){
            System.out.println("Dispensing " + count + " 200 notes");
        }
        if(rem>0 && nextHandler!=null){
            nextHandler.dispance(rem);
        }
    }
}
