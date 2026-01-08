package mrunal.jdbc;

import java.sql.Connection;
import java.sql.Statement;

public class CreateEmployeeTable {
    public static void main(String[] args) {
        String sql = "CREATE TABLE IF NOT EXISTS employee (" +
                "id INT PRIMARY KEY," +
                "name VARCHAR(100)," +
                "email VARCHAR(150)," +
                "city VARCHAR(100)," +
                "contact VARCHAR(20))";
        try (Connection con = DBUtil.getConnection();
             Statement stmt = con.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("Employee table created.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

