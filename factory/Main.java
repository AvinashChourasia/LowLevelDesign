package factory;

public class Main {
    
    public static void main(String[] args) {
        

        // if creating a payment service - > payment of two types creaditcard and upi
        // need to create -> payment interface -> creaditcardpayment class and debitcardpayment class
        // on option choose, i want either of two will choose, but after that same method will be call
        // so, need to create factory -> for calling that class and creating object, after that method will be directly linked to that

        PaymentFactory factory;

        // factory = new CreditCardFactory();
        factory = new UpiFactory();
        Payment p1 = factory.createPayment();
        p1.processPayment(100.10);

    }
}
