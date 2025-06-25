package com.devtalles.proyecto.postgress;

import java.sql.SQLException;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        PersonService service = new PersonService();

        //Person person = new Person("Gabriel", LocalDate.of(1990, 5,5));

        try {
            //service.savePerson(person);

            Person person = service.findPersonById(1);

            System.out.println(person);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
