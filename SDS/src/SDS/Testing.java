package SDS;

public class Testing {

    private Broker broker = new Broker();

    public void processInput(String input) {
        String[] parts = input.split("\\s*,\\s*");
        String type = parts[0].toLowerCase();

        if (type.equals("publish")) {
            broker.publish(parts[1], parts[2],
                    Integer.parseInt(parts[3]),
                    parts[4], parts[5], parts[6]);
        }
        else if (type.equals("subscribe")) {
            if (parts.length == 6) {
                broker.subscribe(parts[1], parts[2],
                        Integer.parseInt(parts[3]),
                        parts[4], parts[5], "none");
            } else {
                broker.subscribe(parts[1], parts[2],
                        Integer.parseInt(parts[3]),
                        parts[4], parts[5], parts[6]);
            }
        }
    }

    public java.util.List<String> getAggregatedOutput() {
        return broker.getNotifications();
    }

    public void reset() {
        broker.reset();
    }
}
