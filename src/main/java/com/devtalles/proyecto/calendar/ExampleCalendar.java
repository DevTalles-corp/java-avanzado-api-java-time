package com.devtalles.proyecto.calendar;

import java.util.Calendar;
import java.util.Date;

public class ExampleCalendar {
    public static void main(String[] args) {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.YEAR, 2025);
        cal.set(Calendar.MONTH, Calendar.JANUARY); // 0
        cal.set(Calendar.DAY_OF_MONTH, 15);

        Date date = cal.getTime();
        System.out.println(date);

        cal.set(Calendar.DAY_OF_MONTH, 5);
        date = cal.getTime();

        System.out.println(date);
    }
}
