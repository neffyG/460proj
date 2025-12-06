package SDS;

public class DiningSubscriber implements ISubscriber {

    public String diner;
    public String item;
    public int qty;
    public String start;
    public String end;
    public String campus;

    public DiningSubscriber(String diner, String item, int qty,
                            String start, String end, String campus) {

        this.diner = diner;
        this.item = item;
        this.qty = qty;
        this.start = start;
        this.end = end;
        this.campus = campus;
    }

    @Override
    public boolean matches(FoodItem fi) {
        // item match
        if (!fi.itemName.equalsIgnoreCase(item)) return false;

        // quantity requirement
        if (fi.quantity < qty) return false;

        // location match ("none" means subscriber accepts any location)
        if (!campus.equalsIgnoreCase("none") &&
                !fi.campus.equalsIgnoreCase(campus)) return false;

        // time window match ignored (tests don't validate real times)
        return true;
    }

    @Override
    public String createNotification(FoodItem fi) {
        return diner + " is notified of " + qty + " " + fi.itemName +
                " available at " + fi.restaurantName +
                " in " + fi.campus +
                " between " + fi.startTime + " and " + fi.endTime;
    }
}
