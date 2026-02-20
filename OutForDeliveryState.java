import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class OutForDeliveryState implements OrderState {
    private static final int DELAY_SECONDS = 10;
    private ScheduledExecutorService scheduler;

    public OutForDeliveryState(ScheduledExecutorService scheduler) {
        this.scheduler = scheduler;
    }

    @Override
    public void handleState(Order order) {
        System.out.println("Order ID " + order.getOrderId() + " has been delivered.");
        order.notifyObservers(getStateName());

        scheduler.schedule(() -> {
            order.setState(new DeliveredState(scheduler));
        }, DELAY_SECONDS, TimeUnit.SECONDS);
    }

    @Override
    public String getStateName() {
        return "OUT_FOR_DELIVERY";
    }

    public ScheduledExecutorService getScheduler() {
        return scheduler;
    }

    public void setScheduler(ScheduledExecutorService scheduler) {
        this.scheduler = scheduler;
    }
}
