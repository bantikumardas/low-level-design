package DesignPattern.StructuralDesignPattern.a_AdapterDesignPattern;

public class Main {
    public static void main(String[] args) {
        PaymentGateway phonePe=new PhonePeAdapter(new PhonePe());
        PaymentGateway paytm=new PaytmAdapter(new Paytm());
        PaymentGateway razorpay=new RazorpayAdapter(new Razorpay());

        EMICollectionService e1=new EMICollectionService(phonePe);
        EMICollectionService e2=new EMICollectionService(paytm);
        EMICollectionService e3=new EMICollectionService(razorpay);

        e1.collectEmi(1000);
        e2.collectEmi(2000);
        e3.collectEmi(3000);
    }
}
