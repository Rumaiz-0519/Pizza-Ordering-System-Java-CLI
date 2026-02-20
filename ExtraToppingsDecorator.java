public class ExtraToppingsDecorator extends OrderDecorator {
    private Topping extraTopping;

    public ExtraToppingsDecorator(OrderComponent decoratedOrder, Topping extraTopping) {
        super(decoratedOrder);
        this.extraTopping = extraTopping;
    }

    @Override
    public double getCost() {
        return super.getCost() + (extraTopping.getPrice());
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Extra Topping: " + extraTopping;
    }

    public Topping getExtraTopping() {
        return extraTopping;
    }

    public void setExtraTopping(Topping extraTopping) {
        this.extraTopping = extraTopping;
    }
}
