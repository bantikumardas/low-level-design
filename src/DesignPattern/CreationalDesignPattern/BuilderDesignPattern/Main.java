package DesignPattern.CreationalDesignPattern.BuilderDesignPattern;

public class Main {
    public  static void main(String[] args) {
        System.out.println("Builder Design Pattern");

        Loan loan=new Loan.Builder().setId("1")
                .setInterestRate(5.5)
                .setLoanNumber("LN12345")
                .setLoanType("Home Loan")
                .setAmount(500000)
                .setTenureInDay(365)
                .setLoanType("MONTHLY")
                .build();

        System.out.println("Loan Details: ");
        System.out.println("ID: "+loan.getId());
        System.out.println("Loan Number: "+loan.getLoanNumber());
        System.out.println("Amount: "+loan.getAmount());
        System.out.println("Interest Rate: "+loan.getInterestRate());
        System.out.println("Tenure in Days: "+loan.getTenureInDay());
        System.out.println("Loan Type: "+loan.getLoanType());

    }
}
