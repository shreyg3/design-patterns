package behavioural.command;

public class Main {

    public static void main(String[] args) {

        // Receiver
        OrderService orderService = new OrderService();

        // Invoker
        CommandInvoker invoker = new CommandInvoker();

        // Concrete commands
        Command placeCommand =
                new PlaceOrderCommand(orderService, "ORDER101");

        Command cancelCommand =
                new CancelOrderCommand(orderService, "ORDER102");

        Command refundCommand =
                new RefundOrderCommand(orderService, "ORDER103");

        // Execute commands
        invoker.executeCommand(placeCommand);

        invoker.executeCommand(cancelCommand);

        invoker.executeCommand(refundCommand);
    }
}
