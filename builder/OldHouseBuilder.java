package builder;

public class OldHouseBuilder implements HouseBuilder{
    
    private House house = new House();
    
    public void buildFoundation(){
        house.setFoundation("Concrete Old Foundation");
    }
    public void buildStructure(){
        house.setStructure("Steel and Glass and wood Structure");
    }
    public void buildRoof(){
        house.setRoof("Semi-Flat roof");
    }
    public void buildGarden(){
        house.setHasGarden(false);
    }
    public House getHouse(){
        return house;
    }
}
