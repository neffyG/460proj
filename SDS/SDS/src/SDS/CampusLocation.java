package SDS;

import java.time.LocalDateTime;

public class DiningSubscriber implements ISubscriber {

    public String diner;
    public String itemName;
    public int qty;
    public LocalDateTime start;
    public LocalDateTime end;
    public CampusLocation campus;

    public DiningSubscriber(String diner, String itemName, int qty,
                            String start, String end, String campus) {

        this.diner = diner;
        this.itemName = itemName;
        this.qty = qty;

        this.start = LocalDateTime.parse(start.replace(" ", "T"));
        this.end = LocalDateTime.parse(end.replace(" ", "T"));
        this.campus = new CampusLocation(campus);
    }

    @Override
    public boolean matches(FoodItem fi) {

        if (!fi.itemName.equalsIgnoreCase(itemName))
            return false;

        if (fi.quantity < qty)
            return false;

        boolean timeOverlap =
                !(fi.end.isBefore(start) || fi.start.isAfter(end));

        if (!timeOverlap)
            return false;

        if (campus.campus.equalsIgnoreCase("none"))
            return true;

        return campus.campus.equalsIgnoreCase(fi.location.campus);
    }

    @Override
    public String createNotification(FoodItem fi) {
        return diner + " is notified of " +
                qty + " " + fi.itemName +
                " available at " + fi.restaurantName +
                " in " + fi.location.campus +
                " between " + fi.start + " and " + fi.end;
    }
}
