package SDS;

import java.time.LocalDateTime;

public interface IPublisher {
    void publish(String item, int q,
                 LocalDateTime start, LocalDateTime end,
                 CampusLocation campus);
}
