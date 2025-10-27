package com.ecommerce;

import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class DatabaseUtil {

    private static final String URL = "jdbc:mysql://localhost:3306/ecommerce";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ Payment WAR: MySQL Driver loaded successfully");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("❌ Payment WAR: MySQL JDBC Driver not found", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Save payment to database
    public static boolean savePayment(String paymentId, String orderId, double amount,
                                      String cardLastFour, String status, String transactionId) {
        String sql = "INSERT INTO payments (payment_id, order_id, amount, card_last_four, payment_status, transaction_id) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, paymentId);
            stmt.setString(2, orderId);
            stmt.setDouble(3, amount);
            stmt.setString(4, cardLastFour);
            stmt.setString(5, status);
            stmt.setString(6, transactionId);

            int rows = stmt.executeUpdate();
            System.out.println("✅ Payment saved: " + paymentId + ", Status: " + status);
            return rows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Error saving payment: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Update order status
    public static boolean updateOrderStatus(String orderId, String status) {
        String sql = "UPDATE orders SET status = ? WHERE order_id = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);
            stmt.setString(2, orderId);

            int rows = stmt.executeUpdate();
            System.out.println("✅ Order status updated: " + orderId + " -> " + status);
            return rows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Error updating order status: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Get payment details
    public static Map<String, Object> getPayment(String paymentId) {
        String sql = "SELECT * FROM payments WHERE payment_id = ?";
        Map<String, Object> payment = new HashMap<>();

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, paymentId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                payment.put("payment_id", rs.getString("payment_id"));
                payment.put("order_id", rs.getString("order_id"));
                payment.put("amount", rs.getDouble("amount"));
                payment.put("payment_status", rs.getString("payment_status"));
                payment.put("transaction_id", rs.getString("transaction_id"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return payment;
    }
}