package SDS;

import java.time.LocalDateTime;

public class FoodItem {

    public String restaurantName;
    public String itemName;
    public int quantity;

    public LocalDateTime start;
    public LocalDateTime end;

    public CampusLocation location;

    public FoodItem(String restaurantName, String itemName, int quantity,
                    LocalDateTime start, LocalDateTime end,
                    CampusLocation location) {

        this.restaurantName = restaurantName;
        this.itemName = itemName;
        this.quantity = quantity;
        this.start = start;
        this.end = end;
        this.location = location;
    }
}
