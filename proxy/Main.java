package proxy;

public class Main {
    
    public static void main(String[] args) {
        
        // Provide a placeholder/representative for another object to control access, add lazy loading, caching, security, or remote access.
        // Client, Subject (Interface), Real Subject (Class) , Proxy (has Real Subject, adds control) class implements same interface. 
        // Common Proxies - Virtual (lazy load), Protection (access control), Remote (RPC), Caching/Logging.
        // Virtual Proxy (lazy loading), Remote Proxy (network calls), Protection Proxy (access control)

        Image im = new ImageProxy("123.png");
        im.display();
        im.display();
    }

}
