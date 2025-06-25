package com.devtalles.proyecto.calendar;

import java.util.Calendar;

public class ExampleCalendar02 {
    public static void main(String[] args) {
        Calendar cal = Calendar.getInstance();
        cal.set(2025, 0, 30);
        System.out.println(cal.getTime());
    }
}
