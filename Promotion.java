import java.time.LocalDate;

public class Promotion {
    private String code;
    private String description;
    private double discountPercentage;
    private LocalDate startDate;
    private LocalDate endDate;

    public Promotion(String code, String description, double discountPercentage, LocalDate startDate, LocalDate endDate) {
        this.code = code;
        this.description = description;
        this.discountPercentage = discountPercentage;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public boolean isActive(LocalDate date) {
        return (date.isEqual(startDate) || date.isAfter(startDate)) &&
               (date.isEqual(endDate) || date.isBefore(endDate));
    }

    public double applyDiscount(double totalAmount) {
        return totalAmount - (totalAmount * (discountPercentage / 100));
    }

    public String getCode() { return code; }
    public String getDescription() { return description; }
    public double getDiscountPercentage() { return discountPercentage; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }

    public void setCode(String code) {
        this.code = code;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDiscountPercentage(double discountPercentage) {
        this.discountPercentage = discountPercentage;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
