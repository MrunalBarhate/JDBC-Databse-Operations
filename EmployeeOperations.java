package mrunal.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class EmployeeOperations {

    public static void insertEmployee(int id, String name, String email, String city, String contact) {
        String sql = "INSERT INTO employee (id, name, email, city, contact) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, city);
            ps.setString(5, contact);
            int count = ps.executeUpdate();
            System.out.println("Inserted rows: " + count);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateEmployeeContact(int id, String newContact) {
        String sql = "UPDATE employee SET contact = ? WHERE id = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, newContact);
            ps.setInt(2, id);
            int count = ps.executeUpdate();
            System.out.println("Updated rows: " + count);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteEmployee(int id) {
        String sql = "DELETE FROM employee WHERE id = ?";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int count = ps.executeUpdate();
            System.out.println("Deleted rows: " + count);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        insertEmployee(1, "Aarav", "aarav@example.com", "Nanded", "9999999999");
        updateEmployeeContact(1, "8888888888");
        deleteEmployee(1);
    }
}
