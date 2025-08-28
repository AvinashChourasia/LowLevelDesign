package flyweight;

public class Main {
    
    public static void main(String[] args) {
        
        // Flyweight design pattern aims to minimize memory usage by sharing common data between multiple objects. (instead of storing it in every object separately)
        // Separate intrinsic (shared) from extrinsic (context) state.
        // Intrinsic State → Shared, invariant, common data. (stored once, shared by flyweights)
        // Extrinsic State → Context-specific, varies per object. (passed when needed)
        // Ex - a text editor (MS Word, Notepad++), Trees in a game (same texture, different positions), Chess game pieces

        // Flyweight emphasizes sharing common objects, while Prototype emphasizes copying objects to create new, independent instances.
        // Flyweight: Share immutable intrinsic state to save memory.

        GlyphFactory factory = new GlyphFactory();

        Glyph g1 = factory.getGlyph('A');
        Glyph g2 = factory.getGlyph('B');
        Glyph g3 = factory.getGlyph('A');


        g1.render("Arial",12, 0, 0);
        g2.render("Poppins", 25, 15, 3);
        g3.render("Math", 12, 10, 8);

        System.out.println(g1 == g3);
    }

}
