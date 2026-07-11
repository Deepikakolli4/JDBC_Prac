package org.example;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBCConnection {
    public Connection getConnection() {
        String url = "jdbc:mysql://localhost:3306/restdb";
        String user = "root";
        String password = "deepika@11";
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            System.out.println(e);
        }
        return con;
    }
}
