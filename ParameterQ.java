package mrunal.jdbc;

import java.sql.*;
import java.util.Scanner;

public class ParameterQ{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Id: ");
        int id = sc.nextInt(); sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("City: ");
        String city = sc.nextLine();

        System.out.print("Contact: ");
        String contact = sc.nextLine();

        String sql = "INSERT INTO employee (id, name, email, city, contact) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, city);
            ps.setString(5, contact);
            int count = ps.executeUpdate();
            System.out.println("Inserted: " + count);
        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}
