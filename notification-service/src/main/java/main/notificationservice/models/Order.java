package main.notificationservice.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    private UUID id;
    private String userId;
    private String userEmail;
    private Double amount;
    private List<String> items;
    private String status;
    private Instant createdAt;
}
