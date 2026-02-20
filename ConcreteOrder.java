public class ConcreteOrder implements OrderComponent {
    private Order order;

    public ConcreteOrder(Order order) {
        this.order = order;
    }

    @Override
    public double getCost() {
        return order.getTotalPrice();
    }

    @Override
    public String getDescription() {
        return "Order ID: " + order.getOrderId();
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}
