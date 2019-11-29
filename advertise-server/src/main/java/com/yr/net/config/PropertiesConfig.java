package com.yr.net.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author dengbp
 * @ClassName PropertiesConfig
 * @Description TODO
 * @date 2019/7/1 7:42 PM
 */
@Component
@ConfigurationProperties
@Data
public class PropertiesConfig {

    private Port port;
    private KafkaInfo kafkaInfo;
    private String http_uri;
    private String screen_shot_url;

    @Data
    public static class Port {
        private int device;
        private int webSocket;
        private int http;
    }

    @Data
    public static class KafkaInfo{
        private String servers;
        private String GPSTopic;
    }


}
