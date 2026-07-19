package com.foodapp.util;


public class Validation {



    // Validate Name

    public static boolean validateName(String name){


        if(name == null || name.trim().isEmpty()){

            return false;

        }


        return true;

    }





    // Validate Email


    public static boolean validateEmail(String email){


        if(email == null){

            return false;

        }


        return email.matches(
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");


    }





    // Validate Phone


    public static boolean validatePhone(String phone){


        if(phone == null){

            return false;

        }



        return phone.matches("[0-9]{10}");

    }






    // Validate Price


    public static boolean validatePrice(double price){


        return price > 0;


    }




    // Validate Quantity


    public static boolean validateQuantity(int quantity){


        return quantity > 0;


    }


}