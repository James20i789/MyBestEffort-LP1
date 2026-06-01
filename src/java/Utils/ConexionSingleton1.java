/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utils;

/**
 *
 * @author James Rios
 */
import java.sql.*;

public class ConexionSingleton1 {

    // CREADO UNA VARIABLE ESTÁTICA 
    public static Connection connection;

    // MÉTODO getConnection
    public static Connection getConnection() {
        try {
            if (connection == null) {
                Runtime.getRuntime().addShutdownHook(new getClose());
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection("jdbc:mysql://localhost/veterinaria_db", "root", "james");
                System.out.println(" ENTRO A LA BASE DE DATOS ");
            }
            return connection;

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException("CONEXIÓN FALLIDA: ", e);

        }
    }

    // HERENCIA DE SESIÓN TERMINADA DE UNA CLASE
    static class getClose extends Thread {
        @Override
        public void run() {
            try {
                Connection conn = ConexionSingleton1.getConnection();
                conn.close();
            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }

        }

    }
}
