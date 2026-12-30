package DesignPattern.StructuralDesignPattern.a_AdapterDesignPattern;

public class PhonePeAdapter implements PaymentGateway{
    private PhonePe phonePe;
    public  PhonePeAdapter(PhonePe phonePe) {
        this.phonePe = phonePe;
    }
    @Override
    public void pay(double amount) {
        phonePe.transferMoney(amount);
    }
}
