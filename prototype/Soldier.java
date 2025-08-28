package prototype;

public class Soldier implements GameCharacter{
    
    private String weapon;
    private int health;

    public Soldier(String weapon, int health){
        this.weapon = weapon;
        this.health = health;
    }

    @Override
    public GameCharacter clone(){
        return new Soldier(this.weapon, this.health);
    }

    @Override
    public String toString(){
        return "Soldier [weapon=" + weapon + ", health=" + health + "]";
    }

}
