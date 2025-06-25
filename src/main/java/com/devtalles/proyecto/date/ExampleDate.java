package com.devtalles.proyecto.date;

import java.util.Date;

public class ExampleDate {
    public static void main(String[] args) {
        Date date = new Date();
        System.out.println("⏱ Fecha original: " + date);

        date.setTime(-84_000_000);
        System.out.println("Fecha modificada " + date);
    }
}