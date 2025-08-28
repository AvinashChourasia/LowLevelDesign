package adapter;

public class Main {

    public static void main(String[] args) {
        
        // Convert the interface of a class into another interface the client expects.
        // It allows incompatible interfaces to work together.
        // Integrating a new library into existing code.
        // Using legacy code with a new system.
        // Component -> client, target interface, adaptee (incompatible), adapter (wraps an incompatible class to make it compatible.)
        // ex. - want to play movie from media player but file type is vlc. so, use adapter to play the movie.

        MediaPlayer m = new MediaAdapter(new VLCPlayer());
        m.play("Narnia.vlc");
    }
    
}
