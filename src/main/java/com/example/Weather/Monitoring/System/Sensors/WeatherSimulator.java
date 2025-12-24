package com.example.Weather.Monitoring.System.Sensors;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.Weather.Monitoring.System.Objects.WeatherDTO;

@Component
@EnableScheduling
public class WeatherSimulator {

    private final KafkaTemplate<String, WeatherDTO> kafka;

    public WeatherSimulator(KafkaTemplate<String, WeatherDTO> kafka) {
        this.kafka = kafka;
    }

    @Scheduled(fixedRate = 120000)
    public void simulate() {

        double temp = 20 + Math.random() * 20;
        double humidity = 10 + Math.random() * 50;

        WeatherDTO dto = new WeatherDTO(temp, humidity);

        kafka.send("weather-data", dto);
    }
}
