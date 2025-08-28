package command;

public class Main {
    
    public static void main(String[] args) {
        

        // Command pattern just encapsulates a request as an object, thereby letting you parameterize clients with different requests, queue them, or log them.
        // components -> command (interface), different command (class), invoker (remote control), reciever (actual object like tv, toy)
        // Ex - access tv with a remote, remote control toy, light, etc.

        Light newLight = new Light();

        Command on = new TurnOnLightCommand(newLight);
        Command off = new TurnOffLightCommand(newLight);

        RemoteContol remote = new RemoteContol();

        remote.setCommand(on);
        remote.pressButton();
        
        remote.setCommand(off);
        remote.pressButton();


        // Decouples the sender (Invoker) from the receiver (Light).
        // Supports queuing requests, logging requests, and undo/redo.
        // Each action is wrapped in a command object.
        // Used in: GUI buttons, task scheduling, transactional systems, game controls.

    }
}
