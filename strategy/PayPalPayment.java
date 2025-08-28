package strategy;

public class PayPalPayment implements PaymentStrategy{
    
    private String email;
    public PayPalPayment(String email){
        this.email = email;
    }

    public void checkout(int amount){
        System.out.println("Payment done throungh emailid" + email + " of amount Rs. " + amount);
    }

}
