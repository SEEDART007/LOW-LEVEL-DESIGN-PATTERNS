package TrafficSignalLLD;


import java.util.LinkedHashMap;
import java.util.Map;

interface TimingStrategy{
    int getDirection(String signal);
}
class FixedTimingStrategy implements TimingStrategy{
    public int getDirection(String signal){
        switch (signal){
            case "RED":
                return 30;
            case "YELLOW":
                return 5;
            case "GREEN":
                return 25;
                default:
                return 0;
        }

    }
}
interface SignalState{
    void next(TrafficSignal signal);
    void display();
    String getName();

}
class TrafficSignal{
    SignalState redState;
    SignalState yellowState;
    SignalState greenState;

    SignalState currState;

    TimingStrategy timingStrategy;

    String direction;

    public TrafficSignal(String direction, TimingStrategy timingStrategy) {
        this.direction = direction;
        this.timingStrategy = timingStrategy;

        redState = new RedState();
        greenState = new GreenState();
        yellowState = new YellowState();

        currState = redState;
    }
    void setState(SignalState state){
        this.currState = state;
    }
    void next(){
        currState.next(this);
    }
    void display(){
        currState.display();
    }
    int getDuration() {
        return timingStrategy.getDirection(
                currState.getName()
        );
    }

    String getDirection() {
        return direction;
    }

    SignalState getRedState() {
        return redState;
    }

    SignalState getGreenState() {
        return greenState;
    }

    SignalState getYellowState() {
        return yellowState;
    }
}
class RedState implements SignalState{
    public void next(TrafficSignal signal){
        System.out.println("Changing RED -> GREEN");

        signal.setState(signal.getGreenState());
    }
    public void display(){
        System.out.println("RED : STOP");
    }
    public String getName(){
        return "RED";
    }
}
class YellowState implements SignalState{
    public void next(TrafficSignal signal){
        System.out.println("Changing YELLOW -> RED");

        signal.setState(signal.getRedState());
    }
    public void display(){
        System.out.println("YELLOW : WAIT");
    }
    public String getName(){
        return "YELLOW";
    }
}
class GreenState implements SignalState{
    public void next(TrafficSignal signal){
        System.out.println("Changing GREEN -> YELLOW");

        signal.setState(signal.getYellowState());
    }
    public void display(){
        System.out.println("GREEN : GO");
    }
    public String getName(){
        return "GREEN";
    }
}
class Intersection {

    Map<String, TrafficSignal> signals = new LinkedHashMap<>();

    void addSignal(TrafficSignal signal) {
        signals.put(signal.getDirection(), signal);
    }

    void showSignals() {

        for(TrafficSignal signal : signals.values()) {

            System.out.println("\nDirection: "
                    + signal.getDirection());

            signal.display();

            System.out.println(
                    "Duration: " + signal.getDuration() + " seconds"
            );
        }
    }

    void changeSignal(String direction) {

        TrafficSignal signal = signals.get(direction);

        if(signal == null) {
            System.out.println("Invalid direction");
            return;
        }

        signal.next();
    }
}

public class Main {
    public static void main(String[] args) {
        TimingStrategy strategy = new FixedTimingStrategy();

        Intersection intersection = new Intersection();

        // Create signals
        TrafficSignal north = new TrafficSignal("NORTH", strategy);
        TrafficSignal south = new TrafficSignal("SOUTH", strategy);
        TrafficSignal east = new TrafficSignal("EAST", strategy);
        TrafficSignal west = new TrafficSignal("WEST", strategy);

        // Add signals
        intersection.addSignal(north);
        intersection.addSignal(south);
        intersection.addSignal(east);
        intersection.addSignal(west);

        // Initial status
        System.out.println("INITIAL TRAFFIC SIGNALS");
        intersection.showSignals();

        // Change North signal
        System.out.println("\n--- NORTH SIGNAL CHANGE ---");

        intersection.changeSignal("NORTH");

        north.display();

        // Change again
        intersection.changeSignal("NORTH");

        north.display();

        // Change again
        intersection.changeSignal("NORTH");

        north.display();

        // Final status
        System.out.println("\nFINAL STATUS");
        intersection.showSignals();
    }
}
