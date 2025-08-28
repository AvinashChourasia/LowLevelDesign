package factory;

public class UpiPayment implements Payment{

    public void processPayment(double amount){
        System.out.println("Processing UPI payment of Rs. " + amount);
    }
    
}
