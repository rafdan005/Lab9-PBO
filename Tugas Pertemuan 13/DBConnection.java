package pbo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Optimasi: Menggunakan Singleton Pattern agar koneksi database
 * tidak dibuat berulang kali (lebih efisien).
 */
public class DBConnection {

    // Konstanta koneksi — mudah diubah jika konfigurasi berubah
    private static final String URL  = "jdbc:mysql://localhost/pbo";
    private static final String USER = "root";
    private static final String PASS = "";

    // Singleton: satu instance koneksi untuk seluruh aplikasi
    private static Connection instance = null;

    private DBConnection() {}

    public static Connection getConnection() {
        try {
            if (instance == null || instance.isClosed()) {
                instance = DriverManager.getConnection(URL, USER, PASS);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return instance;
    }
}
