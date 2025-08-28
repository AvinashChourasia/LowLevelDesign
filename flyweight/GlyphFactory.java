package flyweight;
import java.util.*;

public class GlyphFactory {
    
    private final Map<Character, Glyph> pool = new HashMap<>();

    public Glyph getGlyph(char c){
        pool.putIfAbsent(c, new CharacterGlyph(c));
        return pool.get(c);
    }

}
