package DesignPattern.BehavioralDesignPattern.h_ChainOfResponsibility;


public class FiveHundredHandler extends ATMHandler {
    @Override
    public void dispance(int amount) {
        int count = amount / 500;
        int rem=amount % 500;
        if(count>1){
            System.out.println("Dispensing " + count + " 500 notes");
        }
        if(rem>0 && nextHandler!=null){
            nextHandler.dispance(rem);
        }
    }
}
