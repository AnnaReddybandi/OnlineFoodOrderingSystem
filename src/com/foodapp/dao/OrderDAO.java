package com.foodapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import com.foodapp.connection.DBConnection;
import com.foodapp.model.Order;

public class OrderDAO {

    // =========================================
    // PLACE ORDER (Transaction handled by Service)
    // =========================================
    public int placeOrder(Order order, Connection con) {

        int orderId = 0;

        String sql =
                "INSERT INTO orders(customer_id, order_date, total_amount, order_status) VALUES(?,?,?,?)";

        try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, order.getCustomerId());
            ps.setDate(2, order.getOrderDate());
            ps.setDouble(3, order.getTotalAmount());
            ps.setString(4, order.getOrderStatus());

            int result = ps.executeUpdate();

            if (result > 0) {

                ResultSet rs = ps.getGeneratedKeys();

                if (rs.next()) {
                    orderId = rs.getInt(1);
                }

                rs.close();
            }

        } catch (Exception e) {

            throw new RuntimeException("Order Creation Failed : " + e.getMessage());

        }

        return orderId;
    }

    // =========================================
    // UPDATE TOTAL AMOUNT (Transaction handled by Service)
    // =========================================
    public void updateTotalAmount(int orderId,
                                  double amount,
                                  Connection con) {

        String sql =
                "UPDATE orders SET total_amount=? WHERE order_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setInt(2, orderId);

            ps.executeUpdate();

        } catch (Exception e) {

            throw new RuntimeException("Update Total Failed : " + e.getMessage());

        }
    }

    // =========================================
    // DISPLAY ORDERS
    // =========================================
    public void displayOrders() {

        String sql = "SELECT * FROM orders";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println("--------------------------------");
                System.out.println("Order ID      : " + rs.getInt("order_id"));
                System.out.println("Customer ID   : " + rs.getInt("customer_id"));
                System.out.println("Order Date    : " + rs.getDate("order_date"));
                System.out.println("Total Amount  : " + rs.getDouble("total_amount"));
                System.out.println("Status        : " + rs.getString("order_status"));
            }

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    // =========================================
    // SEARCH ORDER BY CUSTOMER
    // =========================================
    public void searchOrder(int customerId) {

        String sql =
                "SELECT * FROM orders WHERE customer_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, customerId);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("--------------------------------");
                System.out.println("Order ID      : " + rs.getInt("order_id"));
                System.out.println("Order Date    : " + rs.getDate("order_date"));
                System.out.println("Total Amount  : " + rs.getDouble("total_amount"));
                System.out.println("Status        : " + rs.getString("order_status"));
            }

            if (!found) {
                System.out.println("No Orders Found.");
            }

            rs.close();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    // =========================================
    // UPDATE ORDER STATUS
    // =========================================
    public void updateStatus(int orderId,
                             String status) {

        String sql =
                "UPDATE orders SET order_status=? WHERE order_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, orderId);

            int result = ps.executeUpdate();

            if (result > 0) {

                System.out.println("Order Status Updated Successfully.");

            } else {

                System.out.println("Order Not Found.");

            }

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}