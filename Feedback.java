public class Feedback {
    private int orderId;
    private int rating;
    private String comments;

    public Feedback(int orderId, int rating, String comments) {
        this.orderId = orderId;
        this.rating = rating;
        this.comments = comments;
    }
    public int getOrderId() { return orderId; }
    public int getRating() { return rating; }
    public String getComments() { return comments; }

    public void setOrderId(int orderId) { this.orderId = orderId; }
    public void setRating(int rating) { this.rating = rating; }
    public void setComments(String comments) { this.comments = comments; }
}
