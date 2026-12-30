package DesignPattern.StructuralDesignPattern.c_FacadeDesignPattern;

public class LoanDisbursementFacade {
    private final KYCService kyc;
    private final CreditService credit;
    private final BankService bank;
    private final PaymentService payment;
    private final NotificationService notification;

    public LoanDisbursementFacade() {
        this.kyc = new KYCService();
        this.credit = new CreditService();
        this.bank = new BankService();
        this.payment = new PaymentService();
        this.notification = new NotificationService();
    }

    public void disburseLoan() {
        kyc.verify();
        credit.checkScore();
        bank.verifyAccount();
        payment.transferMoney();
        notification.sendMessage();
    }
}


class KYCService {
    public void verify() {
        System.out.println("KYC verified");
    }
}

class CreditService {
    public void checkScore() {
        System.out.println("Credit score verified");
    }
}

class BankService {
    public void verifyAccount() {
        System.out.println("Bank account verified");
    }
}

class PaymentService {
    public void transferMoney() {
        System.out.println("Money transferred");
    }
}

class NotificationService {
    public void sendMessage() {
        System.out.println("Notification sent");
    }
}