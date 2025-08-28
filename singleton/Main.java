package singleton;

public class Main {
    public static void main(String[] args) {
        
        // singleton - if u want to create only one instance of a class, and use it various places (define it globally) 
        // DB connection, logger instance, etc.

        Logger logger = Logger.getInstance();
        logger.log("System started");
    }
}
