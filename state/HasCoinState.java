package state;

public class HasCoinState implements State{
    
    private VendingMachine machine;

    public HasCoinState(VendingMachine machine){
        this.machine = machine;
    }

    public void insertCoin(){
        System.out.println("Coins already inserted.");
    }

    public void selectProduct(){
        System.out.println("product selected");
        machine.setState(machine.getDispenseState());
    }

    public void dispense(){
        System.out.println("Select product first.");
    }

}
