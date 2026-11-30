package behavioural.observer;

import java.util.ArrayList;
import java.util.List;

public class OrderService {

    private final List<OrderObserver> observers = new ArrayList<>();

    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers(String orderId) {
        for (OrderObserver observer : observers) {
            observer.update(orderId);
        }
    }

    public void placeOrder(String orderId) {

        System.out.println("Order placed: " + orderId);

        notifyObservers(orderId);
    }
}
