import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Menu {
    private List<Pizza> pizzas;

    public Menu() {
        pizzas = new ArrayList<>();
        addPredefinedPizzas();
    }

    private void addPredefinedPizzas() {
        Pizza margherita = new Pizza.PizzaBuilder()
                .setName("Margherita")
                .setCrust(Crust.THIN)
                .setSauce(Sauce.TOMATO)
                .setCheese(Cheese.MOZZARELLA)
                .addTopping(Topping.MUSHROOMS)
                .build();

        Pizza pepperoniFeast = new Pizza.PizzaBuilder()
                .setName("Pepperoni Feast")
                .setCrust(Crust.THICK)
                .setSauce(Sauce.BARBECUE)
                .setCheese(Cheese.CHEDDAR)
                .addTopping(Topping.PEPPERONI)
                .addTopping(Topping.BACON)
                .build();

        Pizza veggieDelight = new Pizza.PizzaBuilder()
                .setName("Veggie Delight")
                .setCrust(Crust.STUFFED)
                .setSauce(Sauce.TOMATO)
                .setCheese(Cheese.SWISS)
                .addTopping(Topping.OLIVES)
                .addTopping(Topping.GREEN_PEPPERS)
                .addTopping(Topping.ONIONS)
                .build();

        pizzas.add(margherita);
        pizzas.add(pepperoniFeast);
        pizzas.add(veggieDelight);
    }

    public void displayMenu() {
        System.out.println("----- MENU -----");
        for (int i = 0; i < pizzas.size(); i++) {
            System.out.println((i + 1) + ". " + pizzas.get(i));
        }
        System.out.println("----------------");
    }

    public Pizza getPizzaByNumber(int number) {
        if (number >= 1 && number <= pizzas.size()) {
            return pizzas.get(number - 1);
        }
        return null;
    }

    public void addPizza(Pizza pizza) {
        pizzas.add(pizza);
        System.out.println("Pizza added to the menu.");
    }

    public void displayTopRatedPizzas(OrderService orderService, FeedbackService feedbackService) {
        Map<Pizza, Double> ratings = feedbackService.getAverageRatings(orderService);
        if (ratings.isEmpty()) {
            System.out.println("No feedback available to display top-rated pizzas.");
            return;
        }

        List<Map.Entry<Pizza, Double>> sortedPizzas = feedbackService.sortPizzasByRatingDescending(ratings);

        System.out.println("---- Top-Rated Pizzas ----");
        int count = 0;
        for (Map.Entry<Pizza, Double> entry : sortedPizzas) {
            if (count >= 5) break; 
            System.out.println((count + 1) + ". " + entry.getKey() + " - Average Rating: " + String.format("%.2f", entry.getValue()));
            count++;
        }
        System.out.println("---------------------------");
    }

    public List<Pizza> getPizzas() {
        return pizzas;
    }

    public void setPizzas(List<Pizza> pizzas) {
        this.pizzas = pizzas;
    }
}
