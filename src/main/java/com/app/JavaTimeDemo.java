package com.app;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class JavaTimeDemo {
    public static void main(String[] args) {

       
        LocalDateTime now = LocalDateTime.now();
        System.out.println("1. Current DateTime: " + now);

       
        LocalDate independenceDay = LocalDate.of(1947, 8, 15);
        System.out.println("2. Specific Date: " + independenceDay);

        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss");
        String formattedTime = now.format(formatter);
        System.out.println("3. Formatted: " + formattedTime);

        String dateString = "01-Jan-2025 10:30:00";
        LocalDateTime parsedTime = LocalDateTime.parse(dateString, formatter);
        System.out.println("4. Parsed: " + parsedTime);

       
        ZonedDateTime here = ZonedDateTime.now(ZoneId.systemDefault());
        System.out.println("5. Time here: " + here);

       
        ZonedDateTime newYorkTime = here.withZoneSameInstant(ZoneId.of("America/New_York"));
        System.out.println("6. Time in NY: " + newYorkTime);
    }
}
