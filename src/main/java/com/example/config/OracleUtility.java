package com.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class OracleUtility {
//    static
//    {
//        try {
//            Class<?> x=Class.forName("oracle.jdbc.OracleDriver");
//            IO.println("driver loaded "+x.getName());
//        } catch (ClassNotFoundException e) {
//            IO.println("Driver loading not done: " + e.getMessage());
//        }
//    }
    public static Connection makeCon() throws SQLException {

        return DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:FREE","c##scott","tiger");


    }
}
