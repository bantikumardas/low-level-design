package DesignPattern.BehavioralDesignPattern.h_ChainOfResponsibility;

public class Main {
    public static void main(String[] args) {
        ATMHandler twoHundredHandler = new TwoHundredHandler();
        ATMHandler fiveHundredHandler = new FiveHundredHandler();
        ATMHandler oneHundredHandler = new OneHundredHandler();

        //Create chain
        fiveHundredHandler.setNext(twoHundredHandler).setNext(oneHundredHandler);

        int amountToDispense = 350;
        if(amountToDispense%100!=0){
            throw new IllegalArgumentException("Amount should be multiple of 100");
        }
        System.out.println("Requesting to dispense: " + amountToDispense);
        fiveHundredHandler.dispance(amountToDispense);
    }
}
