package behavioural.observer;

public class SMSObserver implements OrderObserver {

    @Override
    public void update(String orderId) {
        System.out.println(
                "SMS notification sent for order: " + orderId
        );
    }
}
