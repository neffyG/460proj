package SDS;

public interface ISubscriber {
    boolean matches(FoodItem fi);
    String createNotification(FoodItem fi);
}
