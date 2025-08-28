package decorator;

public class Expresso implements Coffee{
    
    public double cost(){
        return 100;
    }

    public String description(){
        return "Expresso";
    }

}
