package proxy;

public class ImageProxy implements Image{
    
    private final String filename;
    private HighResImage realImage;

    public ImageProxy(String filename){
        this.filename = filename;
    }

    public void display(){
        if(realImage == null){
            realImage = new HighResImage(filename); // load on first use (provide lazy loading by this proxy class)
        }
        realImage.display();
    }

}
