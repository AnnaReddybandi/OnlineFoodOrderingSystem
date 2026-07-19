package com.foodapp.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.foodapp.connection.DBConnection;
import com.foodapp.model.Customer;



public class CustomerDAO {


    // Add Customer

    public void addCustomer(Customer customer) {


        String checkEmail =
        "SELECT email FROM customers WHERE email=?";


        String insertQuery =
        "INSERT INTO customers(customer_name,email,phone,address) VALUES(?,?,?,?)";



        try(Connection con = DBConnection.getConnection()) {


            // Check Duplicate Email

            PreparedStatement checkPs =
            con.prepareStatement(checkEmail);


            checkPs.setString(1, customer.getEmail());


            ResultSet rs =
            checkPs.executeQuery();



            if(rs.next()) {


                System.out.println(
                "Email already registered");


                return;

            }



            // Insert Customer


            PreparedStatement ps =
            con.prepareStatement(insertQuery);



            ps.setString(1,
            customer.getCustomerName());


            ps.setString(2,
            customer.getEmail());


            ps.setString(3,
            customer.getPhone());


            ps.setString(4,
            customer.getAddress());



            int result =
            ps.executeUpdate();



            if(result > 0) {


                System.out.println(
                "Customer Added Successfully");


            }
            else {


                System.out.println(
                "Customer Not Added");


            }



        }
        catch(Exception e) {


            System.out.println(
            "Error while adding customer : "
            + e.getMessage());


        }


    }








    // Display All Customers


    public void viewCustomers() {



        String sql =
        "SELECT * FROM customers";



        try(Connection con = DBConnection.getConnection();
            
            PreparedStatement ps =
            con.prepareStatement(sql);

            ResultSet rs =
            ps.executeQuery()) {



            System.out.println(
            "\n====== CUSTOMER LIST ======");



            while(rs.next()) {



                System.out.println("-----------------------");


                System.out.println(
                "Customer ID : "
                +rs.getInt("customer_id"));


                System.out.println(
                "Name : "
                +rs.getString("customer_name"));


                System.out.println(
                "Email : "
                +rs.getString("email"));


                System.out.println(
                "Phone : "
                +rs.getString("phone"));


                System.out.println(
                "Address : "
                +rs.getString("address"));



            }



        }
        catch(Exception e) {


            System.out.println(
            "Error while fetching customers : "
            +e.getMessage());


        }


    }









    // Search Customer By ID


    public void searchCustomer(int id) {



        String sql =
        "SELECT * FROM customers WHERE customer_id=?";



        try(Connection con = DBConnection.getConnection();
            
            PreparedStatement ps =
            con.prepareStatement(sql)) {



            ps.setInt(1,id);



            ResultSet rs =
            ps.executeQuery();



            if(rs.next()) {



                System.out.println(
                "\nCustomer Details");


                System.out.println(
                "Customer ID : "
                +rs.getInt("customer_id"));


                System.out.println(
                "Name : "
                +rs.getString("customer_name"));


                System.out.println(
                "Email : "
                +rs.getString("email"));


                System.out.println(
                "Phone : "
                +rs.getString("phone"));


                System.out.println(
                "Address : "
                +rs.getString("address"));



            }
            else {


                System.out.println(
                "Customer Not Found");


            }



        }
        catch(Exception e) {


            System.out.println(
            "Search Error : "
            +e.getMessage());


        }


    }









    // Update Customer


    public void updateCustomer(Customer customer) {



        String sql =
        "UPDATE customers SET phone=?, address=? WHERE customer_id=?";



        try(Connection con = DBConnection.getConnection();
            
            PreparedStatement ps =
            con.prepareStatement(sql)) {



            ps.setString(1,
            customer.getPhone());


            ps.setString(2,
            customer.getAddress());


            ps.setInt(3,
            customer.getCustomerId());



            int result =
            ps.executeUpdate();



            if(result > 0) {


                System.out.println(
                "Customer Updated Successfully");


            }
            else {


                System.out.println(
                "Customer ID Not Found");


            }



        }
        catch(Exception e) {


            System.out.println(
            "Update Error : "
            +e.getMessage());


        }



    }









    // Delete Customer


    public void deleteCustomer(int id) {



        String sql =
        "DELETE FROM customers WHERE customer_id=?";



        try(Connection con = DBConnection.getConnection();
            
            PreparedStatement ps =
            con.prepareStatement(sql)) {



            ps.setInt(1,id);



            int result =
            ps.executeUpdate();



            if(result > 0) {


                System.out.println(
                "Customer Deleted Successfully");


            }
            else {


                System.out.println(
                "Customer ID Not Found");


            }



        }
        catch(Exception e) {


            System.out.println(
            "Delete Error : "
            +e.getMessage());


        }


    }








	public void customerCount() {
		// TODO Auto-generated method stub
		
	}


}