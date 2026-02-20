public enum Crust {
    THIN(0.0),    
    THICK(300.0),   
    STUFFED(600.0); 

    private double price;

    Crust(double price) {
        this.price = price;
    }

    public double getPrice() { return price; }

    public void setPrice(double price) {
        this.price = price;
    }
}
