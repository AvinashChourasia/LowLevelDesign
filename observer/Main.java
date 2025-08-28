package observer;

public class Main {

    public static void main(String[] args) {
        

        // Observer design pattern defines a one-to-many dependency between objects.
        // When one object (Subject/observable) changes state, all its dependents (Observers) are notified automatically.
        // Ex - You subscribe to a YouTube channel (Subject). When the creator uploads a video, all subscribers (Observers) get notified.

        Youtube channel = new Youtube();

        User u1 = new User("mihir");
        User u2 = new User("harsha");
        User u3 = new User("rishik");

        channel.subscribe(u1);
        channel.subscribe(u2);
        channel.subscribe(u3);

        channel.notify("video upcoming post");
        channel.uploadVideo("Design Patterns in Java");
        System.out.println("--- Harsha unsubscribes ---");
        channel.unsubscribe(u2);
        channel.uploadVideo("Observer Pattern Explained");




        // Establishes publisher-subscriber relationship.
        // Subject = Publisher (maintains state & notifies).
        // Observers = Subscribers (react to updates).
        // Loosely coupled: Subject doesn’t know observer details.
        // used in: Event systems, UI frameworks, stock tickers, messaging systems.
    }
    
}
