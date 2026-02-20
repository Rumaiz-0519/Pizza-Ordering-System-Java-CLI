public abstract class OrderDecorator implements OrderComponent {
    protected OrderComponent decoratedOrder;

    public OrderDecorator(OrderComponent decoratedOrder) {
        this.decoratedOrder = decoratedOrder;
    }

    @Override
    public double getCost() {
        return decoratedOrder.getCost();
    }

    @Override
    public String getDescription() {
        return decoratedOrder.getDescription();
    }
}
