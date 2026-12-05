package CoffeeMachineLLD;

public class Sugar extends CoffeeDecorator{
    public Sugar(Coffee coffee){
        super(coffee);
    }
    public String getDescription(){
        return coffee.getDescription()+" , SUGAR";
    }
    public double getCost(){
        return coffee.getCost()+30;
    }
}
