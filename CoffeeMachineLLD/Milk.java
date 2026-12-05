package CoffeeMachineLLD;

public class Milk extends CoffeeDecorator{
    public Milk(Coffee coffee){
        super(coffee);
    }
    public String getDescription(){
        return coffee.getDescription()+" ,MILK";
    }
    public double getCost(){
        return coffee.getCost()+20;
    }
}
