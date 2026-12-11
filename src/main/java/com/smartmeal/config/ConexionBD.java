package com.smartmeal.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase encargada de gestionar la conexion JDBC con la base de datos MySQL
 * del proyecto formativo Smart Meal.
 *
 * @author Pedro Pablo Rivas Arboleda
 * @version 1.0
 */
public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/smart_meal?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private ConexionBD() {
        // Constructor privado para evitar instanciacion innecesaria
    }

    /**
     * Establece y retorna una conexion activa con MySQL.
     *
     * @return Objeto {@link Connection} listo para ejecutar sentencias SQL.
     * @throws SQLException Si ocurre un error de red, credenciales o driver.
     */
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
