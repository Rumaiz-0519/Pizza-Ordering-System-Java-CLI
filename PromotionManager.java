import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PromotionManager {
    private List<Promotion> promotions;

    public PromotionManager() {
        promotions = new ArrayList<>();
        loadSeasonalPromotions();
    }

    private void loadSeasonalPromotions() {
        Promotion summerSpecial = new Promotion(
            "SUMMER21",
            "Summer Special: 15% off on all orders",
            15.0,
            LocalDate.of(LocalDate.now().getYear(), 6, 1),  
            LocalDate.of(LocalDate.now().getYear(), 8, 31)  
        );

        Promotion winterSpecial = new Promotion(
            "WINTER21",
            "Winter Special: 20% off on orders above LKR 6000",
            20.0,
            LocalDate.of(LocalDate.now().getYear(), 12, 1), 
            LocalDate.of(LocalDate.now().getYear() + 1, 2, 28)  
        );

        Promotion newWinterSpecial = new Promotion(
            "W21",
            "Winter Special: 20% off on your orders",
            20.0,
            LocalDate.of(2024, 12, 1), 
            LocalDate.of(2025, 2, 28)   
        );

        promotions.add(summerSpecial);
        promotions.add(winterSpecial);
        promotions.add(newWinterSpecial); 
    }


    public Promotion getActivePromotion(String code) {
        LocalDate today = LocalDate.now();
        for (Promotion promo : promotions) {
            if (promo.getCode().equalsIgnoreCase(code) && promo.isActive(today)) {
                return promo;
            }
        }
        return null;
    }

    public List<Promotion> getAllActivePromotions() {
        List<Promotion> activePromos = new ArrayList<>();
        LocalDate today = LocalDate.now();
        for (Promotion promo : promotions) {
            if (promo.isActive(today)) {
                activePromos.add(promo);
            }
        }
        return activePromos;
    }

    public List<Promotion> getPromotions() {
        return promotions;
    }

    public void setPromotions(List<Promotion> promotions) {
        this.promotions = promotions;
    }
}
