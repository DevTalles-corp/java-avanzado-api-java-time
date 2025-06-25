package com.devtalles.proyecto.localDate;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ExampleLocalDate03 {
    public static void main(String[] args) {
        LocalDate date = LocalDate.of(2025, 6, 10);
        System.out.println("Día: " + date.getDayOfWeek());
        System.out.println("Mes: " + date.getMonth());
        System.out.println("Año: " + date.getYear());
        System.out.println("Día del año: " + date.getDayOfYear());
        System.out.println("Era: " + date.getEra());

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        LocalDate antigua = LocalDate.of(-44, 3, 15); // muerte de Julio César
        System.out.println("Era antigua: " + antigua.getEra()); // BCE

        String formattedDate = date.format(formatter);

        System.out.println(formattedDate);


//        String dateText = "06/05/2025";
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//
//        LocalDate parsedDate = LocalDate.parse(dateText, formatter);
//
//        System.out.println(parsedDate);

//        try {
//            String dateText = "lunes 30 mayo 2025";
//            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE dd MMMM yyyy");
//
//            LocalDate parsedDate = LocalDate.parse(dateText, formatter);
//
//            System.out.println(parsedDate.format(formatter));
//        } catch (DateTimeParseException e) {
//            System.out.println("Error formato: " + e.getMessage());
//        }
    }
}
