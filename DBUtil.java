package mrunal.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/testdb?serverTimezone=UTC";
    private static final String USER = "root";       // change if using 'student'
    private static final String PASS = "Mrunal@1234*";       // change to your password

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver"); // 1) register driver
        return DriverManager.getConnection(URL, USER, PASS); // 2) open connection
    }
}
