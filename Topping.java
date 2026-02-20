public enum Topping {
    MUSHROOMS(150.0),      
    PEPPERONI(225.0),       
    BACON(300.0),           
    OLIVES(150.0),           
    GREEN_PEPPERS(150.0),    
    ONIONS(150.0);           

    private double price;

    Topping(double price) {
        this.price = price;
    }

    public double getPrice() { return price; }

    public void setPrice(double price) {
        this.price = price;
    }
}
