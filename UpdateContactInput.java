package mrunal.jdbc;

import java.sql.*;
import java.util.Scanner;

public class UpdateContactInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Employee id: ");
        int id = sc.nextInt(); sc.nextLine();

        System.out.print("New contact: ");
        String contact = sc.nextLine();

        String sql = "UPDATE employee SET contact = ? WHERE id = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, contact);
            ps.setInt(2, id);
            int count = ps.executeUpdate();
            System.out.println("Updated: " + count);
        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}

