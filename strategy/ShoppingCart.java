package strategy;

public class ShoppingCart {
    
    private PaymentStrategy paymentStrategy;

    public ShoppingCart(PaymentStrategy paymentStrategy){
        this.paymentStrategy = paymentStrategy;
    }

    public void pay(int amount){
        paymentStrategy.checkout(amount);
    }

}
