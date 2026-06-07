package main.notificationservice.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class NotificationController {

    @Autowired
    private RedisTemplate<String,String> redisTemplate;

    @GetMapping("/analytics")
    public ResponseEntity<Map<String,String>> getAnalytics(){
        String totalOrders = redisTemplate.opsForValue().get("analytics:orders:total");
        String totalRevenue = redisTemplate.opsForValue().get("analytics:revenue:total");

        totalOrders = totalOrders == null ? "0" : totalOrders;
        totalRevenue = totalRevenue == null? "0" : totalRevenue;

        return ResponseEntity.ok(Map.of("Total Orders",totalOrders, "Total Revenue", totalRevenue));
    }
}
