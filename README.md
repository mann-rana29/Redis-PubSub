# Redis Pub/Sub Notification System

An event-driven microservices notification architecture built using **Spring Boot**, **Redis Pub/Sub**, and **Docker Compose**. The system models an e-commerce backend workflow where a primary service handles user order placement and asynchronously broadcasts events to independent downstream consumers (Email, Inventory, and Analytics Services) without direct coupling.

## System Architecture

The architecture decouples order processing from downstream side-effects. When a client pushes a transaction to the `order-service`, the platform records the intent, converts the state into a self-contained event payload, and broadcasts it over a non-blocking message highway handled by Redis.


```mermaid
graph TD
    Client[HTTP Client] -->|POST /api/orders| OrderService[order-service <br> Publisher]
    OrderService -->|redisTemplate.convertAndSend| Redis[Redis Server <br> Channel: order:placed]
    
    Redis -->|Broadcast| Email[EmailListener <br> Channel Subscription]
    Redis -->|Broadcast| Inventory[InventoryListener <br> Channel Subscription]
    Redis -->|Broadcast| Analytics[AnalyticsListener <br> Pattern Subscription]
    
    Email -->|Simulated SMTP Latency| EmailLog[Log Confirmation]
    Inventory -->|Loop Items| InvLog[Log Stock Reduction]
    Analytics -->|Atomic Counter Updates| RedisData[Redis Template Read/Write]

    style Redis fill:#dc3545,stroke:#333,stroke-width:2px,color:#fff
    style OrderService fill:#0d6efd,stroke:#333,stroke-width:2px,color:#fff

```


### Key Technical Patterns Implemented:
* **Decoupled Messaging:** The publishing cluster is unaware of subscriber life cycles or operational state. Adding or removing handlers requires zero upstream changes.
* **Connection Lifecycle Management:** Avoids thread deadlocks by leveraging Lettuce to automatically separate continuous subscription listening pipes from dedicated read/write data template interaction loops.
* **Low-Level Native Tracking:** The analytics engine directly implements Spring's core `MessageListener` interface to bypass standard reflective constraints and cleanly access low-level raw byte metadata channels.

---

## Technical Stack
* **Framework:** Spring Boot 3.x / 4.x (Java 21)
* **Messaging Layer:** Redis 7.2 (Pub/Sub)
* **Driver:** Lettuce (Multiplexed Asynchronous Connections)
* **Containerization:** Docker & Docker Compose
* **Build Optimization:** Multi-Stage Docker Builds

