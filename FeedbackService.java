import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FeedbackService {
    private List<Feedback> feedbacks = new ArrayList<>();

    public void submitFeedback(Feedback feedback) {
        feedbacks.add(feedback);
        System.out.println("Feedback submitted for Order ID: " + feedback.getOrderId());
    }

    public List<Feedback> getAllFeedbacks() {
        return feedbacks;
    }

    public Map<Pizza, Double> getAverageRatings(OrderService orderService) {
        Map<Pizza, List<Integer>> pizzaRatings = new HashMap<>();
        for (Feedback feedback : feedbacks) {
            Pizza pizza = orderService.getPizzaByOrderId(feedback.getOrderId());
            if (pizza != null) {
                pizzaRatings.computeIfAbsent(pizza, k -> new ArrayList<>()).add(feedback.getRating());
            }
        }

        Map<Pizza, Double> averageRatings = new HashMap<>();
        for (Map.Entry<Pizza, List<Integer>> entry : pizzaRatings.entrySet()) {
            double average = entry.getValue().stream().mapToInt(Integer::intValue).average().orElse(0.0);
            averageRatings.put(entry.getKey(), average);
        }
        return averageRatings;
    }

    public List<Map.Entry<Pizza, Double>> sortPizzasByRatingDescending(Map<Pizza, Double> ratings) {
        List<Map.Entry<Pizza, Double>> sortedPizzas = new ArrayList<>(ratings.entrySet());
        sortedPizzas.sort((e1, e2) -> Double.compare(e2.getValue(), e1.getValue()));
        return sortedPizzas;
    }

    public List<Feedback> getFeedbacks() {
        return feedbacks;
    }

    public void setFeedbacks(List<Feedback> feedbacks) {
        this.feedbacks = feedbacks;
    }
}
