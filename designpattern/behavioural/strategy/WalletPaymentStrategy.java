package behavioural.strategy;

public class WalletPaymentStrategy implements PaymentStrategy {
    @Override
    public void pay() {
        System.out.println("Wallet Payment !!!");
    }
}
