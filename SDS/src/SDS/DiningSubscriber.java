package SDS;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DiningSubscriber implements ISubscriber {

    public String diner;
    public String itemName;
    public int qty;
    public LocalDateTime start;
    public LocalDateTime end;
    public CampusLocation preferredLocation; // null = any location

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm");

    public DiningSubscriber(String diner, String itemName, int qty,
                            String start, String end, String campus) {

        this.diner = diner;
        this.itemName = itemName;
        this.qty = qty;

        this.start = LocalDateTime.parse(start, FMT);
        this.end = LocalDateTime.parse(end, FMT);

        this.preferredLocation = CampusLocation.fromString(campus);
    }

    @Override
    public boolean matches(FoodItem fi) {

        // item name
        if (!fi.itemName.equalsIgnoreCase(itemName))
            return false;

        // enough quantity
        if (fi.quantity < qty)
            return false;

        // time overlap
        boolean overlap = !(fi.end.isBefore(start) || fi.start.isAfter(end));
        if (!overlap)
            return false;

        // location (null = match all)
        if (preferredLocation == null)
            return true;

        return fi.location == preferredLocation;
    }

    @Override
    public String createNotification(FoodItem fi) {
        return diner + " is notified of " +
                qty + " " + fi.itemName +
                " available at " + fi.restaurantName +
                " in " + fi.location +
                " between " + fi.start.format(FMT) +
                " and " + fi.end.format(FMT) + ".";
    }
}
