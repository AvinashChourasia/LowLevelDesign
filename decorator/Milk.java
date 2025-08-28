package decorator;

public class Milk extends CoffeeDecorator{
    
    public Milk(Coffee coffee){
        super(coffee);
    }

    public double cost(){
        return super.cost() + 50;
    }

    public String description(){
        return super.description() + ", Milk";
    }
}
