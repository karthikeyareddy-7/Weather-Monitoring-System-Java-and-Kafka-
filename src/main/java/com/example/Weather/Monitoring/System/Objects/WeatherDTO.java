package com.example.Weather.Monitoring.System.Objects;

public class WeatherDTO {

    private double temperature;
    private double humidity;
    
	public WeatherDTO(double temperature, double humidity) {
		super();
		this.temperature = temperature;
		this.humidity = humidity;
	}
	public double getTemperature() {
		return temperature;
	}
	public void setTemperature(double temperature) {
		this.temperature = temperature;
	}
	public double getHumidity() {
		return humidity;
	}
	public void setHumidity(double humidity) {
		this.humidity = humidity;
	}

    // constructors, getters, setters
}
