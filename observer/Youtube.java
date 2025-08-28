package observer;

import java.util.*;

public class Youtube implements Subject{
    
    private List<Observer> subscribers = new ArrayList<>();
    
    @Override
    public void subscribe(Observer o){
        subscribers.add(o);
    }

    @Override
    public void unsubscribe(Observer o){
        subscribers.remove(o);
    }

    @Override
    public void notify(String message){
        for(Observer o : subscribers){
            o.update(message);
        }
    }

    public void uploadVideo(String title){
        System.out.println("Channel uploaded new video: " + title);
        notify("New video: " + title);
    }

}
