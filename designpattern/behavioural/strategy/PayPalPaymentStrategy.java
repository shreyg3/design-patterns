package behavioural.strategy;

public class PayPalPaymentStrategy implements PaymentStrategy {

    @Override
    public void pay() {
        System.out.println("PayPal Payment !!!");

    }
}
