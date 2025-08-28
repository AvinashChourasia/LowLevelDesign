package facade;

public class Main {

    public static void main(String[] args) {
        
        // facade design pattern helps to create a simple unified interface to a complex subsystems
        // means if there are various subsystem, then put it in a main system and call it.
        // So, that it hides the complexity and exposes a clean API.
        // ex - i want to just convert a file to another type and save it as.  := file load -> file detect -> convert -> save to different format

        // Facade: Simple entry point to complex subsystems.

        VideoFacade v = new VideoFacade();
        v.convertToMP4("movie.mkv");
    }


}
