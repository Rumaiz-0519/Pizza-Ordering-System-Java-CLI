import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class PlacedState implements OrderState {
    private static final int DELAY_SECONDS = 10;
    private ScheduledExecutorService scheduler;

    public PlacedState(ScheduledExecutorService scheduler) {
        this.scheduler = scheduler;
    }

    @Override
    public void handleState(Order order) {
        System.out.println("Order ID " + order.getOrderId() + " is now being prepared.");
        order.notifyObservers(getStateName());

        scheduler.schedule(() -> {
            order.setState(new InPreparationState(scheduler));
        }, DELAY_SECONDS, TimeUnit.SECONDS);
    }

    @Override
    public String getStateName() {
        return "PLACED";
    }

    public ScheduledExecutorService getScheduler() {
        return scheduler;
    }

    public void setScheduler(ScheduledExecutorService scheduler) {
        this.scheduler = scheduler;
    }
}
