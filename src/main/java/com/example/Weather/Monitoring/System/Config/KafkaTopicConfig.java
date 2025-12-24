package com.example.Weather.Monitoring.System.Config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic weatherDataTopic() {
        return new NewTopic("weather-data", 1, (short) 1); // 1 partition, 1 replica
    }
}
