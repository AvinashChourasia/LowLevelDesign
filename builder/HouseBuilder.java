package builder;

// concreate builder
public interface HouseBuilder {
    
    void buildFoundation();
    void buildStructure();
    void buildRoof();
    void buildGarden();
    House getHouse();
}
