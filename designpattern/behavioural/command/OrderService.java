package behavioural.command;

public class OrderService {

    public void placeOrder(String orderId) {
        System.out.println("Placing order: " + orderId);
    }

    public void cancelOrder(String orderId) {
        System.out.println("Cancelling order: " + orderId);
    }

    public void refundOrder(String orderId) {
        System.out.println("Refunding order: " + orderId);
    }
}
