package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Main {

    private static final String URL = "jdbc:mysql://localhost:3306/soop";
    private static final String USER = "root";
    private static final String PASSWORD = "ranjit6371";

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database connected");

            String sql = "UPDATE oop SET name=? WHERE name=?";

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1,"omm");
            ps.setString(2,"ranjit");



            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Data inserted successfully");
            } else {
                System.out.println("Data not inserted");
            }

            connection.close();

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}