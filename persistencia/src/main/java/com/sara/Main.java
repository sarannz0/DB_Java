package com.sara;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import com.sara.connector.ConexionMysql;

public class Main {
    public static void main(String[] args) {
        try (Connection conexion = ConexionMysql.conectar()) {
            int opc = -1;

            do {
                System.out.println("""
                        **** MENU ****
                         1. Insertar
                         2. Consultar
                         3. Eliminar
                         4. Actualizar
                         0. Salir
                        """);

                try (Scanner scanner = new Scanner(System.in)) {
                    System.out.println("Ingresa la opcion del menu");
                    opc = scanner.nextInt();

                    switch (opc) {
                        case 0:
                            System.out.println("Ingrese el la opcion del menu: ");
                            break;
                        case 1:
                            scanner.nextLine();
                            insertar(
                                conexion.prepareStatement("INSERT INTO usuario(nombre) VALUES(?)"), scanner);
                        case 2:
                                scanner.nextLine();
                        case 3:

                        case 4:
                        default:
                    }
                }

            } while (opc != 0);
        } catch (Exception e) {
            System.out.println("ERROR esta mal");
            e.printStackTrace();
        }
    }

    private static void insertar(PreparedStatement stmt, Scanner scanner) throws SQLException {
        System.out.println("Ingrese el nombre del usuario: ");
        var nombre = scanner.nextLine();
        stmt.setString(1, nombre);
        var filas = stmt.executeUpdate();
        if (filas > 0) {
            System.out.println("EXITOSOOOO");
        }
    }

    private void consultar(PreparedStatement stmt) {
        System.out.println("Ingrese el nombre del usuario: ");

    }

    private void actualizar(PreparedStatement stmt) {
        String query = "INSERT INTO usuario(nombre) VALUES(?)";

    }

    private void eliminar(PreparedStatement stmt) {
        String query = "INSERT INTO usuario(nombre) VALUES(?)";

    }
}