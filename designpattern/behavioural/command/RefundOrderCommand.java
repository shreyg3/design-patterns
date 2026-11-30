package behavioural.command;

public class RefundOrderCommand implements Command {

    private OrderService orderService;
    private String orderId;

    public RefundOrderCommand(
            OrderService orderService,
            String orderId) {

        this.orderService = orderService;
        this.orderId = orderId;
    }

    @Override
    public void execute() {
        orderService.refundOrder(orderId);
    }
}