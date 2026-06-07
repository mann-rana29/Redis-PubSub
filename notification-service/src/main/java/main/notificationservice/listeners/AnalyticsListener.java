package main.notificationservice.listeners;

import lombok.extern.slf4j.Slf4j;
import main.notificationservice.configs.JsonUtil;
import main.notificationservice.models.OrderEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class AnalyticsListener {

    @Autowired
    private RedisTemplate<String,String> redisTemplate;

    public void handleMessage(String message, String channel){
        OrderEvent event = JsonUtil.deserialize(message, OrderEvent.class);

        if(event == null){
            log.info("Received a malformed or null message on the channel : " + channel);
            return;
        }

        log.info("Analytics received a event on channel : " + channel);

        if("ORDER_PLACED".equals(event.getEventType())){
            redisTemplate.opsForValue().increment("analytics:orders:total");

            long amount = Math.round(event.getOrder().getAmount()*100);

            redisTemplate.opsForValue().increment("analytics:revenue:total", amount);

            log.info("Tracker metrics for Order ID : " + event.getOrder().getId() + " Revenue incremented by : " + amount);
        }
    }

}
