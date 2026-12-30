package DesignPattern.StructuralDesignPattern.c_FacadeDesignPattern;

public class Main {
    public static void main(String[] args) {
        LoanDisbursementFacade facade = new LoanDisbursementFacade();

        facade.disburseLoan();
    }
}
