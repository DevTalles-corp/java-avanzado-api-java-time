package com.devtalles.proyecto.localDate;

import java.time.LocalDate;

public class ExampleLocalDate {
    public static void main(String[] args) {
        LocalDate date = LocalDate.of(2025, 6, 10);
        System.out.println("Fecha original " + date);

        LocalDate updateDate = date.plusDays(5);
        System.out.println(updateDate);

        System.out.println("Fecha original " + date);
    }
}
