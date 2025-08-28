package state;


public class VendingMachine {
    
    private State noCoinState;
    private State hasCoinState;
    private State dispenState;
    private State currenState;

    public VendingMachine(){
        noCoinState = new NoCoinState(this);
        hasCoinState = new HasCoinState(this);
        dispenState = new DispenseState(this);
        currenState = noCoinState;
    }

    public void setState(State state){
        currenState = state;
    }

    public State getNoCoinState(){
        return noCoinState;
    }

    public State getHasCoinState(){
        return hasCoinState;
    }

    public State getDispenseState(){
        return dispenState;
    }

    public void insertCoin(){
        currenState.insertCoin();
    }
    public void selectProduct(){
        // System.out.println(currenState);
        currenState.selectProduct();
    }
    public void dispense(){
        currenState.dispense();
    }


}
