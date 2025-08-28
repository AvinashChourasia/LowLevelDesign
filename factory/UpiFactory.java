package factory;

public class UpiFactory extends PaymentFactory{

    public Payment createPayment(){
        return new UpiPayment();
    }
    
}
