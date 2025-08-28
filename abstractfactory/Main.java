package abstractfactory;

public class Main {
    
    public static void main(String[] args) {
        
        UIFactory factory;

        factory = new WindowsFactory();
        // factory = new MacFactory();
        Button b = factory.createButton();
        Checkbox c = factory.createCheckbox();
        b.render();
        c.render();

    }
}
