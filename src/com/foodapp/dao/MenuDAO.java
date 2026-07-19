package com.foodapp.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.foodapp.connection.DBConnection;
import com.foodapp.model.Menu;



public class MenuDAO {


    // Add Menu Item

    public void addMenu(Menu menu) {


        String checkQuery =
        "SELECT food_name FROM menu WHERE food_name=?";


        String insertQuery =
        "INSERT INTO menu(food_name,category,price,availability) VALUES(?,?,?,?)";


        try(Connection con = DBConnection.getConnection()) {


            // Check duplicate food

            PreparedStatement checkPs =
            con.prepareStatement(checkQuery);


            checkPs.setString(1,
            menu.getFoodName());


            ResultSet rs =
            checkPs.executeQuery();



            if(rs.next()) {

                System.out.println(
                "Food Item Already Exists");

                return;

            }



            PreparedStatement ps =
            con.prepareStatement(insertQuery);



            ps.setString(1,
            menu.getFoodName());


            ps.setString(2,
            menu.getCategory());


            ps.setDouble(3,
            menu.getPrice());


            ps.setString(4,
            menu.getAvailability());



            int result =
            ps.executeUpdate();



            if(result > 0) {

                System.out.println(
                "Food Item Added Successfully");

            }
            else {

                System.out.println(
                "Food Item Not Added");

            }



        }
        catch(Exception e) {

            System.out.println(
            "Add Menu Error : "
            +e.getMessage());

        }


    }






    // Display Menu


    public void displayMenu() {



        String sql =
        "SELECT * FROM menu";



        try(Connection con = DBConnection.getConnection();

            PreparedStatement ps =
            con.prepareStatement(sql);

            ResultSet rs =
            ps.executeQuery()) {



            System.out.println(
            "\n========== FOOD MENU ==========");



            while(rs.next()) {


                System.out.println("--------------------------");


                System.out.println(
                "Food ID : "
                +rs.getInt("food_id"));



                System.out.println(
                "Food Name : "
                +rs.getString("food_name"));



                System.out.println(
                "Category : "
                +rs.getString("category"));



                System.out.println(
                "Price : "
                +rs.getDouble("price"));



                System.out.println(
                "Availability : "
                +rs.getString("availability"));



            }



        }
        catch(Exception e) {


            System.out.println(
            "Display Menu Error : "
            +e.getMessage());


        }



    }








    // Search Food Item


    public void searchMenu(int id) {



        String sql =
        "SELECT * FROM menu WHERE food_id=?";



        try(Connection con = DBConnection.getConnection();

            PreparedStatement ps =
            con.prepareStatement(sql)) {



            ps.setInt(1,id);



            ResultSet rs =
            ps.executeQuery();



            if(rs.next()) {



                System.out.println(
                "\nFood Details");



                System.out.println(
                "Food ID : "
                +rs.getInt("food_id"));



                System.out.println(
                "Food Name : "
                +rs.getString("food_name"));



                System.out.println(
                "Category : "
                +rs.getString("category"));



                System.out.println(
                "Price : "
                +rs.getDouble("price"));



                System.out.println(
                "Availability : "
                +rs.getString("availability"));



            }
            else {

                System.out.println(
                "Food Item Not Found");

            }



        }
        catch(Exception e) {


            System.out.println(
            "Search Error : "
            +e.getMessage());


        }



    }









    // Update Price


    public void updatePrice(int id,double price) {



        if(price <=0) {


            System.out.println(
            "Invalid Price");

            return;

        }



        String sql =
        "UPDATE menu SET price=? WHERE food_id=?";



        try(Connection con = DBConnection.getConnection();

            PreparedStatement ps =
            con.prepareStatement(sql)) {



            ps.setDouble(1,price);


            ps.setInt(2,id);



            int result =
            ps.executeUpdate();



            if(result > 0) {


                System.out.println(
                "Price Updated Successfully");

            }
            else {


                System.out.println(
                "Food Item Not Found");

            }



        }
        catch(Exception e) {


            System.out.println(
            "Update Price Error : "
            +e.getMessage());

        }



    }









    // Delete Menu Item


    public void deleteMenu(int id) {



        String sql =
        "DELETE FROM menu WHERE food_id=?";



        try(Connection con = DBConnection.getConnection();

            PreparedStatement ps =
            con.prepareStatement(sql)) {



            ps.setInt(1,id);



            int result =
            ps.executeUpdate();



            if(result > 0) {


                System.out.println(
                "Food Item Deleted Successfully");


            }
            else {


                System.out.println(
                "Food Item Not Found");


            }



        }
        catch(Exception e) {


            System.out.println(
            "Delete Menu Error : "
            +e.getMessage());


        }



    }





    // Food Count


    public void foodCount() {


        String sql =
        "SELECT COUNT(*) FROM menu";


        try(Connection con = DBConnection.getConnection();

            PreparedStatement ps =
            con.prepareStatement(sql);

            ResultSet rs =
            ps.executeQuery()) {


            if(rs.next()) {


                System.out.println(
                "Total Food Items : "
                +rs.getInt(1));

            }


        }
        catch(Exception e) {

            e.printStackTrace();

        }


    }
    public double getFoodPrice(int foodId){


        double price=0;


        try(Connection con =
            DBConnection.getConnection()){


            String sql =
            "SELECT price FROM menu WHERE food_id=?";


            PreparedStatement ps =
            con.prepareStatement(sql);


            ps.setInt(1, foodId);


            ResultSet rs =
            ps.executeQuery();


            if(rs.next()){

                price =
                rs.getDouble("price");

            }


        }
        catch(Exception e){

            e.printStackTrace();

        }


        return price;

    }

}