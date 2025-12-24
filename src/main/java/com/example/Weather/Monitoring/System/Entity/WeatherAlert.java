package com.example.Weather.Monitoring.System.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class WeatherAlert {

    @Id
    @GeneratedValue
    private Long id;

    private double temperature;
    private double humidity;

    private String message;

    private LocalDateTime alertTime;

	public void setTemperature(double temp) {
		// TODO Auto-generated method stub
		this.temperature = temp;
		
	}

	public void setHumidity(double humidity2) {
		// TODO Auto-generated method stub
		this.humidity = humidity2;
	}

	public void setMessage(String string) {
		// TODO Auto-generated method stub
		this.message = string;
	}

	public void setAlertTime(LocalDateTime now) {
		// TODO Auto-generated method stub
		this.alertTime = now;
		
	}
}
