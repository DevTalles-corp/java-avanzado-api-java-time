package com.devtalles.proyecto.localDate;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.Locale;

public class LocalDateSpanish {
    public static void main(String[] args) {
        LocalDate date = LocalDate.now();

        Month month = date.getMonth();

        System.out.println("Número del mes: " + month.getValue());

        Locale locale = new Locale.Builder().setLanguage("es").setRegion("ES").build();

        System.out.println("Mes en español: " + month.getDisplayName(TextStyle.FULL, locale));

        DayOfWeek dayOfWeek = date.getDayOfWeek();

        System.out.println("Número del día de la semana: " + dayOfWeek.getValue());

        System.out.println("Día de la semana en español: " + dayOfWeek.getDisplayName(TextStyle.NARROW, locale));

        System.out.println(dayOfWeek);

        System.out.println(month);
    }
}
