package com.example.Weather.Monitoring.System.Service;

import java.time.LocalDateTime;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.example.Weather.Monitoring.System.Entity.WeatherAlert;
import com.example.Weather.Monitoring.System.Repository.AlertRepository;

@Service
public class AlertService {

    private final JavaMailSender mailSender;
    private final AlertRepository alertRepo;

    public AlertService(JavaMailSender mailSender,
                        AlertRepository alertRepo) {
        this.mailSender = mailSender;
        this.alertRepo = alertRepo;
    }

    public void triggerAlert(double temp, double humidity) {

        // Save alert in H2
        WeatherAlert alert = new WeatherAlert();
        alert.setTemperature(temp);
        alert.setHumidity(humidity);
        alert.setMessage("Extreme weather alert!");
        alert.setAlertTime(LocalDateTime.now());
        alertRepo.save(alert);

        // Send Email
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo("kreddyvelagala_it221233@mgit.ac.in");
        mail.setSubject("Weather Alert!");
        mail.setText(
            "Extreme weather alert!\n\n" +
            "Temperature: " + temp + " °C\n" +
            "Humidity: " + humidity + " %"
        );

        mailSender.send(mail);
    }
}
