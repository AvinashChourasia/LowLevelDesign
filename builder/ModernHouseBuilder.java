package builder;

public class ModernHouseBuilder implements HouseBuilder{

    private House house = new House();
    
    public void buildFoundation(){
        house.setFoundation("Concrete Foundation");
    }
    public void buildStructure(){
        house.setStructure("Steel and Glass Structure");
    }
    public void buildRoof(){
        house.setRoof("Flat roof");
    }
    public void buildGarden(){
        house.setHasGarden(true);
    }
    public House getHouse(){
        return house;
    }
}
