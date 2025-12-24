package com.example.Weather.Monitoring.System.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface WeatherRepository
extends JpaRepository<com.example.Weather.Monitoring.System.Entity.WeatherData, Long> {
}
