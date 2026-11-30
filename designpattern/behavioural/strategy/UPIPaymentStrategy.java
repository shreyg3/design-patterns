package behavioural.strategy;

public class UPIPaymentStrategy implements PaymentStrategy {
    @Override
    public void pay() {
        System.out.println("UPI Payment !!!");

    }
}
