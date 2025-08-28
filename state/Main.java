package state;

public class Main {
    
    public static void main(String[] args) {
        

        // state design pattern allows an object to change its behavior when its internal state changes.
        // It looks as if the object changed its class at runtime.
        
        // Analogy: A Vending Machine.
        // If it’s in NoCoin state → it waits for a coin.
        // If it’s in HasCoin state → it lets you select a product.
        // If it’s in Dispensing state → it dispenses an item.


        // UML Diagram :-
        // Context → the main object (VendingMachine).
        // State interface → declares behavior methods.
        // Concrete States → implement behavior depending on current state.

        VendingMachine v = new VendingMachine();

        v.selectProduct();
        v.insertCoin();
        v.selectProduct();
        v.dispense();
        v.dispense();

        // Removes complex if-else/switch logic for handling states.
        // Each state is represented as a class, making it open for extension, closed for modification.
        // Useful when an object’s behavior depends heavily on its state.
        // Examples: Vending machine, ATM machine, traffic light, document lifecycle.

    }


}
