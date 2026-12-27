package login;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class koneksi {
    private static final String URL = "jdbc:mysql://localhost:3306/rumah_sakit";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";

    // ✅ Perbaiki method statis ini
    public static Connection getKoneksi() {
        try {
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (SQLException e) {
            System.err.println("Koneksi gagal: " + e.getMessage());
            return null;
        }
    }

    // Ini opsional kalau kamu masih butuh object non-static
    private Connection con;

    public koneksi() {
        connect();
    }

    void connect() {
        try {
            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Koneksi ke database berhasil!");
        } catch (SQLException e) {
            System.err.println("Koneksi gagal: " + e.getMessage());
        }
    }

    public Connection getConnection() {
        return con;
    }
}
