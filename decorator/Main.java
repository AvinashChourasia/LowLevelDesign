package decorator;

public class Main {
    
    public static void main(String[] args) {
        
        // decorator pattern is most likely used to add responsibilities to an object dynamically.
        // it's like i have some basic structure. By using this i can extend behaviour according to the requirements.
        // Ex - Base Piza - basic (some extension panner, chicken, etc.), topping pizza - main (which use different base pizza and add different types of topping.)
        // Here, coffee with add-ons - Wrap the original object to add features without modifying its class.

        // Decorator: Stackable behaviors around an object.

        Coffee order = new Expresso();
        System.out.println(order.description() + ", Rs."+ order.cost());
        order = new Milk(order);
        System.out.println(order.description() + ", Rs."+ order.cost());
        Coffee order2 = new Expresso();
        order2 = new Mocha(order2);
        System.out.println(order2.description() + ", Rs."+ order2.cost());
        order = new Mocha(order);
        System.out.println(order.description() + ", Rs."+ order.cost());

    }
}
