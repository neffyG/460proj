package SDS;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Broker {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm");

    private List<DiningSubscriber> subscribers = new ArrayList<>();
    private List<String> notifications = new ArrayList<>();

    public void publish(String restaurantName, String itemName,
                        int qty, String start, String end, String campus) {

        FoodItem fi = new FoodItem(
                restaurantName,
                itemName,
                qty,
                LocalDateTime.parse(start, FORMATTER),
                LocalDateTime.parse(end, FORMATTER),
                CampusLocation.fromString(campus)
        );

        handlePublish(fi);
    }

    public void subscribe(String diner, String itemName,
                          int qty, String start, String end, String campus) {

        DiningSubscriber d = new DiningSubscriber(
                diner,
                itemName,
                qty,
                start,
                end,
                campus
        );

        subscribers.add(d);
    }

    public void handlePublish(FoodItem fi) {
        for (DiningSubscriber d : subscribers) {
            if (d.matches(fi)) {
                notifications.add(d.createNotification(fi));
            }
        }
    }

    public List<String> getNotifications() {
        return notifications;
    }

    public void reset() {
        subscribers.clear();
        notifications.clear();
    }
}
