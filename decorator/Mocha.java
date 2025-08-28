package decorator;

public class Mocha extends CoffeeDecorator{
    
    public Mocha(Coffee coffee){
        super(coffee);
    }

    public double cost(){
       return super.cost() + 60;
    }

    public String description(){
        return super.description() + ", Mocha";
    }

}
