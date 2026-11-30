package behavioural.strategy;

public class PaymentStrategyFactory {

    public static PaymentStrategy getStrategy(String paymentType) {

        switch (paymentType.toUpperCase()) {

            case "CREDIT_CARD":
                return new PayPalPaymentStrategy();

            case "UPI":
                return new UPIPaymentStrategy();

            case "WALLET":
                return new WalletPaymentStrategy();

            default:
                throw new IllegalArgumentException(
                        "Unsupported payment method: " + paymentType
                );
        }
    }
}