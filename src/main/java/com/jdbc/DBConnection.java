package main.java.com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private final static String URL = "jdbc:mysql://localhost:3306/practice_sql?useSSL=false&serverTimezone=UTC";
    private final  static String USER = "root";
    private final static String PASSWORD = "Megh@67A1";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}