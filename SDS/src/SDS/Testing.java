package SDS;

import java.util.ArrayList;
import java.util.List;

public class Testing {

    private Broker broker = new Broker();

    public void processInput(String input) {
        String[] parts = input.split(",\\s*");

        String type = parts[0].toLowerCase();

        if (type.equals("publish")) {
            broker.publish(
                    parts[1], // restaurant name
                    parts[2], // item
                    Integer.parseInt(parts[3]),
                    parts[4],
                    parts[5],
                    parts[6]
            );
        }

        else if (type.equals("subscribe")) {
            broker.subscribe(
                    parts[1],  // diner name
                    parts[2],  // item
                    Integer.parseInt(parts[3]),
                    parts[4],
                    parts[5],
                    parts[6]
            );
        }
    }

    public List<String> getAggregatedOutput() {
        return broker.getNotifications();
    }

    public void reset() {
        broker.reset();
    }
}
