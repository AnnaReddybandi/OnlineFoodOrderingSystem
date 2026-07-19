package com.foodapp.dao;

import java.sql.Connection;
import java.sql.Statement;

import com.foodapp.connection.DBConnection;

public class DatabaseSetup {

    // ==========================================
    // CREATE DATABASE
    // ==========================================
    public static void createDatabase() {

        try (Connection con = DBConnection.getServerConnection();
             Statement st = con.createStatement()) {

            String sql =
                    "CREATE DATABASE IF NOT EXISTS online_food_ordering_system_db";

            st.executeUpdate(sql);

            System.out.println("========================================");
            System.out.println("Database Created Successfully.");
            System.out.println("========================================");

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    // ==========================================
    // CREATE ALL TABLES
    // ==========================================
    public static void createTables() {

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {

            System.out.println("---------------------------------------");
            System.out.println("Connected Database : " + con.getCatalog());
            System.out.println("---------------------------------------");

            createCustomerTable(st);
            createMenuTable(st);
            createOrderTable(st);
            createOrderItemTable(st);
            createPaymentTable(st);
            createBillTable(st);

            System.out.println("---------------------------------------");
            System.out.println("All Tables Created Successfully.");
            System.out.println("---------------------------------------");

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    // ==========================================
    // CUSTOMER TABLE
    // ==========================================
    private static void createCustomerTable(Statement st) throws Exception {

        String sql =
                "CREATE TABLE IF NOT EXISTS customers (" +
                "customer_id INT PRIMARY KEY AUTO_INCREMENT," +
                "customer_name VARCHAR(50) NOT NULL," +
                "phone VARCHAR(15) UNIQUE NOT NULL," +
                "email VARCHAR(50) UNIQUE NOT NULL," +
                "address VARCHAR(100) NOT NULL" +
                ")";

        st.executeUpdate(sql);
    }

    // ==========================================
    // MENU TABLE
    // ==========================================
    private static void createMenuTable(Statement st) throws Exception {

        String sql =
                "CREATE TABLE IF NOT EXISTS menu (" +
                "food_id INT PRIMARY KEY AUTO_INCREMENT," +
                "food_name VARCHAR(50) NOT NULL," +
                "category VARCHAR(30) NOT NULL," +
                "price DECIMAL(10,2) NOT NULL," +
                "availability VARCHAR(20) NOT NULL" +
                ")";

        st.executeUpdate(sql);
    }

    // ==========================================
    // ORDERS TABLE
    // ==========================================
    private static void createOrderTable(Statement st) throws Exception {

        String sql =
                "CREATE TABLE IF NOT EXISTS orders (" +
                "order_id INT PRIMARY KEY AUTO_INCREMENT," +
                "customer_id INT NOT NULL," +
                "order_date DATE NOT NULL," +
                "total_amount DECIMAL(10,2) DEFAULT 0," +
                "order_status VARCHAR(20) DEFAULT 'PLACED'," +
                "CONSTRAINT fk_customer_order " +
                "FOREIGN KEY(customer_id) REFERENCES customers(customer_id)" +
                ")";

        st.executeUpdate(sql);
    }

    // ==========================================
    // ORDER ITEMS TABLE
    // ==========================================
    private static void createOrderItemTable(Statement st) throws Exception {

        String sql =
                "CREATE TABLE IF NOT EXISTS order_items (" +
                "item_id INT PRIMARY KEY AUTO_INCREMENT," +
                "order_id INT NOT NULL," +
                "food_id INT NOT NULL," +
                "quantity INT NOT NULL," +
                "item_total DECIMAL(10,2) NOT NULL," +
                "CONSTRAINT fk_order_item FOREIGN KEY(order_id) REFERENCES orders(order_id) ON DELETE CASCADE," +
                "CONSTRAINT fk_food_item FOREIGN KEY(food_id) REFERENCES menu(food_id)" +
                ")";

        st.executeUpdate(sql);
    }

    // ==========================================
    // PAYMENT TABLE
    // ==========================================
    private static void createPaymentTable(Statement st) throws Exception {

        String sql =
                "CREATE TABLE IF NOT EXISTS payment (" +
                "payment_id INT PRIMARY KEY AUTO_INCREMENT," +
                "order_id INT NOT NULL," +
                "payment_mode VARCHAR(30) NOT NULL," +
                "amount DECIMAL(10,2) NOT NULL," +
                "payment_status VARCHAR(20) NOT NULL," +
                "transaction_id VARCHAR(50) UNIQUE," +
                "payment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                "CONSTRAINT fk_payment_order " +
                "FOREIGN KEY(order_id) REFERENCES orders(order_id) ON DELETE CASCADE" +
                ")";

        st.executeUpdate(sql);
    }

    // ==========================================
    // BILL TABLE
    // ==========================================
    private static void createBillTable(Statement st) throws Exception {

        String sql =
                "CREATE TABLE IF NOT EXISTS bill (" +
                "bill_id INT PRIMARY KEY AUTO_INCREMENT," +
                "order_id INT UNIQUE," +
                "bill_date DATE NOT NULL," +
                "total_amount DECIMAL(10,2) NOT NULL," +
                "CONSTRAINT fk_bill_order " +
                "FOREIGN KEY(order_id) REFERENCES orders(order_id) ON DELETE CASCADE" +
                ")";

        st.executeUpdate(sql);
    }
}