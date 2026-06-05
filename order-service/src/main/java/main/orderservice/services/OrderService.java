package main.orderservice.services;

import lombok.extern.slf4j.Slf4j;
import main.orderservice.configs.JsonUtil;
import main.orderservice.models.Order;
import main.orderservice.models.OrderEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@Slf4j
public class OrderService {
    List<Order> data = new ArrayList<>();

    @Autowired
    private RedisTemplate<String,String> redisTemplate;

    public Order placeOrder(Order order){
        order.setId(UUID.randomUUID());
        order.setStatus("CONFIRMED");
        order.setCreatedAt(Instant.now());

        data.add(order);

        OrderEvent event = new OrderEvent();
        event.setEventId(UUID.randomUUID());
        event.setEventType("ORDER_PLACED");
        event.setOrder(order);
        event.setTimestamp(order.getCreatedAt().toEpochMilli());

        String jsonMessage = JsonUtil.serialize(event);
        Long subscriberCount = redisTemplate.convertAndSend("order:placed",jsonMessage);

        if(subscriberCount == 0){
            log.warn("No one was listening!!!!");
        }

        return  order;
    }

    public List<Order> getAllOrders() {
        return data;
    }
}
