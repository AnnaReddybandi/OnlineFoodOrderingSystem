package com.foodapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.foodapp.connection.DBConnection;

public class BillDAO {

    // =========================================
    // GENERATE BILL
    // =========================================
    public void generateBill(int orderId, Connection con) {

        String sql =
                "INSERT INTO bill(order_id, bill_date, total_amount) " +
                "SELECT order_id, CURRENT_DATE, total_amount " +
                "FROM orders WHERE order_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            int result = ps.executeUpdate();

            if (result <= 0) {
                throw new RuntimeException("Bill Generation Failed.");
            }

            System.out.println("Bill Generated Successfully.");

        } catch (Exception e) {

            throw new RuntimeException("Bill Generation Error : " + e.getMessage());

        }
    }

    // =========================================
    // DISPLAY BILL
    // =========================================
    public void displayBill(int orderId) {

        String sql =
                "SELECT b.bill_id, b.bill_date, b.total_amount, " +
                "o.customer_id, o.order_status " +
                "FROM bill b " +
                "JOIN orders o ON b.order_id = o.order_id " +
                "WHERE b.order_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n====================================");
                System.out.println("             BILL");
                System.out.println("====================================");
                System.out.println("Bill ID       : " + rs.getInt("bill_id"));
                System.out.println("Order ID      : " + orderId);
                System.out.println("Customer ID   : " + rs.getInt("customer_id"));
                System.out.println("Bill Date     : " + rs.getDate("bill_date"));
                System.out.println("Total Amount  : ₹" + rs.getDouble("total_amount"));
                System.out.println("Order Status  : " + rs.getString("order_status"));
                System.out.println("====================================");

            } else {

                System.out.println("Bill Not Found.");

            }

            rs.close();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    // =========================================
    // BILL COUNT
    // =========================================
    public void billCount() {

        String sql = "SELECT COUNT(*) FROM bill";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                System.out.println("Total Bills : " + rs.getInt(1));

            }

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}