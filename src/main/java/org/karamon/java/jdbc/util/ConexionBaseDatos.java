package org.karamon.java.jdbc.util;

import java.sql.*;

public class ConexionBaseDatos {
    private static final String URL = "jdbc:mysql://localhost:3306/java_curso?serverTimezone=Europe/Madrid";
    private static final String USER = "root";
    private static final String PASSWD = "Guinea@&_";
    private static Connection connection;

    public static Connection getInstance() throws SQLException {
        if (connection == null) {
            connection = DriverManager.getConnection(URL, USER, PASSWD);
        }
        return connection;
    }
}
