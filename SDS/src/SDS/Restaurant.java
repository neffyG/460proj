package SDS;

import java.time.LocalDateTime;

public class Restaurant implements IPublisher {

    public String name;
    public CampusLocation location;
    public Broker broker;

    public Restaurant(String name, CampusLocation location, Broker broker) {
        this.name = name;
        this.location = location;
        this.broker = broker;
    }

    @Override
    public void publish(String item, int qty,
                        LocalDateTime start, LocalDateTime end,
                        CampusLocation campus) {

        FoodItem fi = new FoodItem(name, item, qty, start, end, campus);
        broker.handlePublish(fi);
    }
}
