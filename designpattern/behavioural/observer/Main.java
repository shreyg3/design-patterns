package behavioural.observer;

public class Main {

    public static void main(String[] args) {

        OrderService orderService = new OrderService();

        // Register observers
        orderService.addObserver(new EmailObserver());
        orderService.addObserver(new SMSObserver());
        orderService.addObserver(new InventoryObserver());

        // Place order
        orderService.placeOrder("ORD-101");
    }
}
