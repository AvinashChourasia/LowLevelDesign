package strategy;

public class CreditCardPayment implements PaymentStrategy{
    
    private String cardNumber;

    public CreditCardPayment(String cardNumber){
        this.cardNumber = cardNumber;
    }

    public void checkout(int amount){
        System.out.println("Payment done throungh card number" + cardNumber + " of amount Rs. " + amount);
    }

}
