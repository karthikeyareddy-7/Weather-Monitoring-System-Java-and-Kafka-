package com.example.Weather.Monitoring.System.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class WeatherData {

    @Id
    @GeneratedValue
    private Long id;

    private double temperature;
    private double humidity;

    private LocalDateTime timestamp;

	public void setTemperature(double temperature2) {
		// TODO Auto-generated method stub
		this.temperature = temperature2;
		
	}

	public void setHumidity(double humidity2) {
		// TODO Auto-generated method stub
		this.humidity = humidity2;
		
	}

	public void setTimestamp(LocalDateTime now) {
		// TODO Auto-generated method stub
		this.timestamp = now;
		
	}
}
