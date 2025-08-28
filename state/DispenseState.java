package state;

public class DispenseState implements State{
    
    private VendingMachine machine;

    public DispenseState(VendingMachine machine){
        this.machine = machine;
    }

    public void insertCoin(){
        System.out.println("coin inserted");
    }

    public void selectProduct(){
        System.out.println("product selected");
    }

    public void dispense(){
        System.out.println("product dispensed");
        machine.setState(machine.getNoCoinState());
    }

}
