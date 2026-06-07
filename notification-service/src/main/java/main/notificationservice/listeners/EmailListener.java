package main.notificationservice.listeners;

import lombok.extern.slf4j.Slf4j;
import main.notificationservice.configs.JsonUtil;
import main.notificationservice.models.Order;
import main.notificationservice.models.OrderEvent;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class EmailListener {

    public void handleMessage(String message, String channel){
        OrderEvent orderEvent = JsonUtil.deserialize(message, OrderEvent.class);

        if(orderEvent == null){
            log.info("Received a malformed or null message on the channel : " + channel);
            return;
        }

        log.info("Sending confirmation mail to : " + orderEvent.getOrder().getUserEmail() + " for order : " + orderEvent.getOrder().getId() + " of amount : " + orderEvent.getOrder().getAmount());
    }
}
