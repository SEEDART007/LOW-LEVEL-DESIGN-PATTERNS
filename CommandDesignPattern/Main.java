package CommandDesignPattern;

interface Command{
    void execute();
}
class TV{
    void turnOn(){
        System.out.println("TV is ON");
    }
    void turnOff() {
        System.out.println("TV is OFF");
    }
}
class TurnOnCommand implements Command{
    TV tv;
    TurnOnCommand(TV tv){
        this.tv = tv;
    }
    public void execute(){
        tv.turnOn();
    }
}
class TurnOffCommand implements Command{
    TV tv;
    TurnOffCommand(TV tv){
        this.tv = tv;
    }
    public void execute(){
        tv.turnOff();
    }
}
class Remote{
    Command command;
   void setCommand(Command command){
        this.command = command;
    }
    void pressButton(){
       command.execute();
    }

}
public class Main {
    public static void main(String[] args) {
        TV tv = new TV();
        Remote remote = new Remote();

        remote.setCommand(new TurnOnCommand(tv));
        remote.pressButton();

        remote.setCommand(new TurnOffCommand(tv));
        remote.pressButton();
    }
}
