import java.util.ArrayList;
import java.util.List;

public class Pizza {
    private String name;
    private Crust crust;
    private Sauce sauce;
    private Cheese cheese;
    private List<Topping> toppings;

    private Pizza(PizzaBuilder builder) {
        this.name = builder.name;
        this.crust = builder.crust;
        this.sauce = builder.sauce;
        this.cheese = builder.cheese;
        this.toppings = builder.toppings;
    }

    public String getName() { return name; }
    public Crust getCrust() { return crust; }
    public Sauce getSauce() { return sauce; }
    public Cheese getCheese() { return cheese; }
    public List<Topping> getToppings() { return toppings; }

    @Override
    public String toString() {
        return name + " [" + crust + ", " + sauce + ", " + cheese + ", Toppings: " + toppings + "] - LKR " + String.format("%.2f", calculatePrice());
    }

    public double calculatePrice() {
        double basePrice = 750.0; 
        basePrice += crust.getPrice() * 3;
        basePrice += sauce.getPrice() * 3;
        basePrice += cheese.getPrice() * 3;
        for (Topping topping : toppings) {
            basePrice += topping.getPrice() * 3;
        }
        return basePrice;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCrust(Crust crust) {
        this.crust = crust;
    }

    public void setSauce(Sauce sauce) {
        this.sauce = sauce;
    }

    public void setCheese(Cheese cheese) {
        this.cheese = cheese;
    }

    public void setToppings(List<Topping> toppings) {
        this.toppings = toppings;
    }

    public static class PizzaBuilder {
        private String name;
        private Crust crust;
        private Sauce sauce;
        private Cheese cheese;
        private List<Topping> toppings = new ArrayList<>();

        public PizzaBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public PizzaBuilder setCrust(Crust crust) {
            this.crust = crust;
            return this;
        }

        public PizzaBuilder setSauce(Sauce sauce) {
            this.sauce = sauce;
            return this;
        }

        public PizzaBuilder setCheese(Cheese cheese) {
            this.cheese = cheese;
            return this;
        }

        public PizzaBuilder addTopping(Topping topping) {
            this.toppings.add(topping);
            return this;
        }

        public Pizza build() {
            if (name == null || name.isEmpty()) {
                name = "Custom Pizza";
            }
            if (crust == null) {
                crust = Crust.THIN;
            }
            if (sauce == null) {
                sauce = Sauce.TOMATO;
            }
            if (cheese == null) {
                cheese = Cheese.MOZZARELLA;
            }
            return new Pizza(this);
        }
    }
}
