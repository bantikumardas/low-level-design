package DesignPattern.CreationalDesignPattern.BuilderDesignPattern;

import DesignPattern.CreationalDesignPattern.AbstractFactoryPattern.Component.Button;

public class Loan {
    private String id;
    private String loanNumber;
    private double amount;
    private double interestRate;
    private int tenureInDay;
    private String loanType;

    public Loan(Builder builder) {
        this.id=builder.id;
        this.loanNumber=builder.loanNumber;
        this.amount=builder.amount;
        this.interestRate=builder.interestRate;
        this.tenureInDay=builder.tenureInDay;
        this.loanType=builder.loanType;
    }

    public String getId() {
        return id;
    }

    public String getLoanNumber() {
        return loanNumber;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getAmount() {
        return amount;
    }

    public int getTenureInDay() {
        return tenureInDay;
    }

    public String getLoanType() {
        return loanType;
    }

    public static class Builder{
        private String id;
        private String loanNumber;
        private double amount;
        private double interestRate;
        private int tenureInDay;
        private String loanType;

        public Builder setId(String id) {
            this.id = id;
            return this;
        }
        public  Builder setLoanNumber(String loanNumber) {
            this.loanNumber = loanNumber;
            return  this;
        }
        public  Builder setAmount(double amount) {
            this.amount = amount;
            return  this;
        }
        public   Builder setInterestRate(double interestRate) {
            this.interestRate = interestRate;
            return   this;
        }
        public   Builder setTenureInDay(int tenureInDay) {
            this.tenureInDay = tenureInDay;
            return   this;
        }
        public   Builder setLoanType(String loanType) {
            this.loanType = loanType;
            return this;
        }
        public Loan build(){
            return new Loan(this);
        }
    }
}
