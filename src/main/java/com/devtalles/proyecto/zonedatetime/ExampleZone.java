package com.devtalles.proyecto.zonedatetime;

import java.time.ZoneId;
import java.time.ZonedDateTime;

public class ExampleZone {
    public static void main(String[] args) {
//        ZoneId.getAvailableZoneIds().stream()
//                .sorted()
//                .forEach(System.out::println);

        //https://en.wikipedia.org/wiki/List_of_tz_database_time_zones
//        ZoneId.getAvailableZoneIds()
//                .stream()
//                .filter( id -> id.toLowerCase().contains("argentina"))
//                .sorted()
//                .forEach(System.out::println);

//        ZoneId buenosAires = ZoneId.of("America/Argentina/Buenos_Aires");
//
//        ZonedDateTime nowBsAs = ZonedDateTime.now(buenosAires);
//
//        System.out.println(nowBsAs);
//
//        ZonedDateTime madrid = ZonedDateTime.now(ZoneId.of("Europe/Madrid"));
//        System.out.println(madrid);

        ZoneId buenosAires = ZoneId.of("America/Argentina/Buenos_Aires");

        ZonedDateTime nowBsAs =
                ZonedDateTime.of( 2025, 6, 23, 15, 30, 0, 0, buenosAires);


        ZonedDateTime madrid = nowBsAs.withZoneSameInstant(ZoneId.of("Europe/Madrid"));

        System.out.println(nowBsAs);
        System.out.println(madrid);


    }
}
