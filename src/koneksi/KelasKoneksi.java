/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package form;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author User
 */
public class KelasKoneksi {

    private static Connection konDB = null;

    public static Connection koneksiDB() {  // <-- tambahkan "static"
        try {
            Class.forName("com.mysql.jdbc.Driver"); 
            String url = "jdbc:mysql://localhost:3306/toko_faiz";
            String user = "root";
            String passw = "";
            konDB = DriverManager.getConnection(url, user, passw);
            System.out.println("Koneksi Berhasil");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("G nyambung Mas: " + e.getMessage());
        }
            return konDB;
    }

    public static void main(String[] args) {
        KelasKoneksi.koneksiDB();
    }
}

