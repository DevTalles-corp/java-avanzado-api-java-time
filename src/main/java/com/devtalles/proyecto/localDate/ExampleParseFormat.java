package com.devtalles.proyecto.localDate;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ExampleParseFormat {
    public static void main(String[] args) {
//        LocalDate today = LocalDate.now();
//        LocalTime now = LocalTime.now();
//        LocalDateTime currentDateTime = LocalDateTime.now();
//
//        System.out.println(today);
//        System.out.println(now);
//        System.out.println(currentDateTime);

        try {
            String dateText = "2025/05/06";
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");

            LocalDate parsedDate = LocalDate.parse(dateText, formatter);

            System.out.println(parsedDate);
        } catch (DateTimeParseException e) {
            System.out.println("Error formato: " + e.getMessage());
        }

        try {
            String dateText = "martes 20 may 2025";
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE dd MMM yyyy");

            LocalDate parsedDate = LocalDate.parse(dateText, formatter);

            System.out.println(parsedDate.format(formatter));
        } catch (DateTimeParseException e) {
            System.out.println("Error formato: " + e.getMessage());
        }
    }
}
