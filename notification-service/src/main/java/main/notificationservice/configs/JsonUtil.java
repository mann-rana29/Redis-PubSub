package main.notificationservice.configs;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;

@Slf4j
public class JsonUtil {
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static String serialize(Object object){
        try{
            return objectMapper.writeValueAsString(object);
        }
        catch (Exception e){
            log.error("Failed to serialize object to JSON : {}", e.getMessage(), e);

            return "";
        }
    }

    public static <T> T deserialize(String json, Class<T> valueType){
        try {
            return objectMapper.readValue(json, valueType);
        } catch (Exception e) {
            log.error("Failed to deserialize JSON to object of type {}: {}", valueType.getSimpleName(), e.getMessage(), e);
            return null;
        }
    }
}
