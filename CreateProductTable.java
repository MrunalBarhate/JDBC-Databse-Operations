package mrunal.jdbc;

import java.sql.Connection;
import java.sql.Statement;

public class CreateProductTable {
    public static void main(String[] args) {
        String sql = "CREATE TABLE IF NOT EXISTS product (" +
                "id INT PRIMARY KEY," +
                "name VARCHAR(100)," +
                "price DOUBLE," +
                "quantity INT)";
        try (Connection con = DBUtil.getConnection();
             Statement stmt = con.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("Product table created successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
