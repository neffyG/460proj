package SDS;

import java.time.LocalDateTime;

public class Restaurant implements IPublisher {

    public String name;
    public CampusLocation location;
    public Broker broker;

    public Restaurant(String n, CampusLocation l, Broker b) {
        name = n;
        location = l;
        broker = b;
    }

    // Publish a new food item
    @Override
    public void publish(String item, int q,
                        LocalDateTime start, LocalDateTime end,
                        CampusLocation campus) {

        FoodItem fi = new FoodItem(name, item, q, start, end, campus);
        broker.handlePublish(fi);
    }
}
