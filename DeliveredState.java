import java.util.concurrent.ScheduledExecutorService;

public class DeliveredState implements OrderState {
    private ScheduledExecutorService scheduler;

    public DeliveredState(ScheduledExecutorService scheduler) {
        this.scheduler = scheduler;
    }

    @Override
    public void handleState(Order order) {
        System.out.println("Order ID " + order.getOrderId() + " is completed. No further actions.");
        order.notifyObservers(getStateName());
        order.completeOrder();
    }

    @Override
    public String getStateName() {
        return "DELIVERED";
    }

    public ScheduledExecutorService getScheduler() {
        return scheduler;
    }

    public void setScheduler(ScheduledExecutorService scheduler) {
        this.scheduler = scheduler;
    }
}
