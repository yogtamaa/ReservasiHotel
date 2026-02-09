/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Connection;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author ASUS
 */
public class Koneksi {
        private static Connection conn;

    public static Connection getConnection() {
        try {
            if (conn == null) {
                String url = "jdbc:mysql://localhost:3306/reservasi_hotel";
                String user = "root";
                String pass = ""; 
                conn = DriverManager.getConnection(url, user, pass);
                System.out.println("konek");
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("ga konek");
        }
        return conn;
    }
    
    public static void main(String[] args) {
        getConnection();
    }
}
