package main.notificationservice.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderEvent {
    private UUID eventId;
    private String eventType = "ORDER_PLACED";
    private Order order;
    private long timestamp;
}
