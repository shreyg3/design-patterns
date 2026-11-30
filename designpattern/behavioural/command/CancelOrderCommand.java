package behavioural.command;

public class CancelOrderCommand implements Command {

    private OrderService orderService;
    private String orderId;

    public CancelOrderCommand(
            OrderService orderService,
            String orderId) {

        this.orderService = orderService;
        this.orderId = orderId;
    }

    @Override
    public void execute() {
        orderService.cancelOrder(orderId);
    }
}