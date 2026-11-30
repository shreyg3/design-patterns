package behavioural.strategy;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Select Payment Method:");
        System.out.println("1. Credit Card");
        System.out.println("2. UPI");
        System.out.println("3. Wallet");

        int choice = scanner.nextInt();

        String paymentType;

        switch (choice) {
            case 1:
                paymentType = "CREDIT_CARD";
                break;

            case 2:
                paymentType = "UPI";
                break;

            case 3:
                paymentType = "WALLET";
                break;

            default:
                throw new IllegalArgumentException("Invalid choice");
        }

        // Dynamically select the strategy
        PaymentStrategy strategy =
                PaymentStrategyFactory.getStrategy(paymentType);

        // Inject selected strategy into Context
        PaymentService paymentService =
                new PaymentService(strategy);

        // Execute selected strategy
        paymentService.pay();

        scanner.close();
    }
}