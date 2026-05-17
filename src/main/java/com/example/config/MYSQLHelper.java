package com.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MYSQLHelper {
        static
    {
        try {
            Class<?> x=Class.forName("com.mysql.cj.jdbc.Driver");
            IO.println("driver loaded "+x.getName());
        } catch (ClassNotFoundException e) {
            IO.println("Driver loading not done: " + e.getMessage());
        }
    }
    public static Connection makeCon() throws SQLException {

        return DriverManager.getConnection("jdbc:mysql://localhost:3306/binit","root","root");


    }
}
