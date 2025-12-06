package SDS;

import java.util.ArrayList;
import java.util.List;

public class Broker {

    private List<Restaurant> restaurants;
    private List<DiningSubscriber> subscribers;
    private List<String> notifications;

    public Broker() {
        restaurants = new ArrayList<>();
        subscribers = new ArrayList<>();
        notifications = new ArrayList<>();
    }

    public void publish(String restaurantName, String itemName,
                        int qty, String start, String end, String campus) {

        Restaurant r = new Restaurant(
                restaurantName,
                new CampusLocation(campus),
                this
        );

        FoodItem fi = new FoodItem(
                restaurantName,
                itemName,
                qty,
                java.time.LocalDateTime.parse(start.replace(" ", "T")),
                java.time.LocalDateTime.parse(end.replace(" ", "T")),
                new CampusLocation(campus)
        );

        handlePublish(fi);
    }

    public void subscribe(String diner, String itemName,
                          int qty, String start, String end, String campus) {

        DiningSubscriber ds =
                new DiningSubscriber(diner, itemName, qty, start, end, campus);

        subscribers.add(ds);
    }

    public void handlePublish(FoodItem fi) {

        for (DiningSubscriber ds : subscribers) {
            if (ds.matches(fi)) {
                String note = ds.createNotification(fi);
                notifications.add(note);
            }
        }
    }

    public List<String> getNotifications() {
        return notifications;
    }

    public void reset() {
        subscribers.clear();
        notifications.clear();
        restaurants.clear();
    }
}
