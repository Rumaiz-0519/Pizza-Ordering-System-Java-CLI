import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class InPreparationState implements OrderState {
    private static final int DELAY_SECONDS = 10;
    private ScheduledExecutorService scheduler;

    public InPreparationState(ScheduledExecutorService scheduler) {
        this.scheduler = scheduler;
    }

    @Override
    public void handleState(Order order) {
        System.out.println("Order ID " + order.getOrderId() + " is out for delivery.");
        order.notifyObservers(getStateName());

        scheduler.schedule(() -> {
            order.setState(new OutForDeliveryState(scheduler));
        }, DELAY_SECONDS, TimeUnit.SECONDS);
    }

    @Override
    public String getStateName() {
        return "IN_PREPARATION";
    }

    public ScheduledExecutorService getScheduler() {
        return scheduler;
    }

    public void setScheduler(ScheduledExecutorService scheduler) {
        this.scheduler = scheduler;
    }
}
