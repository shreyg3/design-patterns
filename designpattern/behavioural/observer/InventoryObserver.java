package behavioural.observer;

public class InventoryObserver implements OrderObserver {

    @Override
    public void update(String orderId) {
        System.out.println(
                "Inventory updated for order: " + orderId
        );
    }
}
