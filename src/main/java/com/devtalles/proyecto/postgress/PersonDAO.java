package com.devtalles.proyecto.postgress;

import lombok.RequiredArgsConstructor;

import java.sql.*;
import java.time.LocalDate;

@RequiredArgsConstructor
public class PersonDAO {

    private final Connection connection;

    public void save(Person person) throws SQLException {
        String sql = "INSERT INTO person (name, birth_date) VALUES (?, ?)";

        try (
                PreparedStatement statement = connection.prepareStatement(sql)
        ){
            statement.setString(1, person.getName());
            statement.setDate(2, Date.valueOf(person.getBirthDate()));
            int rows = statement.executeUpdate();
            showMessage(rows, "La persona fue ingresado correctamente", "");

        }
    }

    public Person findById(int id) throws SQLException {
        String sql = "SELECT * FROM person WHERE id = ?";

        try ( PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String name = rs.getString("name");
                LocalDate birthDate = rs.getDate("birth_date").toLocalDate();

                return new Person(id, name, birthDate);
            } else {
                System.out.println("⚠️ No se encontró persona con ID: " + id);
                return null;
            }
        }
    }

    private void showMessage(int rows, String messageOK, String messageError){
        if(rows>0){
            System.out.println(messageOK);
        }else if(!messageError.isBlank()){
            System.out.println(messageError);
        }
    }
}
