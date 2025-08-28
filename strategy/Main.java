package strategy;

public class Main {
    

    public static void main(String[] args) {
        
        // Means there is some context on which client can use different types of startegies at runtime without modifying code
        // Ex - Different payment methods (CreditCard, PayPal, UPI) in an e-commerce checkout (context).
        // Defines a family of algorithms (strategies). Used in sorting, payment gateways, compression algorithms.

        ShoppingCart sCart = new ShoppingCart(new CreditCardPayment("1234877937"));
        sCart.pay(100);

        ShoppingCart sCart2 = new ShoppingCart(new PayPalPayment("abc123@gmail.com"));
        sCart2.pay(150);

    }

}
