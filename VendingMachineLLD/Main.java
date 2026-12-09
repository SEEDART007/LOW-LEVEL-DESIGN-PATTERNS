
import java.util.*;

// 1. Product
class Product {
    String name;
    int price;

    Product(String name, int price) {
        this.name = name;
        this.price = price;
    }
}

// 2. Payment Strategy
interface Payment {
    boolean pay(int amount);
}

class CashPayment implements Payment {
    public boolean pay(int amount) {
        System.out.println("Paid using cash: " + amount);
        return true;
    }
}

class UPIPayment implements Payment {
    public boolean pay(int amount) {
        System.out.println("Paid using UPI: " + amount);
        return true;
    }
}

// 3. State Interface
interface State {
    void select(String slot);
    void pay();
    void dispense();
    void cancel();
}

// 4. Vending Machine (Context)
class VendingMachine {

    Map<String, Product> products = new HashMap<>();
    Map<String, Integer> stock = new HashMap<>();

    State idleState, selectedState, dispensingState;
    State currentState;

    Payment payment;
    Product selectedProduct;
    String selectedSlot;

    VendingMachine() {
        idleState = new IdleState(this);
        selectedState = new SelectedState(this);
        dispensingState = new DispensingState(this);

        currentState = idleState;
    }

    void addProduct(String slot, Product p, int quantity) {
        products.put(slot, p);
        stock.put(slot, quantity);
    }

    void setPayment(Payment payment) {
        this.payment = payment;
    }

    void setState(State state) {
        currentState = state;
    }

    void select(String slot) {
        currentState.select(slot);
    }

    void pay() {
        currentState.pay();
    }

    void dispense() {
        currentState.dispense();
    }

    void cancel() {
        currentState.cancel();
    }
}

// 5. Idle State
class IdleState implements State {

    VendingMachine vm;

    IdleState(VendingMachine vm) {
        this.vm = vm;
    }

    public void select(String slot) {
        if (!vm.products.containsKey(slot) ||
                vm.stock.get(slot) <= 0) {
            System.out.println("Product unavailable");
            return;
        }

        vm.selectedSlot = slot;
        vm.selectedProduct = vm.products.get(slot);

        System.out.println("Selected: " +
                vm.selectedProduct.name);

        vm.setState(vm.selectedState);
    }
    // we can add syncronized keywords before these func to prevent concurrent ops
    public void pay() {
        System.out.println("Select product first");
    }

    public void dispense() {
        System.out.println("Make selection first");
    }

    public void cancel() {
        System.out.println("Nothing to cancel");
    }
}

// 6. Product Selected State
class SelectedState implements State {

    VendingMachine vm;

    SelectedState(VendingMachine vm) {
        this.vm = vm;
    }

    public void select(String slot) {
        System.out.println("Product already selected");
    }

    public void pay() {
        if (vm.payment == null) {
            System.out.println("Choose payment method");
            return;
        }

        boolean success =
                vm.payment.pay(vm.selectedProduct.price);

        if (success) {
            vm.setState(vm.dispensingState);
        } else {
            System.out.println("Payment failed");
            cancel();
        }
    }

    public void dispense() {
        System.out.println("Please pay first");
    }

    public void cancel() {
        vm.selectedProduct = null;
        vm.selectedSlot = null;
        vm.setState(vm.idleState);

        System.out.println("Transaction cancelled");
    }
}

// 7. Dispensing State
class DispensingState implements State {

    VendingMachine vm;

    DispensingState(VendingMachine vm) {
        this.vm = vm;
    }

    public void select(String slot) {
        System.out.println("Currently dispensing");
    }

    public void pay() {
        System.out.println("Payment already completed");
    }

    public void dispense() {
        String slot = vm.selectedSlot;

        // Reduce inventory
        vm.stock.put(slot, vm.stock.get(slot) - 1);

        System.out.println("Dispensing: " +
                vm.selectedProduct.name);

        // Reset machine
        vm.selectedProduct = null;
        vm.selectedSlot = null;

        vm.setState(vm.idleState);
    }

    public void cancel() {
        System.out.println("Cannot cancel after payment");
    }
}

// 8. Main
public class Main {

    public static void main(String[] args) {

        VendingMachine vm = new VendingMachine();

        // Add products
        vm.addProduct("A1", new Product("Coke", 40), 5);
        vm.addProduct("A2", new Product("Pepsi", 35), 3);

        // Select payment method
        vm.setPayment(new UPIPayment());
        System.out.println(
                "Coke Available: " + vm.stock.get("A1")
        );

        // Customer transaction
        vm.select("A1");
        vm.pay();
        vm.dispense();

        // Check remaining stock
        System.out.println(
                "Remaining Coke: " + vm.stock.get("A1")
        );
    }
}
