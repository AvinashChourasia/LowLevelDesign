package bridge;

public class Main {
    

    public static void main(String[] args) {
        
        // here basically we separate the abstraction from implementation so that we can vary both the things independently
        // let's see an example when u have multiple dimensions of variations (eg., shape + renderer)
        // so abstract class is shape but we have renderer implementation which is used by abstract class, according to their necessasities to create a different shape.
        // This helps to avoid explosion of subclasses
        // Bridge decouples abstraction (Shape) from implementation (Renderer).

        Shape s1 = new Circle(new VectorRenderer(), 5.3f);
        Shape s2 = new Circle(new RasterRenderer(), 2.3f);

        s1.draw();
        s2.draw();
    }

}
