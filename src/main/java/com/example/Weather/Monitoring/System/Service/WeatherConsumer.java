package com.example.Weather.Monitoring.System.Service;

import java.time.LocalDateTime;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.Weather.Monitoring.System.Entity.WeatherData;
import com.example.Weather.Monitoring.System.Objects.WeatherDTO;
import com.example.Weather.Monitoring.System.Repository.WeatherRepository;

@Service
public class WeatherConsumer {

    private final WeatherRepository weatherRepo;
    private final AlertService alertService;

    public WeatherConsumer(WeatherRepository weatherRepo,
                           AlertService alertService) {
        this.weatherRepo = weatherRepo;
        this.alertService = alertService;
    }

    @KafkaListener(topics = "weather-data")
    public void consume(WeatherDTO dto) {

        // 1️⃣ Save weather data
        WeatherData data = new WeatherData();
        data.setTemperature(dto.getTemperature());
        data.setHumidity(dto.getHumidity());
        data.setTimestamp(LocalDateTime.now());
        weatherRepo.save(data);

        // 2️⃣ Alert condition (same as your script)
        if (dto.getTemperature() > 30.0 ||
            dto.getHumidity() < 20.0) {

            alertService.triggerAlert(
                dto.getTemperature(),
                dto.getHumidity()
            );
        }
    }
}
