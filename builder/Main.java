package builder;

// client
public class Main {

    // builder pattern - creational design pattern
    // when an object creation requires many optional paramenters
    // components -> client, director, concreate builder (interface), 
    // builder (different class based on params), product (on which builder works) 


    public static void main(String[] args) {
        // HouseBuilder builder =  new ModernHouseBuilder();
        HouseBuilder builder =  new OldHouseBuilder();
        ConstructionEngineer engineer = new ConstructionEngineer(builder);
        House house = engineer.constructHouse();
        System.out.println(house);
    }

    
}
