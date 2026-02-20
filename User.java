import java.util.ArrayList;
import java.util.List;

public class User {
    private int userId;
    private String name;
    private String contactInfo;
    private List<Pizza> favoritePizzas;
    private int loyaltyPoints;

    public User(int userId, String name, String contactInfo) {
        this.userId = userId;
        this.name = name;
        this.contactInfo = contactInfo;
        this.favoritePizzas = new ArrayList<>();
        this.loyaltyPoints = 0;
    }

    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getContactInfo() { return contactInfo; }
    public List<Pizza> getFavoritePizzas() { return favoritePizzas; }
    public int getLoyaltyPoints() { return loyaltyPoints; }

    public void addFavoritePizza(Pizza pizza) {
        favoritePizzas.add(pizza);
    }

    public void removeFavoritePizza(Pizza pizza) {
        favoritePizzas.remove(pizza);
    }

    public void addLoyaltyPoints(int points) {
        loyaltyPoints += points;
    }

    public boolean redeemLoyaltyPoints(int points) {
        if (loyaltyPoints >= points) {
            loyaltyPoints -= points;
            return true;
        }
        return false;
    }

    public double applyLoyaltyDiscount(double totalAmount, int pointsToRedeem) {
        double discount = 0.0;
        if (redeemLoyaltyPoints(pointsToRedeem)) {
            discount = pointsToRedeem * 1.0; 
            discount = Math.min(discount, totalAmount); 
        }
        return discount;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public void setFavoritePizzas(List<Pizza> favoritePizzas) {
        this.favoritePizzas = favoritePizzas;
    }
}
