package mrunal.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter product id to delete: ");
        int id = sc.nextInt(); sc.nextLine();

        String sql = "DELETE FROM product WHERE id = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);

            int count = ps.executeUpdate();
            System.out.println("Deleted rows: " + count);
        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}
