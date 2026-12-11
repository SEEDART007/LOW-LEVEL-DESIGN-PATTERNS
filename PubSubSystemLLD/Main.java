package PubSubSystemLLD;

import java.util.*;

interface Subscriber{
    void onMessage(String message);
}
class Publisher{
    private EventBus eventBus;
    Publisher(EventBus eventBus){
        this.eventBus = eventBus;
    }
    void publish(String topic, String message){
        eventBus.publish(topic,message);
    }
}
class EventBus{
    Map<String, List<Subscriber>> subscribers = new HashMap<>();
    void subscribe(String topic , Subscriber subscriber){
        subscribers.computeIfAbsent(topic,k->new ArrayList<>()).add(subscriber);
    }
    void unsubscribe(String topic , Subscriber subscriber){
        List<Subscriber> list = subscribers.get(topic);
        if(list!=null){
            list.remove(subscriber);
        }
    }
    void publish(String topic, String message){
        List<Subscriber> list = subscribers.get(topic);
        if(list==null){
            return;
        }
        for(Subscriber subscriber : list){
            subscriber.onMessage(message);
        }
    }
}
class EmailSubscriber implements Subscriber {

    public void onMessage(String message) {
        System.out.println("Email received: " + message);
    }
}
class SMSSubscriber implements Subscriber{
    public void onMessage(String message){
        System.out.println("SMS Received: "+message);
    }
}
public class Main {
    public static void main(String[] args) {
        EventBus eventBus = new EventBus();

        Publisher publisher = new Publisher(eventBus);

        Subscriber email = new EmailSubscriber();
        Subscriber sms = new SMSSubscriber();

        // Subscribe
        eventBus.subscribe("ORDER", email);
        eventBus.subscribe("ORDER", sms);

        // Publish
        publisher.publish("ORDER", "Order #101 created");

        // Unsubscribe
        eventBus.unsubscribe("ORDER", sms);

        publisher.publish("ORDER", "Order #102 created");
    }
}
