package com.foodapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.foodapp.connection.DBConnection;
import com.foodapp.model.Payment;

public class PaymentDAO {

	public void addPayment(Payment payment, Connection con) {

	    String sql = """
	        INSERT INTO payment
	        (order_id, payment_mode, amount, payment_status, transaction_id)
	        VALUES(?,?,?,?,?)
	        """;

	    try (PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setInt(1, payment.getOrderId());
	        ps.setString(2, payment.getPaymentMode());
	        ps.setDouble(3, payment.getAmount());
	        ps.setString(4, payment.getPaymentStatus());
	        ps.setString(5, payment.getTransactionId());

	        int result = ps.executeUpdate();

	        if (result <= 0) {
	            throw new RuntimeException("Payment Failed");
	        }

	        System.out.println("Payment Successful.");

	    } catch (Exception e) {

	        throw new RuntimeException("Payment Error : " + e.getMessage());

	    }
	}
    // View Payments
    public void viewPayments() {

        String sql = "SELECT * FROM payment";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println("-----------------------------------");
                System.out.println("Payment ID      : " + rs.getInt("payment_id"));
                System.out.println("Order ID        : " + rs.getInt("order_id"));
                System.out.println("Payment Mode    : " + rs.getString("payment_mode"));
                System.out.println("Amount          : " + rs.getDouble("amount"));
                System.out.println("Status          : " + rs.getString("payment_status"));
                System.out.println("Transaction ID  : " + rs.getString("transaction_id"));
                System.out.println("Payment Date    : " + rs.getTimestamp("payment_date"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Search Payment
    public void searchPayment(int paymentId) {

        String sql = "SELECT * FROM payment WHERE payment_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, paymentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Payment ID      : " + rs.getInt("payment_id"));
                System.out.println("Order ID        : " + rs.getInt("order_id"));
                System.out.println("Payment Mode    : " + rs.getString("payment_mode"));
                System.out.println("Amount          : " + rs.getDouble("amount"));
                System.out.println("Status          : " + rs.getString("payment_status"));
                System.out.println("Transaction ID  : " + rs.getString("transaction_id"));
                System.out.println("Payment Date    : " + rs.getTimestamp("payment_date"));

            } else {

                System.out.println("Payment Not Found.");

            }

            rs.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update Payment Status
    public void updatePaymentStatus(int paymentId, String status) {

        String sql = "UPDATE payment SET payment_status=? WHERE payment_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, paymentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Payment Status Updated.");
            } else {
                System.out.println("Payment Not Found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Payment
    public void deletePayment(int paymentId) {

        String sql = "DELETE FROM payment WHERE payment_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, paymentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Payment Deleted Successfully.");
            } else {
                System.out.println("Payment Not Found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Payment Count
    public void paymentCount() {

        String sql = "SELECT COUNT(*) FROM payment";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                System.out.println("Total Payments : " + rs.getInt(1));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}