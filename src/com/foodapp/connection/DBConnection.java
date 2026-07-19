package com.foodapp.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/";
    private static final String DATABASE = "online_food_ordering_system_db";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    // Prevent object creation
    private DBConnection() {
    }

    // Used for creating the database
    public static Connection getServerConnection() {

        try {
            Class.forName(DRIVER);

            return DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC Driver Not Found.", e);

        } catch (SQLException e) {
            throw new RuntimeException("Unable to Connect to MySQL Server.", e);
        }
    }

    // Used after database creation
    public static Connection getConnection() {

        try {
            Class.forName(DRIVER);

            return DriverManager.getConnection(
                    URL + DATABASE,
                    USER,
                    PASSWORD
            );

        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC Driver Not Found.", e);

        } catch (SQLException e) {
            throw new RuntimeException("Unable to Connect to Database : " + DATABASE, e);
        }
    }
}