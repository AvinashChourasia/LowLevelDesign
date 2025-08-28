package flyweight;

public class CharacterGlyph implements Glyph{
    
    private final char symbol; // intrinsic (shared)

    public CharacterGlyph(char symbol){
        this.symbol = symbol;
    }

    @Override
    public void render(String font, int size, int x, int y){
        System.out.println("Drawing '" + symbol + "' in font " + font + ", size " + size + " at (" + x + "," + y + ")");
    }

}
