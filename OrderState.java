public interface OrderState {
    void handleState(Order order);
    String getStateName();
}
