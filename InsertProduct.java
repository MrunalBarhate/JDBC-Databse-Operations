package mrunal.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class InsertProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter product id: ");
        int id = sc.nextInt(); sc.nextLine();

        System.out.print("Enter product name: ");
        String name = sc.nextLine();

        System.out.print("Enter product price: ");
        double price = sc.nextDouble(); sc.nextLine();

        System.out.print("Enter product quantity: ");
        int qty = sc.nextInt(); sc.nextLine();

        String sql = "INSERT INTO product (id, name, price, quantity) VALUES (?, ?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setDouble(3, price);
            ps.setInt(4, qty);

            int count = ps.executeUpdate();
            System.out.println("Inserted rows: " + count);
        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}
