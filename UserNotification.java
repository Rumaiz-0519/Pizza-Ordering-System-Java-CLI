public class UserNotification implements OrderObserver {
    private String userName;

    public UserNotification(String userName) {
        this.userName = userName;
    }

    @Override
    public void update(String status) {
        System.out.println("User " + userName + " notified of order status: " + status);
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}
