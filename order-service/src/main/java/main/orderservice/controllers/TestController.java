package main.orderservice.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/test")
public class TestController {

    @Autowired
    RedisTemplate<String,String> redisTemplate;

    @GetMapping("/publish")
    public ResponseEntity<Map<String,Object>> publishEvent(){
        String channel = "test:channel";
        String message = "Hello from redis";

        Long subscriberCount = redisTemplate.convertAndSend(channel,message);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Message published successfully");
        response.put("channel", channel);
        response.put("payload", message);
        response.put("subscriberCount", subscriberCount != null ? subscriberCount : 0);

        return ResponseEntity.ok(response);
    }

}
