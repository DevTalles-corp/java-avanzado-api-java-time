package com.devtalles.proyecto.localDate;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class ExampleLocalTime {
    public static void main(String[] args) {
        LocalTime now = LocalTime.now();

        System.out.println("Hora: " + now.getHour());
        System.out.println("Minutos: " + now.getMinute());
        System.out.println("Seg: " + now.getSecond());

        LocalTime coffeeBreak = LocalTime.of(16, 30);

        System.out.println(coffeeBreak);

        System.out.println("Suma: " + coffeeBreak.plus(1, ChronoUnit.MINUTES));

        System.out.println("Suma: " + coffeeBreak.plusMinutes(5));
        System.out.println("Restar: " + coffeeBreak.minusMinutes(5));

        System.out.println(LocalTime.of(7, 40).isBefore(LocalTime.parse("06:30")));

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("hh:mm:ss a");

        String time = coffeeBreak.format(dateTimeFormatter);

        System.out.println(time);

        LocalTime max = LocalTime.MAX;
        LocalTime min = LocalTime.MIN;
        LocalTime midnight = LocalTime.MIDNIGHT;

        System.out.println(max);
        System.out.println(min);
        System.out.println(midnight);









    }
}
