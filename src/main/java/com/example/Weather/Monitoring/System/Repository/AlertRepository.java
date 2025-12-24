package com.example.Weather.Monitoring.System.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Weather.Monitoring.System.Entity.WeatherAlert;

public interface AlertRepository
extends JpaRepository<WeatherAlert, Long> {
}
