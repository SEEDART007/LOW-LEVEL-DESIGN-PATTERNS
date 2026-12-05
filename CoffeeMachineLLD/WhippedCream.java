package CoffeeMachineLLD;

public class WhippedCream extends CoffeeDecorator{
    public WhippedCream(Coffee coffee){
        super(coffee);
    }
    public String getDescription(){
        return coffee.getDescription()+" , WHIPPEDCREAM";
    }
    public double getCost(){
        return coffee.getCost()+50;
    }
}
