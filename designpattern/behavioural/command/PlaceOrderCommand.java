package behavioural.command;

public class PlaceOrderCommand implements Command {

    private OrderService orderService;
    private String orderId;

    public PlaceOrderCommand(
            OrderService orderService,
            String orderId) {

        this.orderService = orderService;
        this.orderId = orderId;
    }

    @Override
    public void execute() {
        orderService.placeOrder(orderId);
    }
}