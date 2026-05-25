package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
   
	private static final String URL = "jdbc:mysql://localhost:3306/2ebal_almacen";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection getConnection() throws SQLException {
        Connection con = null;
        try {
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Conexion con base de datos: OK");
        } catch (SQLException e) {
            System.err.println("Conexion con base de datos: ERROR\n" + e.getMessage());
        }
        return con;
    }
}

