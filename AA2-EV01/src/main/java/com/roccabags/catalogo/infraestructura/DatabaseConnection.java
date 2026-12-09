package com.roccabags.catalogo.infraestructura;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Crea conexiones JDBC usando credenciales definidas en variables de entorno. */
public final class DatabaseConnection {
    private DatabaseConnection() {
    }

    public static Connection obtenerConexion() throws SQLException {
        String url = variableRequerida("JDBC_URL");
        String usuario = variableRequerida("JDBC_USER");
        String contrasena = variableRequerida("JDBC_PASSWORD");
        return DriverManager.getConnection(url, usuario, contrasena);
    }

    private static String variableRequerida(String nombre) {
        String valor = System.getenv(nombre);
        if (valor == null || valor.isBlank()) {
            throw new IllegalStateException(
                    "Falta la variable de entorno " + nombre + ". Revisa el archivo README.md.");
        }
        return valor.trim();
    }
}
