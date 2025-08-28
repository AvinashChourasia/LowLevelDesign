package state;

public class NoCoinState implements State{
    
    private VendingMachine machine;

    public NoCoinState(VendingMachine machine){
        this.machine = machine;
    }

    public void insertCoin(){
        System.out.println("coin inserted");
        machine.setState(machine.getHasCoinState());
    }

    public void selectProduct(){
        System.out.println("Insert coin first");
    }

    public void dispense(){
        System.out.println("Insert coin first");
    }

}
