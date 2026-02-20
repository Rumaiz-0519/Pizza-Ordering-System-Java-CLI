public class SpecialPackagingDecorator extends OrderDecorator {
    private double packagingCost = 500.0; 

    public SpecialPackagingDecorator(OrderComponent decoratedOrder) {
        super(decoratedOrder);
    }

    @Override
    public double getCost() {
        return super.getCost() + packagingCost;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", Special Packaging";
    }

    public double getPackagingCost() {
        return packagingCost;
    }

    public void setPackagingCost(double packagingCost) {
        this.packagingCost = packagingCost;
    }
}
