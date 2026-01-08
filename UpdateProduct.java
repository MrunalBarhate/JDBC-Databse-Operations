package mrunal.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter product id: ");
        int id = sc.nextInt(); sc.nextLine();

        System.out.print("Enter new quantity: ");
        int qty = sc.nextInt(); sc.nextLine();

        String sql = "UPDATE product SET quantity = ? WHERE id = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, qty);
            ps.setInt(2, id);

            int count = ps.executeUpdate();
            System.out.println("Updated rows: " + count);
        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}
