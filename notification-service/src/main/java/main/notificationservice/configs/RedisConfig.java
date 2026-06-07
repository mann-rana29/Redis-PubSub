package main.notificationservice.configs;

import main.notificationservice.listeners.AnalyticsListener;
import main.notificationservice.listeners.EmailListener;
import main.notificationservice.listeners.InventoryListener;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.listener.ChannelTopic;
import org.springframework.data.redis.listener.PatternTopic;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;
import org.springframework.data.redis.listener.adapter.MessageListenerAdapter;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class RedisConfig {
    @Value("${spring.data.redis.host:localhost}")
    private String redisHost;

    @Value("${spring.data.redis.port:6379}")
    private int redisPort;

    @Bean
    public RedisConnectionFactory redisConnectionFactory(){
        RedisStandaloneConfiguration config = new RedisStandaloneConfiguration(redisHost, redisPort);
        return new LettuceConnectionFactory(config);
    }

    @Bean
    public RedisTemplate<String,String> redisTemplate(RedisConnectionFactory redisConnectionFactory){
        RedisTemplate<String,String> template = new RedisTemplate<>();

        template.setConnectionFactory(redisConnectionFactory);
        template.setKeySerializer(new StringRedisSerializer());
        template.setValueSerializer(new StringRedisSerializer());

        return template;
    }

    @Bean
    public MessageListenerAdapter emailListenerAdapter(EmailListener emailListener){
        return new MessageListenerAdapter(emailListener,"handleMessage");
    }

    @Bean
    public MessageListenerAdapter analyticsListenerAdapter(AnalyticsListener analyticsListener) {
        return new MessageListenerAdapter(analyticsListener, "handleMessage");
    }

    @Bean
    public MessageListenerAdapter inventoryListenerAdapter(InventoryListener inventoryListener){
        return new MessageListenerAdapter(inventoryListener,"handleMessage");
    }

    @Bean
    public RedisMessageListenerContainer redisMessageListenerContainer(
            RedisConnectionFactory redisConnectionFactory,
            MessageListenerAdapter emailListenerAdapter,
            MessageListenerAdapter analyticsListenerAdapter,
            MessageListenerAdapter inventoryListenerAdapter
    ){
        RedisMessageListenerContainer container = new RedisMessageListenerContainer();
        container.setConnectionFactory(redisConnectionFactory);

        container.addMessageListener(emailListenerAdapter,new ChannelTopic("order:placed"));
        container.addMessageListener(analyticsListenerAdapter, new PatternTopic("order:*"));
        container.addMessageListener(inventoryListenerAdapter,new ChannelTopic("order:placed"));
        return container;
    }
}
