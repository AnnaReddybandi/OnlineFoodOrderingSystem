package com.foodapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import com.foodapp.connection.DBConnection;
import com.foodapp.model.OrderItem;

public class OrderItemDAO {

    // =========================================
    // BATCH INSERT ORDER ITEMS
    // =========================================

    public void addOrderItems(List<OrderItem> items, Connection con) {

        String sql = "INSERT INTO order_items(order_id, food_id, quantity, item_total) VALUES(?,?,?,?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            for (OrderItem item : items) {

                ps.setInt(1, item.getOrderId());
                ps.setInt(2, item.getFoodId());
                ps.setInt(3, item.getQuantity());
                ps.setDouble(4, item.getItemTotal());

                ps.addBatch();
            }

            int[] result = ps.executeBatch();

            System.out.println(result.length + " Order Items Inserted Successfully.");

        } catch (Exception e) {

            throw new RuntimeException("Batch Insert Failed : " + e.getMessage());

        }
    }

    // =========================================
    // DISPLAY ORDER ITEMS
    // =========================================

    public void displayOrderItems(int orderId) {

        try (Connection con = DBConnection.getConnection()) {

            String sql =
                    "SELECT oi.item_id, m.food_name, oi.quantity, oi.item_total " +
                    "FROM order_items oi " +
                    "JOIN menu m ON oi.food_id = m.food_id " +
                    "WHERE oi.order_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("---------------------");
                System.out.println("Item ID : " + rs.getInt("item_id"));
                System.out.println("Food Name : " + rs.getString("food_name"));
                System.out.println("Quantity : " + rs.getInt("quantity"));
                System.out.println("Item Total : " + rs.getDouble("item_total"));
            }

            if (!found) {

                System.out.println("No Items Found For Order ID : " + orderId);

            }

        } catch (Exception e) {

            System.out.println("Display Order Item Error : " + e.getMessage());

        }
    }
}