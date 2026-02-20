public enum Sauce {
    TOMATO(0.0),   
    BARBECUE(300.0), 
    WHITE(450.0);   

    private double price;

    Sauce(double price) {
        this.price = price;
    }

    public double getPrice() { return price; }

    public void setPrice(double price) {
        this.price = price;
    }
}
