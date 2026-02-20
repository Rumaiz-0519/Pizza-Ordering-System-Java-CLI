public class BasicOrder implements OrderComponent {
    private Pizza pizza;

    public BasicOrder(Pizza pizza) {
        this.pizza = pizza;
    }

    @Override
    public double getCost() {
        return pizza.calculatePrice();
    }

    @Override
    public String getDescription() {
        return pizza.toString();
    }

    public Pizza getPizza() {
        return pizza;
    }

    public void setPizza(Pizza pizza) {
        this.pizza = pizza;
    }
}
