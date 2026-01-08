package mrunal.jdbc;

import java.sql.*;
import java.util.Scanner;

public class EmployeesByCity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("City: ");
        String city = sc.nextLine();

        String sql = "SELECT id, name, email, city, contact FROM employee WHERE city = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, city);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println(
                            rs.getInt("id") + " | " +
                                    rs.getString("name") + " | " +
                                    rs.getString("email") + " | " +
                                    rs.getString("city") + " | " +
                                    rs.getString("contact")
                    );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}

