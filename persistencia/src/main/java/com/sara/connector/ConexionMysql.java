package com.sara.connector;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionMysql {
    private static final String URL = "jdbc:mysql://localhost:3307/Persistencia";
    private static final String USER = "root";
    private static final String PASSWORD = "admin";

    public static Connection conectar() {
        Connection connection = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Coneccion exitosaaa");

        } catch (Exception e) {
            System.out.println("Hubo un error al conectar con MYSQL... orunorunorunoruno :(");
            e.printStackTrace();
        }

        return connection;
    }

}
