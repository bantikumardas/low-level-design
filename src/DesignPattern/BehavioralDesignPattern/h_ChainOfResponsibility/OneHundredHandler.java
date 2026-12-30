package DesignPattern.BehavioralDesignPattern.h_ChainOfResponsibility;

public class OneHundredHandler extends ATMHandler{
    @Override
    public void dispance(int amount) {
        int count= amount/100;
        int rem=amount%100;
        if(count>0){
            System.out.println("Dispensing " + count + " 100 notes");
        }
        if(rem>0 && nextHandler!=null){
            nextHandler.dispance(rem);
        }
    }
}
