package factory;

public class CreditCardFactory extends PaymentFactory{
    
    public Payment createPayment(){
        return new CreditCardPayment();
    }
}
