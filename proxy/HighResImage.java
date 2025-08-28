package proxy;

public class HighResImage implements Image{
    
    private final String filename;
    public HighResImage(String filename){
        this.filename = filename;
        loadFromDisk();
    }

    private void loadFromDisk(){
        System.out.println("Loading high-res image from disk: " + filename);
    }

    public void display(){
        System.out.println("Displaying " + filename);
    }

}
