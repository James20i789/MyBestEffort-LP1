/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Test_BD;

import Utils.ConexionSingleton1;
import java.sql.Connection;

/**
 *
 * @author Usuario
 */
public class Test_BD {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Test_BD t = new Test_BD();
        t.testConexion();
    }

    public void testConexion() {
        ConexionSingleton1 conn = new ConexionSingleton1();
        try {
            Connection connection = conn.getConnection();
            if (connection != null && !connection.isClosed()) {
                System.out.println("Conexion Satisfactoria!!!!");
            } else {
                System.out.println(" |ERROR| - CONEXIÓN FALLIDA");
            }
        } catch (Exception e) {
            System.out.println("Error" + e.getMessage());
            e.printStackTrace();

        }
    }

}