package CoffeeMachineLLD;

public class Main {
    public static void main(String[] args) {
        Coffee coffee = new Cappuccino();

        coffee = new Milk(coffee);
        coffee = new WhippedCream(coffee);

        System.out.println("Order: " + coffee.getDescription());
        System.out.println("Total: Rs. " + coffee.getCost());
    }
}
