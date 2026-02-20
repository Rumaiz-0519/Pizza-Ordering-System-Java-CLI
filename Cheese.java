public enum Cheese {
    MOZZARELLA(0.0), 
    CHEDDAR(300.0),  
    SWISS(450.0);    

    private double price;

    Cheese(double price) {
        this.price = price;
    }

    public double getPrice() { return price; }

    public void setPrice(double price) {
        this.price = price;
    }
}
