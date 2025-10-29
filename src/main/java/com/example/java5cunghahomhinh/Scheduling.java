package com.example.java5cunghahomhinh;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Component
public class Scheduling {
    private final Instant startTime = Instant.now();
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    @Scheduled(fixedRate = 5000)
    public void run(){
        Instant now = Instant.now();
        LocalTime localTime = LocalTime.now();
        System.out.println("Giờ hiện tại:" + localTime.format(formatter));

        Duration duration = Duration.between(startTime, now);
        long hours = duration.toHours();
        long minutes = duration.toMinutes();
        long seconds = duration.getSeconds();
        System.out.printf("Ung dung chay duoc %02d, %02d, %02d", hours, minutes, seconds);
    }
}
