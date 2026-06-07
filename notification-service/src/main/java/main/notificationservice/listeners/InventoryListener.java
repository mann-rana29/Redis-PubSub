package main.notificationservice.listeners;

import lombok.extern.slf4j.Slf4j;
import main.notificationservice.configs.JsonUtil;
import main.notificationservice.models.OrderEvent;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
public class InventoryListener {

    public void handleMessage(String message, String channel){
        OrderEvent event = JsonUtil.deserialize(message,OrderEvent.class);

        if(event == null){
            log.info("Received a malformed message on channel : " + channel);
            return;
        }
        log.info("Inventory listening successfully on channel : " + channel);

        for(String product : event.getOrder().getItems()){
            log.info("Reducing stock for : " + product);
        }
    }
}
