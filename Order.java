import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledExecutorService;

public class Order {
    private static int idCounter = 1;
    private int orderId;
    private User user;
    private List<Pizza> orderedPizzas;
    private List<OrderObserver> observers;
    private OrderState currentState;
    private CountDownLatch latch = new CountDownLatch(1); 

    public Order(User user, ScheduledExecutorService scheduler) {
        this.orderId = idCounter++;
        this.user = user;
        this.orderedPizzas = new ArrayList<>();
        this.observers = new ArrayList<>();
        this.currentState = new PlacedState(scheduler); 
    }

    public int getOrderId() { return orderId; }
    public User getUser() { return user; }
    public List<Pizza> getOrderedPizzas() { return orderedPizzas; }

    public void addPizza(Pizza pizza) {
        orderedPizzas.add(pizza);
    }

    public double getTotalPrice() {
        double total = 0.0;
        for (Pizza pizza : orderedPizzas) {
            total += pizza.calculatePrice();
        }
        return total;
    }

    public void registerObserver(OrderObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(String status) {
        for (OrderObserver observer : observers) {
            observer.update(status);
        }
    }

    public synchronized void setState(OrderState state) {
        this.currentState = state;
        currentState.handleState(this);
    }

    public synchronized String getCurrentState() {
        return currentState.getStateName();
    }

    public void awaitCompletion() throws InterruptedException {
        latch.await();
    }

    public void completeOrder() {
        latch.countDown();
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setOrderedPizzas(List<Pizza> orderedPizzas) {
        this.orderedPizzas = orderedPizzas;
    }

    public List<OrderObserver> getObservers() {
        return observers;
    }

    public void setObservers(List<OrderObserver> observers) {
        this.observers = observers;
    }

    public CountDownLatch getLatch() {
        return latch;
    }

    public void setLatch(CountDownLatch latch) {
        this.latch = latch;
    }
}
