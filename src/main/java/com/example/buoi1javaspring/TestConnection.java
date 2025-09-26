package com.example.buoi1javaspring;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestConnection {

    public static void main(String[] args) {
        String url = "jdbc:sqlserver://localhost:1433;databaseName=NhanVienDB;encrypt=true;trustServerCertificate=true";
        String username = "sa";
        String password = "Test@1234"; // đổi lại mật khẩu thật của bạn

        try {
            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("✅ Connected successfully!");
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
