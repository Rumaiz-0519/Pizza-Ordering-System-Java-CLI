// OrderService.java
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class OrderService {
    private ScheduledExecutorService scheduler;

    public OrderService() {
        scheduler = Executors.newSingleThreadScheduledExecutor();
    }

    public void placeOrder(Order order) {
        System.out.println("Order ID " + order.getOrderId() + " has been placed.");
        order.setState(new PlacedState(scheduler));
    }

    public ScheduledExecutorService getScheduler() {
        return scheduler;
    }

    public void shutdownService() {
        scheduler.shutdown();
        try {
            if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                scheduler.shutdownNow();
            }
        } catch (InterruptedException e) {
            scheduler.shutdownNow();
        }
    }
    public Pizza getPizzaByOrderId(int orderId) {
        return null;
    }

    public void setScheduler(ScheduledExecutorService scheduler) {
        this.scheduler = scheduler;
    }
}
